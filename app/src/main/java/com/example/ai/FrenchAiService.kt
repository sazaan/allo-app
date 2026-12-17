package com.example.ai

import android.util.Log
import com.example.model.AiRubricEvaluation
import com.example.model.AssessmentQuestion
import com.example.model.LiveTranslationTurn
import com.example.model.PipChatMessage
import com.example.model.PipConversationScenario
import com.example.model.PronunciationEvaluation
import com.example.model.QuestionKind
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerationConfig
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.util.UUID

private const val TAG = "FrenchAiService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class FrenchAiService {

    private val translationSchema = Schema.obj(
        properties = mapOf(
            "translatedText" to Schema.string("Natural, idiomatic translation in the target language"),
            "ipaGuide" to Schema.string("IPA phonetic pronunciation guide for the French phrase"),
            "grammarNote" to Schema.string("Concise 1-sentence grammar, liaison, or idiom insight for the learner"),
            "formality" to Schema.string("Register label such as Casual, Standard, or Polite")
        )
    )

    private val quizListSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "prompt" to Schema.string("Question text in English or French"),
                        "frenchAudioPrompt" to Schema.string("Optional short French sentence to speak aloud, empty if not listening", nullable = true),
                        "options" to Schema.array(Schema.string("Exactly 4 answer choices")),
                        "correctIndex" to Schema.integer("Zero-based index (0-3) of the correct option"),
                        "explanation" to Schema.string("Brief, encouraging explanation of why the answer is correct")
                    )
                ),
                description = "List of generated French quiz questions"
            )
        )
    )

    private val rubricSchema = Schema.obj(
        properties = mapOf(
            "scorePercent" to Schema.integer("Overall score from 0 to 100"),
            "estimatedCefr" to Schema.string("Estimated CEFR band: A1, A2, B1, B2, or C1"),
            "estimatedNclc" to Schema.string("Estimated NCLC level, e.g. NCLC 7 (B2)"),
            "grammarScore" to Schema.integer("Grammar accuracy 0-100"),
            "vocabularyScore" to Schema.integer("Lexical precision and range 0-100"),
            "coherenceScore" to Schema.integer("Cohesion and discourse structure 0-100"),
            "taskScore" to Schema.integer("Task fulfillment and register 0-100"),
            "strengths" to Schema.string("Specific strengths observed in the learner response"),
            "improvements" to Schema.string("Actionable corrections and exam tips"),
            "correctedSample" to Schema.string("Polished natural French version of the learner's response")
        )
    )

    private val pronunciationSchema = Schema.obj(
        properties = mapOf(
            "scorePercent" to Schema.integer("Pronunciation and clarity score 0 to 100"),
            "clarityLabel" to Schema.string("Short label such as Clear & Natural, Good Progress, or Needs Phonetic Focus"),
            "feedback" to Schema.string("Specific feedback comparing spoken transcript to the target French phrase"),
            "tip" to Schema.string("One concrete mouth-position or liaison tip")
        )
    )

    private val pipChatSchema = Schema.obj(
        properties = mapOf(
            "pipFrenchReply" to Schema.string("Natural, engaging conversational reply in French adapted to the learner's CEFR level (1-3 sentences) ending with a natural follow-up question."),
            "englishTranslation" to Schema.string("Clear natural English translation of pipFrenchReply"),
            "gentleCorrection" to Schema.string("Brief encouraging English tip fixing any grammar/spelling error in the learner's last message, or empty string if natural/correct", nullable = true),
            "ipaFocus" to Schema.string("IPA guide for one key phrase from pipFrenchReply", nullable = true),
            "suggestedReplies" to Schema.array(
                items = Schema.string("2-3 short natural French responses the learner could say next"),
                description = "Suggested French follow-ups"
            )
        )
    )

    private val alloTutorInstruction = content {
        text(
            "You are Pip, an encouraging, expert French language tutor and TEF/TCF examiner. " +
                "Keep explanations concise, accurate, and tailored to helping learners reach natural fluency up to C1."
        )
    }

    private fun buildJsonConfig(schema: Schema, level: ThinkingLevel, tokens: Int = 4096): GenerationConfig =
        generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = tokens
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }

    // Lazy models paired with automatic failover
    private val primaryTranslationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = buildJsonConfig(translationSchema, ThinkingLevel.LOW),
            systemInstruction = alloTutorInstruction
        )
    }
    private val fallbackTranslationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = buildJsonConfig(translationSchema, ThinkingLevel.MINIMAL),
            systemInstruction = alloTutorInstruction
        )
    }

    private val primaryQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = buildJsonConfig(quizListSchema, ThinkingLevel.LOW, tokens = 8192),
            systemInstruction = alloTutorInstruction
        )
    }
    private val fallbackQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = buildJsonConfig(quizListSchema, ThinkingLevel.MINIMAL, tokens = 8192),
            systemInstruction = alloTutorInstruction
        )
    }

    private val primaryRubricModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = buildJsonConfig(rubricSchema, ThinkingLevel.LOW, tokens = 4096),
            systemInstruction = alloTutorInstruction
        )
    }
    private val fallbackRubricModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = buildJsonConfig(rubricSchema, ThinkingLevel.MINIMAL, tokens = 4096),
            systemInstruction = alloTutorInstruction
        )
    }

    private val primaryPronunciationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = buildJsonConfig(pronunciationSchema, ThinkingLevel.LOW),
            systemInstruction = alloTutorInstruction
        )
    }
    private val fallbackPronunciationModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = buildJsonConfig(pronunciationSchema, ThinkingLevel.MINIMAL),
            systemInstruction = alloTutorInstruction
        )
    }

    private val primaryPipChatModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = buildJsonConfig(pipChatSchema, ThinkingLevel.LOW, tokens = 4096),
            systemInstruction = alloTutorInstruction
        )
    }
    private val fallbackPipChatModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = buildJsonConfig(pipChatSchema, ThinkingLevel.MINIMAL, tokens = 4096),
            systemInstruction = alloTutorInstruction
        )
    }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) ||
                TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun streamJsonWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        prompt: String
    ): String {
        suspend fun runStream(model: GenerativeModel): String {
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            return buffer.toString()
        }

        return try {
            withTimeout(PRIMARY_TIMEOUT_MS) { runStream(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; failing over to $FALLBACK_MODEL", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { runStream(fallback) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; failing over to $FALLBACK_MODEL", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { runStream(fallback) }
        }
    }

    suspend fun translateLiveTurn(
        utterance: String,
        sourceIsFrench: Boolean,
        recentHistory: List<LiveTranslationTurn>
    ): LiveTranslationTurn {
        val direction = if (sourceIsFrench) {
            "Translate the French utterance into natural English, and give the IPA guide for the French original."
        } else {
            "Translate the English utterance into natural Parisian French, and give the IPA guide for the French translation."
        }
        val contextSummary = recentHistory.takeLast(4).joinToString("\n") {
            "${if (it.isFromFrench) "FR" else "EN"}: ${it.originalText} -> ${it.translatedText}"
        }
        val prompt = """
            $direction
            Recent conversation context:
            ${contextSummary.ifBlank { "None yet." }}
            
            Current utterance: "$utterance"
        """.trimIndent()

        val rawJson = streamJsonWithFallback(primaryTranslationModel, fallbackTranslationModel, prompt)
        if (rawJson.isBlank()) throw IllegalStateException("Translator returned an empty response.")

        val obj = JSONObject(rawJson)
        return LiveTranslationTurn(
            id = UUID.randomUUID().toString(),
            isFromFrench = sourceIsFrench,
            originalText = utterance.trim(),
            translatedText = obj.optString("translatedText", "").ifBlank { utterance },
            ipaGuide = obj.optString("ipaGuide", ""),
            grammarNote = obj.optString("grammarNote", ""),
            formality = obj.optString("formality", "Standard")
        )
    }

    suspend fun generateQuizQuestions(
        topic: String,
        cefrLevel: String,
        count: Int = 5
    ): List<AssessmentQuestion> {
        val prompt = """
            Create $count engaging French learning multiple-choice questions for CEFR level $cefrLevel on topic "$topic".
            Include at least 1 listening-style question where "frenchAudioPrompt" has a short natural French sentence to be read aloud and the prompt asks what it means.
            For non-listening questions, leave "frenchAudioPrompt" empty "".
            Each question must have exactly 4 distinct options and correctIndex in 0..3.
        """.trimIndent()

        val rawJson = streamJsonWithFallback(primaryQuizModel, fallbackQuizModel, prompt)
        if (rawJson.isBlank()) throw IllegalStateException("Quiz generator returned an empty response.")

        val root = JSONObject(rawJson)
        val arr = root.getJSONArray("questions")
        return (0 until arr.length()).map { idx ->
            val q = arr.getJSONObject(idx)
            val optionsJson = q.getJSONArray("options")
            val opts = (0 until optionsJson.length()).map { optionsJson.getString(it) }
            val audio = q.optString("frenchAudioPrompt", "").takeIf { it.isNotBlank() && it != "null" }
            AssessmentQuestion(
                id = "ai_${System.currentTimeMillis()}_$idx",
                kind = if (audio != null) QuestionKind.LISTENING_CHOICE else QuestionKind.MULTIPLE_CHOICE,
                prompt = q.getString("prompt"),
                frenchAudioPrompt = audio,
                options = opts,
                correctIndex = q.optInt("correctIndex", 0).coerceIn(0, (opts.size - 1).coerceAtLeast(0)),
                explanation = q.optString("explanation", "Great effort!")
            )
        }
    }

    suspend fun evaluateTeTcfWriting(
        exam: String,
        cefrTarget: String,
        promptTitle: String,
        instructions: String,
        userText: String
    ): AiRubricEvaluation {
        val prompt = """
            Evaluate this official-style $exam Written Expression (Expression Écrite) response targeting $cefrTarget.
            Task: $promptTitle
            Instructions: $instructions
            
            Candidate response:
            "$userText"
            
            Grade rigorously on grammar, lexical precision, coherence, and task fulfillment. Provide NCLC band (e.g. NCLC 7 (B2)) and a polished corrected French sample.
        """.trimIndent()

        val rawJson = streamJsonWithFallback(primaryRubricModel, fallbackRubricModel, prompt)
        if (rawJson.isBlank()) throw IllegalStateException("Examiner returned an empty evaluation.")
        return parseRubric(rawJson)
    }

    suspend fun evaluateTeTcfSpeaking(
        exam: String,
        cefrTarget: String,
        promptTitle: String,
        scenario: String,
        spokenTranscript: String
    ): AiRubricEvaluation {
        val prompt = """
            Evaluate this $exam Speaking Practice (Expression Orale) transcript targeting $cefrTarget.
            Task: $promptTitle
            Scenario: $scenario
            
            Candidate spoken transcript:
            "$spokenTranscript"
            
            Grade fluency/coherence, grammar, vocabulary range, and register/task completion. Provide NCLC band and a natural native-like French response sample.
        """.trimIndent()

        val rawJson = streamJsonWithFallback(primaryRubricModel, fallbackRubricModel, prompt)
        if (rawJson.isBlank()) throw IllegalStateException("Oral examiner returned an empty evaluation.")
        return parseRubric(rawJson)
    }

    suspend fun evaluatePronunciation(
        targetFrench: String,
        phonemeFocus: String,
        heardTranscript: String
    ): PronunciationEvaluation {
        val prompt = """
            The learner tried to pronounce the French phrase: "$targetFrench" (phonetic focus: $phonemeFocus).
            The French speech recognizer heard: "$heardTranscript".
            Give a realistic clarity score (0-100), short clarity label, friendly feedback comparing what was heard vs target, and 1 mouth-position or liaison tip.
        """.trimIndent()

        val rawJson = streamJsonWithFallback(primaryPronunciationModel, fallbackPronunciationModel, prompt)
        if (rawJson.isBlank()) throw IllegalStateException("Pronunciation coach returned an empty response.")
        val obj = JSONObject(rawJson)
        return PronunciationEvaluation(
            scorePercent = obj.optInt("scorePercent", 75).coerceIn(0, 100),
            clarityLabel = obj.optString("clarityLabel", "Good Effort"),
            feedback = obj.optString("feedback", "Keep practicing the vowel resonance."),
            tip = obj.optString("tip", "Speak slowly and round your lips cleanly.")
        )
    }

    suspend fun chatWithPip(
        userMessage: String,
        scenario: PipConversationScenario,
        cefrLevel: String,
        historyMessages: List<PipChatMessage>
    ): PipChatMessage {
        val chatHistory = historyMessages.takeLast(8).map { msg ->
            content(if (msg.isFromPip) "model" else "user") {
                text(msg.text)
            }
        }
        val prompt = """
            Roleplay & conversation practice with the learner!
            Scenario: ${scenario.title} — ${scenario.description}
            Target CEFR level: $cefrLevel (match French complexity, idioms, and tense difficulty to $cefrLevel).
            
            Learner just said: "$userMessage"
            
            If the learner wrote in English because they didn't know how to say something, gently show how to say it in French in gentleCorrection and keep the roleplay going in French!
            Keep pipFrenchReply warm, conversational, and concise (1-3 sentences), ending with a natural question or prompt.
        """.trimIndent()

        suspend fun runChatStream(model: GenerativeModel): String {
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            return buffer.toString()
        }

        val rawJson = try {
            withTimeout(PRIMARY_TIMEOUT_MS) { runChatStream(primaryPipChatModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary Pip chat timed out; failing over to $FALLBACK_MODEL", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { runChatStream(fallbackPipChatModel) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) throw e
            Log.w(TAG, "Primary Pip chat hit transient error; failing over to $FALLBACK_MODEL", e)
            withTimeout(FALLBACK_TIMEOUT_MS) { runChatStream(fallbackPipChatModel) }
        }

        if (rawJson.isBlank()) throw IllegalStateException("Pip did not return a reply.")
        val obj = JSONObject(rawJson)
        val repliesArr = obj.optJSONArray("suggestedReplies")
        val suggestions = if (repliesArr != null) {
            (0 until repliesArr.length()).mapNotNull { idx ->
                repliesArr.optString(idx, "").trim().takeIf { it.isNotEmpty() }
            }.take(3)
        } else {
            emptyList()
        }
        val correction = obj.optString("gentleCorrection", "").takeIf { it.isNotBlank() && it != "null" }.orEmpty()
        val ipa = obj.optString("ipaFocus", "").takeIf { it.isNotBlank() && it != "null" }.orEmpty()
        return PipChatMessage(
            id = UUID.randomUUID().toString(),
            isFromPip = true,
            text = obj.optString("pipFrenchReply", "").ifBlank { "Très bien ! Continue, je t'écoute." },
            englishTranslation = obj.optString("englishTranslation", ""),
            gentleCorrection = correction,
            ipaFocus = ipa,
            suggestedReplies = suggestions
        )
    }

    private fun parseRubric(rawJson: String): AiRubricEvaluation {
        val obj = JSONObject(rawJson)
        return AiRubricEvaluation(
            scorePercent = obj.optInt("scorePercent", 70).coerceIn(0, 100),
            estimatedCefr = obj.optString("estimatedCefr", "B1"),
            estimatedNclc = obj.optString("estimatedNclc", "NCLC 6 (B1)"),
            grammarScore = obj.optInt("grammarScore", 70).coerceIn(0, 100),
            vocabularyScore = obj.optInt("vocabularyScore", 70).coerceIn(0, 100),
            coherenceScore = obj.optInt("coherenceScore", 70).coerceIn(0, 100),
            taskScore = obj.optInt("taskScore", 70).coerceIn(0, 100),
            strengths = obj.optString("strengths", ""),
            improvements = obj.optString("improvements", ""),
            correctedSample = obj.optString("correctedSample", "")
        )
    }
}
