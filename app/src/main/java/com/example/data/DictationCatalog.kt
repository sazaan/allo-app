package com.example.data

import com.example.model.CefrLevel
import java.text.Normalizer

data class DictationItem(
    val id: String,
    val cefr: CefrLevel,
    val title: String,
    val frenchText: String,
    val englishMeaning: String,
    val focusNote: String
)

data class DictationGradeResult(
    val accuracyPercent: Int,
    val isPass: Boolean,
    val wordMatches: List<Pair<String, Boolean>>,
    val missingOrAccentCount: Int
)

object DictationCatalog {

    val frenchAccents: List<String> = listOf(
        "é", "è", "ê", "ë", "à", "â", "ç", "î", "ï", "ô", "ù", "û", "œ", "'"
    )

    val items: List<DictationItem> = listOf(
        // A1
        DictationItem(
            id = "dict_a1_1",
            cefr = CefrLevel.A1,
            title = "Polite Café Order",
            frenchText = "Bonjour madame, je voudrais un café crème, s'il vous plaît.",
            englishMeaning = "Hello ma'am, I would like a coffee with steamed milk, please.",
            focusNote = "Watch the grave accent in « crème » and circumflex in « plaît »."
        ),
        DictationItem(
            id = "dict_a1_2",
            cefr = CefrLevel.A1,
            title = "Introducing Yourself",
            frenchText = "Je m'appelle Claire et j'habite à Lyon près du parc.",
            englishMeaning = "My name is Claire and I live in Lyon near the park.",
            focusNote = "Distinguish preposition « à » (with grave accent) from verb « a »."
        ),
        DictationItem(
            id = "dict_a1_3",
            cefr = CefrLevel.A1,
            title = "Bakery Request",
            frenchText = "Deux croissants au beurre et une baguette fraîche, merci.",
            englishMeaning = "Two butter croissants and a fresh baguette, thank you.",
            focusNote = "Notice feminine « fraîche » with circumflex î."
        ),
        DictationItem(
            id = "dict_a1_4",
            cefr = CefrLevel.A1,
            title = "Asking the Time",
            frenchText = "Excusez-moi, à quelle heure part le train pour Genève ?",
            englishMeaning = "Excuse me, at what time does the train for Geneva leave?",
            focusNote = "Check the accent in « Genève » and « à »."
        ),

        // A2
        DictationItem(
            id = "dict_a2_1",
            cefr = CefrLevel.A2,
            title = "Weekend Routine (Passé Composé)",
            frenchText = "Hier matin, nous sommes allés au marché et nous avons acheté des pêches.",
            englishMeaning = "Yesterday morning, we went to the market and bought some peaches.",
            focusNote = "Aller takes être + plural agreement (« allés »); « pêches » uses ê."
        ),
        DictationItem(
            id = "dict_a2_2",
            cefr = CefrLevel.A2,
            title = "Pharmacy Visit",
            frenchText = "J'ai mal à la tête depuis hier soir, où est la pharmacie ?",
            englishMeaning = "I have had a headache since last night; where is the pharmacy?",
            focusNote = "« Où » (where) always carries a grave accent to contrast with « ou » (or)."
        ),
        DictationItem(
            id = "dict_a2_3",
            cefr = CefrLevel.A2,
            title = "Apartment Details",
            frenchText = "L'appartement est lumineux et se trouve au troisième étage.",
            englishMeaning = "The apartment is bright and is located on the third floor.",
            focusNote = "Notice silent -e and acute accents on « étage »."
        ),
        DictationItem(
            id = "dict_a2_4",
            cefr = CefrLevel.A2,
            title = "Québec Travel Note",
            frenchText = "Cet hiver, je vais prendre le train entre Montréal et Québec.",
            englishMeaning = "This winter, I am going to take the train between Montréal and Québec.",
            focusNote = "Accent aigu on « Montréal » and « Québec »."
        ),

        // B1
        DictationItem(
            id = "dict_b1_1",
            cefr = CefrLevel.B1,
            title = "Remote Work Opinion",
            frenchText = "Je crois que le télétravail permet de mieux concilier vie privée et carrière.",
            englishMeaning = "I believe remote work helps better balance private life and career.",
            focusNote = "Check both acute accents in « télétravail » and « privée »."
        ),
        DictationItem(
            id = "dict_b1_2",
            cefr = CefrLevel.B1,
            title = "Polite Workplace Email",
            frenchText = "Pourriez-vous me confirmer la réception de ce document avant vendredi ?",
            englishMeaning = "Could you confirm receipt of this document before Friday?",
            focusNote = "Conditional « Pourriez-vous » and acute accent on « réception »."
        ),
        DictationItem(
            id = "dict_b1_3",
            cefr = CefrLevel.B1,
            title = "Subjunctive Necessity",
            frenchText = "Il faut absolument que nous finissions ce projet dès cette semaine.",
            englishMeaning = "We absolutely must finish this project starting this week.",
            focusNote = "Subjunctive -iss- in « finissions » and grave accent on « dès »."
        ),
        DictationItem(
            id = "dict_b1_4",
            cefr = CefrLevel.B1,
            title = "Heritage Day Outing",
            frenchText = "S'il ne pleut pas dimanche, nous visiterons le château avec mes cousins.",
            englishMeaning = "If it doesn't rain on Sunday, we will visit the castle with my cousins.",
            focusNote = "Circumflex â in « château » and future « visiterons »."
        ),

        // B2
        DictationItem(
            id = "dict_b2_1",
            cefr = CefrLevel.B2,
            title = "TEF Formal Complaint",
            frenchText = "Malgré plusieurs relances, le chauffage de l'immeuble demeure en panne.",
            englishMeaning = "Despite several follow-ups, the building's heating remains out of order.",
            focusNote = "« Malgré » takes a noun directly (never add 'que')."
        ),
        DictationItem(
            id = "dict_b2_2",
            cefr = CefrLevel.B2,
            title = "Press Conditional",
            frenchText = "Selon le quotidien, la mairie envisagerait d'élargir la zone piétonne.",
            englishMeaning = "According to the daily paper, city hall is reportedly considering widening the pedestrian zone.",
            focusNote = "Journalistic conditional « envisagerait » + grave accent in « piétonne »."
        ),
        DictationItem(
            id = "dict_b2_3",
            cefr = CefrLevel.B2,
            title = "Third Conditional Regret",
            frenchText = "Si j'avais reçu votre courriel plus tôt, j'aurais modifié ma réservation.",
            englishMeaning = "If I had received your email earlier, I would have changed my reservation.",
            focusNote = "Notice cedilla ç in « reçu » and circumflex ô in « tôt »."
        ),
        DictationItem(
            id = "dict_b2_4",
            cefr = CefrLevel.B2,
            title = "Civic Debate",
            frenchText = "Grâce à cette réforme, l'accès aux transports publics s'est nettement amélioré.",
            englishMeaning = "Thanks to this reform, access to public transit has clearly improved.",
            focusNote = "Notice « Grâce » (â), « accès » (è), and reflexive agreement."
        ),

        // C1
        DictationItem(
            id = "dict_c1_1",
            cefr = CefrLevel.C1,
            title = "DALF C1 Concession",
            frenchText = "Quoi qu'on en dise, cette transition écologique s'avère désormais incontournable.",
            englishMeaning = "Whatever one may say, this green transition is now proving unavoidable.",
            focusNote = "Two words « Quoi qu' » (whatever) vs one word « Quoique » (although)."
        ),
        DictationItem(
            id = "dict_c1_2",
            cefr = CefrLevel.C1,
            title = "Diplomatic Understatement",
            frenchText = "Votre proposition ne manque pas d'intérêt, bien qu'elle suscite quelques réserves.",
            englishMeaning = "Your proposal is not without merit, although it raises some reservations.",
            focusNote = "Watch « intérêt » (ê) and subjunctive « bien qu'elle suscite »."
        ),
        DictationItem(
            id = "dict_c1_3",
            cefr = CefrLevel.C1,
            title = "Past Participle COD Agreement",
            frenchText = "Les preuves qu'ils ont recueillies ont convaincu l'ensemble du jury.",
            englishMeaning = "The evidence they gathered convinced the entire jury.",
            focusNote = "Preceding feminine plural COD « Les preuves » triggers « recueillies »."
        ),
        DictationItem(
            id = "dict_c1_4",
            cefr = CefrLevel.C1,
            title = "Double Pronoun Imperative",
            frenchText = "Cette clé est urgente : remettez-la-moi dès votre retour au bureau.",
            englishMeaning = "This key is urgent: hand it to me as soon as you get back to the office.",
            focusNote = "Hyphenated affirmative imperative « remettez-la-moi » + « dès »."
        ),

        // C2
        DictationItem(
            id = "dict_c2_1",
            cefr = CefrLevel.C2,
            title = "Causative Invariability Trap",
            frenchText = "Voici les archives anciennes que la conservatrice a fait restaurer à grands frais.",
            englishMeaning = "Here are the old archives that the curator had restored at great expense.",
            focusNote = "« Fait » + infinitive remains strictly invariable even after feminine plural « archives »."
        ),
        DictationItem(
            id = "dict_c2_2",
            cefr = CefrLevel.C2,
            title = "Adverb « Tout » Rule",
            frenchText = "Elles parurent toutes surprises mais tout heureuses de cette issue inattendue.",
            englishMeaning = "They appeared completely surprised yet quite happy with this unexpected outcome.",
            focusNote = "« Toutes » agrees before consonant ('surprises'), « tout » stays invariable before h muet ('heureuses')."
        ),
        DictationItem(
            id = "dict_c2_3",
            cefr = CefrLevel.C2,
            title = "Ne Explétif & Direct Pallier",
            frenchText = "Il convient de pallier ces lacunes avant qu'il ne soit trop tard.",
            englishMeaning = "It is fitting to remedy these shortcomings before it is too late.",
            focusNote = "« Pallier » takes a direct object (never 'à'), followed by « avant que » + ne explétif."
        ),
        DictationItem(
            id = "dict_c2_4",
            cefr = CefrLevel.C2,
            title = "Literary Rhetorical Poise",
            frenchText = "Aussi avons-nous différé la décision afin de préserver l'équilibre de l'ensemble.",
            englishMeaning = "Consequently, we postponed the decision so as to preserve the balance of the whole.",
            focusNote = "Sentence-initial « Aussi » + subject-verb inversion means 'therefore'."
        )
    )

