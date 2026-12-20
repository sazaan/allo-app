package com.example.data

import com.example.model.CefrLevel
import com.example.model.CulturalNote
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.StudyCard

data class GrammarSpotRow(
    val left: String,
    val right: String,
    val note: String
)

data class MiniDialogueLine(
    val speaker: String,
    val french: String,
    val english: String
)

data class WordGlossToken(
    val word: String,
    val roleOrMeaning: String
)

data class LessonTeachingGuide(
    val lessonId: String,
    val overviewSummary: String,
    val coreRuleTitle: String,
    val keyTakeaways: List<String>,
    val patternFormula: String,
    val patternExamples: List<GrammarSpotRow>,
    val dialogueTitle: String,
    val dialogueLines: List<MiniDialogueLine>,
    val culturalNote: CulturalNote = CulturalNotesCatalog.allNotes.first()
)

object LessonTeachingEngine {

    private val commonFrenchGlosses = mapOf(
        "je" to "I (subject)",
        "j'ai" to "I have",
        "j'y" to "I (go) there",
        "j'en" to "I (want/have) some",
        "tu" to "you (informal)",
        "il" to "he / it",
        "elle" to "she / it",
        "on" to "we / one",
        "nous" to "we",
        "vous" to "you (formal / plural)",
        "ils" to "they (masc. / mixed)",
        "elles" to "they (feminine)",
        "suis" to "am (être)",
        "es" to "are (être)",
        "est" to "is (être)",
        "sommes" to "are (être)",
        "êtes" to "are (être)",
        "sont" to "are (être)",
        "ai" to "have (avoir)",
        "as" to "have (avoir)",
        "a" to "has (avoir)",
        "avons" to "have (avoir)",
        "avez" to "have (avoir)",
        "ont" to "have (avoir)",
        "bonjour" to "hello / good day",
        "bonsoir" to "good evening",
        "merci" to "thank you",
        "beaucoup" to "very much",
        "voudrais" to "would like (polite)",
        "veux" to "want (direct)",
        "un" to "a / one (masc.)",
        "une" to "a / one (fem.)",
        "des" to "some (plural)",
        "le" to "the (masc.)",
        "la" to "the (fem.)",
        "l'addition" to "the bill",
        "les" to "the (plural)",
        "du" to "some / of the (m.)",
        "de" to "of / from",
        "et" to "and",
        "ou" to "or",
        "mais" to "but",
        "donc" to "therefore",
        "car" to "because",
        "ne" to "negation opener",
        "n'est" to "is not (part 1)",
        "pas" to "not (negation closer)",
        "jamais" to "never",
        "plus" to "more / no longer",
        "moins" to "less",
        "très" to "very",
        "trop" to "too much",
        "toujours" to "always / still",
        "ici" to "here",
        "là" to "there",
        "pour" to "for / in order to",
        "avec" to "with",
        "sans" to "without",
        "dans" to "in / inside",
        "sur" to "on / about",
        "chez" to "at someone's place",
        "par" to "by / through",
        "à" to "to / at / in",
        "au" to "to the / at the (m.)",
        "aux" to "to the / at the (pl.)",
        "c'est" to "it is / that is",
        "il faut" to "it is necessary",
        "cependant" to "however",
        "malgré" to "despite (+ noun)",
        "grâce" to "thanks (to)",
        "bien" to "well / although (+ que)",
        "que" to "that / whom / what",
        "qui" to "who / which (subject)",
        "où" to "where / when",
        "dont" to "whose / of which",
        "parce" to "because (+ que)",
        "quand" to "when",
        "combien" to "how much / many",
        "comment" to "how",
        "pourquoi" to "why",
        "excusez-moi" to "excuse me (formal)",
        "s'il" to "if it (part of please)",
        "plaît" to "pleases (s'il vous plaît)"
    )

