package com.example.data

import com.example.model.ExamAttempt

data class MistakeEntry(
    val key: String,
    val cefr: String,
    val sourceTitle: String,
    val prompt: String,
    val correctAnswer: String,
    val explanation: String,
    val attemptDocId: String = ""
)

object MistakeBookEngine {

    const val MISTAKE_SECTION_CODE = "MISTAKE_BOOK"
    private const val SEP = "|||"

    fun encodeSnippet(key: String, prompt: String, correctAnswer: String): String {
        val cleanKey = key.replace(SEP, " ").take(80)
        val cleanPrompt = prompt.replace(SEP, " ").take(700)
        val cleanAnswer = correctAnswer.replace(SEP, " ").take(500)
        return "$cleanKey$SEP$cleanPrompt$SEP$cleanAnswer"
    }

    fun extractMistakes(attempts: List<ExamAttempt>): List<MistakeEntry> {
        val deduped = linkedMapOf<String, MistakeEntry>()
        attempts
            .filter { it.sectionCode == MISTAKE_SECTION_CODE }
            .forEach { att ->
                val parts = att.userResponseSnippet.split(SEP)
                val key = parts.getOrNull(0)?.trim().orEmpty().ifEmpty { att.id }
                val prompt = parts.getOrNull(1)?.trim().orEmpty().ifEmpty { att.title }
                val answer = parts.getOrNull(2)?.trim().orEmpty()
                if (key !in deduped && prompt.isNotBlank() && answer.isNotBlank()) {
                    deduped[key] = MistakeEntry(
                        key = key,
                        cefr = att.cefrLevel.ifBlank { "A1" },
                        sourceTitle = att.title,
                        prompt = prompt,
                        correctAnswer = answer,
                        explanation = att.feedbackSummary,
                        attemptDocId = att.id
                    )
                }
            }
        return deduped.values.toList()
    }

    fun buildKey(prompt: String, correctAnswer: String): String =
        "${prompt.trim().take(48)}_${correctAnswer.trim().take(24)}"
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')
            .ifEmpty { "mistake" }
}