    fun itemsForLevel(cefr: CefrLevel?): List<DictationItem> =
        if (cefr == null) items else items.filter { it.cefr == cefr }

    fun gradeDictation(expectedFrench: String, typedFrench: String): DictationGradeResult {
        val expectedWords = tokenizeWords(expectedFrench)
        val typedWords = tokenizeWords(typedFrench)
        if (expectedWords.isEmpty()) {
            return DictationGradeResult(100, true, emptyList(), 0)
        }

        val matches = expectedWords.mapIndexed { idx, expectedWord ->
            val typed = typedWords.getOrNull(idx).orEmpty()
            val exact = normalizeStrict(typed) == normalizeStrict(expectedWord)
            expectedWord to exact
        }

        val exactCount = matches.count { it.second }
        val pct = ((exactCount.toFloat() / expectedWords.size.toFloat()) * 100f).toInt()
        val accentOrWordMisses = expectedWords.size - exactCount
        return DictationGradeResult(
            accuracyPercent = pct,
            isPass = pct >= 80,
            wordMatches = matches,
            missingOrAccentCount = accentOrWordMisses
        )
    }

    private fun tokenizeWords(text: String): List<String> =
        text.replace('’', '\'')
            .replace(Regex("[.,!?;:«»\"()]"), " ")
            .trim()
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }

    private fun normalizeStrict(word: String): String =
        Normalizer.normalize(word.trim().lowercase().replace('’', '\''), Normalizer.Form.NFC)
}