    fun buildGuide(lesson: CurriculumLesson, unit: CurriculumUnit? = null): LessonTeachingGuide {
        val id = lesson.id
        val culturalNote = CulturalNotesCatalog.noteForLesson(lesson, unit)
        val specific = specificLessonGuide(lesson)
        if (specific != null) return specific.copy(culturalNote = culturalNote)

        val cards = lesson.studyCards
        val patternRows = cards.take(4).map { card ->
            val shortFr = card.french.substringBefore("—").trim()
            val shortEn = card.english.substringBefore("—").trim()
            GrammarSpotRow(left = shortFr, right = shortEn, note = card.tip)
        }
        val dialogueLines = buildDialogueFromCards(lesson, cards)

        val cefrGoal = when (lesson.cefr) {
            CefrLevel.A1 -> "Build core everyday French reflexes with clear pronunciation and polite phrasing."
            CefrLevel.A2 -> "Connect past, present, and near-future ideas smoothly for daily independence."
            CefrLevel.B1 -> "Express reasons, opinions, and workplace needs clearly (NCLC 5–6 benchmark)."
            CefrLevel.B2 -> "Nuance arguments with connectors, conditionals, and formal register (NCLC 7–8)."
            CefrLevel.C1 -> "Command subtle concessions, rhetorical synthesis, and idiomatic precision (NCLC 9–10)."
            CefrLevel.C2 -> "Achieve near-native literary, stylistic, and Francophone mastery (NCLC 11–12 / DALF C2)."
        }

        return LessonTeachingGuide(
            lessonId = id,
            overviewSummary = "${lesson.subtitle}. $cefrGoal",
            coreRuleTitle = "How « ${lesson.title} » Works",
            keyTakeaways = listOfNotNull(
                "Focus pattern: ${lesson.subtitle}",
                cards.getOrNull(0)?.tip,
                cards.getOrNull(1)?.tip,
                unit?.let { "Part of ${it.title}" }
            ).distinct().take(4),
            patternFormula = cards.firstOrNull()?.french ?: lesson.subtitle,
            patternExamples = patternRows,
            dialogueTitle = "See It in Real French Conversation",
            dialogueLines = dialogueLines,
            culturalNote = culturalNote
        )
    }

    fun wordBreakdown(card: StudyCard): List<WordGlossToken> {
        val rawWords = InteractiveChallengeBuilder.tokenizeFrenchSentence(card.french)
        return rawWords.take(10).map { word ->
            val clean = word.lowercase().replace('’', '\'')
            val gloss = commonFrenchGlosses[clean]
                ?: commonFrenchGlosses[clean.substringAfter('\'')]?.let { "($it)" }
                ?: inferRoleHint(clean)
            WordGlossToken(word = word, roleOrMeaning = gloss)
        }
    }

    private fun inferRoleHint(clean: String): String = when {
        clean.startsWith("l'") -> "elided 'the' + noun"
        clean.startsWith("d'") -> "elided 'of/from' + word"
        clean.startsWith("s'") || clean.startsWith("se") -> "reflexive pronoun"
        clean.startsWith("m'") -> "me / myself"
        clean.endsWith("ez") -> "vous verb form"
        clean.endsWith("ons") -> "nous verb form"
        clean.endsWith("ent") -> "plural verb / adverb"
        clean.endsWith("tion") || clean.endsWith("sion") -> "feminine noun"
        clean.endsWith("ment") -> "adverb (-ly) or masc. noun"
        clean.endsWith("é") || clean.endsWith("ée") -> "past participle / adj."
        else -> "key vocabulary"
    }

    private fun buildDialogueFromCards(
        lesson: CurriculumLesson,
        cards: List<StudyCard>
    ): List<MiniDialogueLine> {
        val c0 = cards.getOrNull(0)
        val c1 = cards.getOrNull(1)
        val c2 = cards.getOrNull(2)
        val lines = mutableListOf<MiniDialogueLine>()
        if (c0 != null) {
            lines += MiniDialogueLine("Pip", c0.french, c0.english)
        }
        if (c1 != null) {
            lines += MiniDialogueLine("Vous", c1.french, c1.english)
        }
        if (c2 != null) {
            lines += MiniDialogueLine("Pip", c2.french, c2.english)
        }
        if (lines.size < 2 && lesson.studyCards.isNotEmpty()) {
            val first = lesson.studyCards.first()
            lines += MiniDialogueLine("Vous", "Très bien, merci beaucoup !", "Very good, thank you very much!")
        }
        return lines
    }

    private fun specificLessonGuide(lesson: CurriculumLesson): LessonTeachingGuide? = when (lesson.id) {
        "a1_u1_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "In France, politeness starts before any request. Always open with « Bonjour » before asking a question—even in a busy bakery or café.",
            coreRuleTitle = "The French Politeness Rule (Tu vs. Vous)",
            keyTakeaways = listOf(
                "Say « Bonjour » (daytime) or « Bonsoir » (evening) first—skipping it feels abrupt.",
                "Use « vous » with strangers, shopkeepers, and adults you don't know well.",
                "Close every request with « s'il vous plaît » and say « Bonne journée ! » when leaving."
            ),
            patternFormula = "Bonjour ! + [Request / Introduction] + s'il vous plaît",
            patternExamples = listOf(
                GrammarSpotRow("Bonjour !", "Hello / Good day", "Default greeting until ~6 PM"),
                GrammarSpotRow("Comment allez-vous ?", "How are you? (formal)", "Use with strangers & elders"),
                GrammarSpotRow("Je m'appelle…", "My name is…", "Literally 'I call myself'"),
                GrammarSpotRow("Merci beaucoup !", "Thank you very much!", "Always welcome in shops")
            ),
            dialogueTitle = "Entering a Neighborhood Bakery",
            dialogueLines = listOf(
                MiniDialogueLine("Vous", "Bonjour ! Comment allez-vous ?", "Hello! How are you?"),
                MiniDialogueLine("Pip", "Très bien, merci ! Et vous ?", "Very well, thank you! And you?"),
                MiniDialogueLine("Vous", "Enchanté, je m'appelle Alex.", "Nice to meet you, my name is Alex."),
                MiniDialogueLine("Pip", "Merci beaucoup, bonne journée !", "Thank you very much, have a nice day!")
            )
        )

        "a1_u1_l2" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "Learn how to order food and drinks naturally without sounding demanding. French cafés reward calm politeness and clear gender articles (un vs. une).",
            coreRuleTitle = "Polite Ordering Formula: « Je voudrais… »",
            keyTakeaways = listOf(
                "« Je voudrais » (I would like) is far softer and more polite than « Je veux » (I want).",
                "Every French noun has gender: masculine uses « un », feminine uses « une ».",
                "Waiters won't rush your table—ask for « L'addition, s'il vous plaît » when ready to pay."
            ),
            patternFormula = "Je voudrais + [un / une + item] + , s'il vous plaît.",
            patternExamples = listOf(
                GrammarSpotRow("un café crème", "a coffee with cream", "café = masculine (un)"),
                GrammarSpotRow("un croissant", "a croissant", "croissant = masculine (un)"),
                GrammarSpotRow("une carafe d'eau", "a pitcher of tap water", "carafe = feminine (une), free!"),
                GrammarSpotRow("L'addition", "the check / bill", "l' replaces le/la before vowels")
            ),
            dialogueTitle = "Ordering at a Parisian Café",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Bonjour ! Qu'est-ce que vous prenez ?", "Hello! What are you having?"),
                MiniDialogueLine("Vous", "Je voudrais un café crème et un croissant, s'il vous plaît.", "I'd like a café crème and a croissant, please."),
                MiniDialogueLine("Pip", "Voici ! Et une carafe d'eau.", "Here you go! And a pitcher of water."),
                MiniDialogueLine("Vous", "C'est délicieux ! L'addition, s'il vous plaît.", "It's delicious! The bill, please.")
            )
        )

        "a1_u1_l3" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "French numbers from 1 to 69 are straightforward, while 70, 80, and 90 combine base-20 math. Learn to ask prices and pay smoothly by card or cash.",
            coreRuleTitle = "French Base-20 Math (70, 80, 90) & Prices",
            keyTakeaways = listOf(
                "70 = soixante-dix (60 + 10). Keep counting up to 79 (soixante-dix-neuf).",
                "80 = quatre-vingts (4 × 20). Drop the -s when another number follows (82 = quatre-vingt-deux).",
                "90 = quatre-vingt-dix (4 × 20 + 10). Ask prices with « C'est combien ? »."
            ),
            patternFormula = "C'est combien ? → Ça fait [amount] euros.",
            patternExamples = listOf(
                GrammarSpotRow("70 / 75", "soixante-dix / soixante-quinze", "60 + 10 / 60 + 15"),
                GrammarSpotRow("80 / 82", "quatre-vingts / quatre-vingt-deux", "4×20 / 4×20 + 2"),
                GrammarSpotRow("90 / 95", "quatre-vingt-dix / quatre-vingt-quinze", "4×20 + 10 / + 15"),
                GrammarSpotRow("par carte / sans contact", "by card / tap-to-pay", "Everyday checkout phrases")
            ),
            dialogueTitle = "At the Market Checkout",
            dialogueLines = listOf(
                MiniDialogueLine("Vous", "Bonjour, c'est combien pour les croissants ?", "Hello, how much for the croissants?"),
                MiniDialogueLine("Pip", "Ça fait douze euros cinquante.", "That comes to twelve euros fifty."),
                MiniDialogueLine("Vous", "Je paie par carte, sans contact.", "I'm paying by card, contactless."),
                MiniDialogueLine("Pip", "Merci, bonne journée !", "Thank you, have a nice day!")
            )
        )

        "a1_u1_l4" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "French spelling looks tricky until you learn 4 clear sound rules: accent marks change vowel sounds, ç softens C, nasal vowels drop final N, and silent endings often stay silent.",
            coreRuleTitle = "4 Keys to French Pronunciation",
            keyTakeaways = listOf(
                "é (accent aigu) = crisp 'ay' (/e/ in café); è/ê = open 'eh' (/ɛ/ in crème).",
                "ç (la cédille) forces C to sound like /s/ before a, o, u (garçon, français).",
                "an/en/in/on/un create nasal vowels—don't touch your tongue to the roof for a hard N!",
                "Most final consonants (-t, -s, -d, -x) are silent unless linked via Liaison (les_amis = /z/)."
            ),
            patternFormula = "Silent end + next vowel → Liaison (/z/, /n/, /t/)",
            patternExamples = listOf(
                GrammarSpotRow("café vs. crème", "é (/e/) vs. è (/ɛ/)", "Accents tell you the exact vowel"),
                GrammarSpotRow("français / ça va", "ç = /s/", "Without ç, 'ca' sounds like 'ka'"),
                GrammarSpotRow("bon / croissant", "Nasal /ɔ̃/ & /ɑ̃/", "Keep final N silent"),
                GrammarSpotRow("les amis", "/le.z‿a.mi/", "Silent S links as /z/ before vowel")
            ),
            dialogueTitle = "Sounding Natural in Conversation",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Bonjour ! Un bon café crème ?", "Hello! A good café crème?"),
                MiniDialogueLine("Vous", "Oui, mes amis arrivent dans cinq minutes.", "Yes, my friends arrive in five minutes."),
                MiniDialogueLine("Pip", "Parfait, votre français est très clair !", "Perfect, your French is very clear!")
            )
        )

        "a1_u2_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "« Être » (to be) and « Avoir » (to have) are the two backbone verbs of French. Watch out for one classic trap: French uses AVOIR for age, hunger, thirst, and feelings!",
            coreRuleTitle = "Être (Identity) vs. Avoir (Age & States)",
            keyTakeaways = listOf(
                "Use ÊTRE for identity, jobs, nationalities, and location: « Je suis étudiant. »",
                "Use AVOIR for possession AND age/hunger/thirst: « J'ai 25 ans », « J'ai faim ».",
                "Never translate 'I am 25' word-for-word as *Je suis 25 ans*—always use « J'ai »."
            ),
            patternFormula = "Identity = Être | Age / Hunger / Thirst = Avoir",
            patternExamples = listOf(
                GrammarSpotRow("je suis / j'ai", "I am / I have", "Note j'ai elides je + ai"),
                GrammarSpotRow("tu es / tu as", "you are / you have", "Informal singular"),
                GrammarSpotRow("il est / il a", "he is / he has", "Used with elle / on too"),
                GrammarSpotRow("nous sommes / avons", "we are / we have", "vous êtes / vous avez; ils sont / ont")
            ),
            dialogueTitle = "Getting to Know Someone",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Tu es étudiant à Paris ?", "Are you a student in Paris?"),
                MiniDialogueLine("Vous", "Oui, je suis étudiant et j'ai vingt-cinq ans.", "Yes, I am a student and I am 25 years old."),
                MiniDialogueLine("Pip", "Super ! Tu as faim ?", "Great! Are you hungry?"),
                MiniDialogueLine("Vous", "Oui, j'ai très faim !", "Yes, I am very hungry!")
            )
        )

        "a1_u2_l2" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "Over 85% of French verbs end in -ER and follow one predictable pattern. To make ANY sentence negative, wrap the conjugated verb with « ne » and « pas » like a sandwich.",
            coreRuleTitle = "-ER Verb Endings & The « ne … pas » Sandwich",
            keyTakeaways = listOf(
                "Drop -ER and add: je -e, tu -es, il/elle -e, nous -ons, vous -ez, ils/elles -ent.",
                "Notice je, tu, il, and ils forms all sound identical aloud—only -ons and -ez change sound!",
                "Negation wraps the verb: Subject + ne (or n') + verb + pas."
            ),
            patternFormula = "Subject + ne + [conjugated verb] + pas",
            patternExamples = listOf(
                GrammarSpotRow("je parle / nous parlons", "I speak / we speak", "-e (silent) vs. -ons (/ɔ̃/)"),
                GrammarSpotRow("vous parlez / ils parlent", "you speak / they speak", "-ez (/e/) vs. -ent (silent!)"),
                GrammarSpotRow("Je ne parle pas…", "I do not speak…", "ne before verb, pas after"),
                GrammarSpotRow("Je n'aime pas…", "I do not like…", "ne becomes n' before a vowel")
            ),
            dialogueTitle = "Chatting About Languages",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Vous parlez français tous les jours ?", "Do you speak French every day?"),
                MiniDialogueLine("Vous", "Oui, je pratique le matin, mais je ne travaille pas le soir.", "Yes, I practice in the morning, but I don't work in the evening.")
            )
        )

        "a2_u1_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "To tell completed stories in the past (what you ate, saw, or did yesterday), French uses the Passé Composé: a helper verb (usually Avoir) + a Past Participle.",
            coreRuleTitle = "Passé Composé = Avoir + Past Participle",
            keyTakeaways = listOf(
                "-ER verbs end in -é (manger → j'ai mangé). -IR verbs end in -i (finir → j'ai fini).",
                "Common irregular participles to memorize: faire → fait, voir → vu, prendre → pris, boire → bu.",
                "In negation, « ne … pas » wraps only the helper verb: « Je n'ai pas vu »."
            ),
            patternFormula = "Subject + [ai / as / a / avons / avez / ont] + Past Participle",
            patternExamples = listOf(
                GrammarSpotRow("J'ai mangé", "I ate / have eaten", "Regular -ER → -é"),
                GrammarSpotRow("Tu as fini", "You finished", "Regular -IR → -i"),
                GrammarSpotRow("Elle a fait / pris", "She did / took", "Key irregular participles"),
                GrammarSpotRow("Je n'ai pas vu", "I didn't see", "ne...pas hugs 'ai'")
            ),
            dialogueTitle = "Talking About Yesterday",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Qu'est-ce que tu as fait hier ?", "What did you do yesterday?"),
                MiniDialogueLine("Vous", "J'ai pris le train et j'ai visité un musée.", "I took the train and I visited a museum."),
                MiniDialogueLine("Pip", "Tu as aimé ?", "Did you like it?"),
                MiniDialogueLine("Vous", "Oui, j'ai vu des tableaux magnifiques !", "Yes, I saw magnificent paintings!")
            )
        )

        "a2_u1_l2" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "A special group of ~16 movement/change verbs (like aller, venir, partir, arriver) plus ALL reflexive verbs use ÊTRE instead of Avoir in the past—and their ending must agree with the subject!",
            coreRuleTitle = "DR & MRS VANDERTRAMP: Être + Agreement",
            keyTakeaways = listOf(
                "Use ÊTRE for movement/state-change verbs: aller (allé), venir (venu), partir (parti), arriver (arrivé), rester (resté).",
                "Add -e if the subject is feminine, and -s if plural: « Elle est partie », « Ils sont allés ».",
                "ALL reflexive verbs (se lever, s'amuser) also take ÊTRE: « Je me suis levé(e) »."
            ),
            patternFormula = "Subject + [suis / es / est / sommes / êtes / sont] + Participle (+e / +s)",
            patternExamples = listOf(
                GrammarSpotRow("Il est allé / Elle est allée", "He went / She went", "Add -e for feminine subject"),
                GrammarSpotRow("Ils sont venus / Elles sont venues", "They came", "Add -s / -es for plural"),
                GrammarSpotRow("Nous sommes partis", "We left", "Use être for movement"),
                GrammarSpotRow("Je me suis réveillé(e)", "I woke up", "Reflexives always use être")
            ),
            dialogueTitle = "Weekend Travel Recap",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "À quelle heure es-tu arrivée à Lyon ?", "What time did you arrive in Lyon?"),
                MiniDialogueLine("Vous", "Je suis partie à 8h et je suis arrivée à midi.", "I left at 8 AM and arrived at noon.")
            )
        )

        "b1_u1_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "Sound fluent fast by avoiding noun repetition! French places object pronouns BEFORE the conjugated verb: COD replaces direct objects, COI replaces 'à + person', Y replaces places, and EN replaces quantities/'de'.",
            coreRuleTitle = "Where Object Pronouns Go (COD, COI, Y, EN)",
            keyTakeaways = listOf(
                "Direct object (no à): le / la / l' / les → « Je regarde le film » → « Je le regarde ».",
                "Indirect person (à + person): lui (to him/her), leur (to them) → « Je lui parle ».",
                "Y replaces « à / dans / chez + place » (« J'y vais »). EN replaces « de / du / numbers » (« J'en veux deux »)."
            ),
            patternFormula = "Subject + (ne) + [me/te/se] + [le/la/les] + [lui/leur] + [y] + [en] + Verb + (pas)",
            patternExamples = listOf(
                GrammarSpotRow("Je le connais.", "I know him/it.", "Direct object (COD)"),
                GrammarSpotRow("Je lui téléphone.", "I call him/her.", "Téléphoner À → COI (lui)"),
                GrammarSpotRow("J'y vais demain.", "I'm going there tomorrow.", "Y replaces 'à + place'"),
                GrammarSpotRow("J'en prends trois.", "I'll take three (of them).", "EN keeps numbers/quantities")
            ),
            dialogueTitle = "Smooth Everyday Replies",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Tu as parlé à Claire au sujet du dossier ?", "Did you speak to Claire about the file?"),
                MiniDialogueLine("Vous", "Oui, je lui ai envoyé un message et j'y pense encore.", "Yes, I sent her a message and I'm still thinking about it.")
            )
        )

        "b1_u2_l2" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "The Subjunctive isn't a tense—it's a mood expressing necessity, emotion, doubt, or concession after « que ». Mastering 5 triggers + 4 irregular stems pushes your French solidly into B1–B2.",
            coreRuleTitle = "Subjunctive Triggers & Formation",
            keyTakeaways = listOf(
                "Main triggers: « Il faut que », « Bien que », « Je veux que », « Pour que », « Avant que ».",
                "Regular formation: take ils/elles present stem + -e, -es, -e, -ions, -iez, -ent.",
                "Top 4 irregulars to master: être (sois/soit), avoir (aie/ait), faire (fasse), aller (aille)."
            ),
            patternFormula = "[Trigger + QUE] + Subject + Verb in Subjunctive",
            patternExamples = listOf(
                GrammarSpotRow("Il faut qu'il vienne.", "He must come.", "venir → ils viennent → vienne"),
                GrammarSpotRow("Bien qu'elle soit fatiguée…", "Although she is tired…", "être → soit (very high frequency!)"),
                GrammarSpotRow("Pour que vous puissiez…", "So that you can…", "pouvoir → puiss-"),
                GrammarSpotRow("Il vaut mieux que tu fasses…", "It's better that you do…", "faire → fasses")
            ),
            dialogueTitle = "Negotiating Deadlines at Work",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Bien que le délai soit court, il faut que nous finissions ce rapport.", "Although the deadline is short, we must finish this report."),
                MiniDialogueLine("Vous", "D'accord, pour que tout soit prêt demain, je m'y mets tout de suite.", "Agreed, so that everything is ready tomorrow, I'll get started right away.")
            )
        )

        "b2_u1_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "Express unreal past conditions and regrets (what WOULD HAVE happened IF something HAD been done) using the 3rd-conditional structure required for B2 / NCLC 7+ fluency.",
            coreRuleTitle = "3rd Conditional: Si + Plus-Que-Parfait → Conditionnel Passé",
            keyTakeaways = listOf(
                "Condition clause: Si + avait / était + Past Participle (plus-que-parfait).",
                "Result clause: aurait / serait + Past Participle (conditionnel passé).",
                "Never put 'conditionnel' directly after « si » in standard French: « Si j'avais su » (NOT *si j'aurais su*)."
            ),
            patternFormula = "Si + Subject + [avait/était + PP] , Subject + [aurait/serait + PP]",
            patternExamples = listOf(
                GrammarSpotRow("Si j'avais révisé…", "If I had revised…", "Plus-que-parfait (avais + révisé)"),
                GrammarSpotRow("…j'aurais réussi.", "…I would have passed.", "Conditionnel passé (aurais + réussi)"),
                GrammarSpotRow("Si elle était partie tôt…", "If she had left early…", "Être verbs keep agreement (-e)"),
                GrammarSpotRow("J'aurais dû vérifier.", "I should have checked.", "Devoir in conditionnel passé = regret")
            ),
            dialogueTitle = "Reflecting on an Exam Attempt",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Si tu avais relu ta lettre, aurais-tu gagné des points ?", "If you had proofread your letter, would you have gained points?"),
                MiniDialogueLine("Vous", "Oui, j'aurais certainement obtenu le niveau B2 plus vite !", "Yes, I would certainly have reached B2 level faster!")
            )
        )

        "b2_u3_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "High-scoring TEF & TCF essays and oral debates never sound one-sided. Use the « Certes… Mais / En revanche » concession structure to acknowledge an opposing view before refuting it.",
            coreRuleTitle = "The B2 Persuasion Arc: Concede → Pivot → Prove",
            keyTakeaways = listOf(
                "Open by conceding partially with « Certes », « Il est vrai que », or « Bien que (+ subj.) ».",
                "Pivot firmly using « Cependant », « Toutefois », or « En revanche ».",
                "Anchor your own point with « Force est de constater que » or concrete examples."
            ),
            patternFormula = "Certes + [Concession] , mais / toutefois + [Counter-argument] + car [Evidence]",
            patternExamples = listOf(
                GrammarSpotRow("Certes, cette mesure coûte cher…", "Admittedly, this policy is costly…", "Shows balanced critical thinking"),
                GrammarSpotRow("…toutefois, elle reste indispensable.", "…however, it remains essential.", "Formal pivot superior to plain 'mais'"),
                GrammarSpotRow("À long terme, il s'avère que…", "In the long run, it turns out that…", "Elevates essay coherence"),
                GrammarSpotRow("Force est de constater que…", "One must acknowledge that…", "Strong B2–C1 framing phrase")
            ),
            dialogueTitle = "Debating Remote Work in TCF Tâche 3",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Le télétravail isole les équipes, non ?", "Remote work isolates teams, doesn't it?"),
                MiniDialogueLine("Vous", "Certes, le lien spontané diminue ; toutefois, la productivité et l'équilibre de vie progressent nettement.", "Admittedly, spontaneous connection drops; however, productivity and work-life balance improve clearly.")
            )
        )

        "c1_u1_l1", "c1_u2_l1" -> LessonTeachingGuide(
            lessonId = lesson.id,
            overviewSummary = "At C1 (NCLC 9–12), precision comes from choosing the exact mood after nuanced conjunctions: « quand bien même » triggers the conditional, whereas « quoique » and « sans que » demand the subjunctive.",
            coreRuleTitle = "C1 Nuance: Concessive Conjunctions & Subjunctive Past",
            keyTakeaways = listOf(
                "« Quoique » (although) & « Bien que » + Subjunctive (or Subjunctive Past: « bien qu'il ait échoué »).",
                "« Quand bien même » (even if) + Conditional (present or past) expresses strong hypothetical concession.",
                "Avoid « *malgré que* » in formal exams—use « malgré + noun » or « bien que + subjunctive »."
            ),
            patternFormula = "Quoique / Bien que + [Subj. Present or Past] | Quand bien même + [Conditional]",
            patternExamples = listOf(
                GrammarSpotRow("Bien qu'il ait échoué…", "Although he failed…", "Subjunctive Past (ait + PP)"),
                GrammarSpotRow("Quand bien même il refuserait…", "Even if he were to refuse…", "Formal hypothetical concession"),
                GrammarSpotRow("Sans pour autant renoncer", "Without giving up for all that", "Clean idiomatic qualifier"),
                GrammarSpotRow("Pallier cette lacune", "To remedy this shortcoming", "Direct transitive verb—no 'à'!")
            ),
            dialogueTitle = "C1 Diplomatic Panel Discussion",
            dialogueLines = listOf(
                MiniDialogueLine("Pip", "Ce projet comporte des risques financiers importants.", "This project carries major financial risks."),
                MiniDialogueLine("Vous", "Quoique les coûts initiaux soient élevés, nous devons pallier ces lacunes sans pour autant freiner l'innovation.", "Although initial costs are high, we must address these gaps without slowing innovation.")
            )
        )

        else -> null
    }
}
