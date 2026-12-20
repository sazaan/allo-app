package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.BoutiqueItem
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.DailyLog
import com.example.model.DailyQuest
import com.example.model.LearnerProfile
import com.example.model.QuestionKind

object FrenchCurriculumCatalog {

    val boutiqueItems: List<BoutiqueItem> = listOf(
        BoutiqueItem("none", "Classic Crest", "Pip's natural golden crest", "hat", 0),
        BoutiqueItem("hat_beret", "Parisian Beret", "Left Bank artist chic for Pip", "hat", 40),
        BoutiqueItem("hat_glasses", "Café Glasses", "Golden round literary spectacles", "hat", 65),
        BoutiqueItem("hat_bowtie", "Bistro Bowtie", "Champagne-gold bow for formal French", "hat", 80),
        BoutiqueItem("hat_crown", "Sovereign Crown", "For C1–C2 & NCLC 12 champions", "hat", 150),
        BoutiqueItem("scarf_sage", "Sage Parisian Scarf", "Pip's signature soft sage knit", "scarf", 0),
        BoutiqueItem("scarf_gold", "Champagne Gold Scarf", "Warm sunlit harvest weave", "scarf", 45),
        BoutiqueItem("scarf_rose", "Bordeaux Rose Scarf", "Velvet evening promenade tone", "scarf", 60),
        BoutiqueItem("scarf_royal", "Seine Blue Scarf", "Crisp river-breeze twilight weave", "scarf", 75)
    )

    val allUnits: List<CurriculumUnit> by lazy {
        FrenchA1Curriculum.units +
            FrenchA1ExpansionCurriculum.units +
            FrenchA2Curriculum.units +
            FrenchA2ExpansionCurriculum.units +
            FrenchB1Curriculum.units +
            FrenchB1ExpansionCurriculum.units +
            FrenchB2Curriculum.units +
            FrenchB2ExpansionCurriculum.units +
            FrenchC1Curriculum.units +
            FrenchC1ExpansionCurriculum.units +
            FrenchC2Curriculum.units +
            FrenchC2ExpansionCurriculum.units
    }

    val totalLessonsCount: Int by lazy { allUnits.sumOf { it.lessons.size } }

    fun unitsForLevel(level: CefrLevel): List<CurriculumUnit> = allUnits.filter { it.cefr == level }

    fun isLessonUnlocked(lesson: CurriculumLesson, unit: CurriculumUnit, profile: LearnerProfile): Boolean {
        if (!isUnitUnlocked(unit, profile)) return false
        if (lesson.orderInUnit == 1) return true
        val previous = unit.lessons.find { it.orderInUnit == lesson.orderInUnit - 1 } ?: return true
        return previous.id in profile.completedLessonIds
    }

    fun isUnitUnlocked(unit: CurriculumUnit, profile: LearnerProfile): Boolean {
        if (unit.cefr.code in profile.unlockedCefrLevels && unit.orderInLevel == 1) return true
        val levelUnits = unitsForLevel(unit.cefr)
        if (unit.orderInLevel > 1) {
            val prevUnit = levelUnits.find { it.orderInLevel == unit.orderInLevel - 1 }
            return prevUnit != null && prevUnit.id in profile.passedUnitRevisionIds
        }
        val prevCefr = CefrLevel.entries.getOrNull(unit.cefr.ordinal - 1) ?: return true
        val lastPrevUnit = unitsForLevel(prevCefr).maxByOrNull { it.orderInLevel } ?: return true
        return (lastPrevUnit.id in profile.passedUnitRevisionIds) || (unit.cefr.code in profile.unlockedCefrLevels)
    }

    fun isUnitRevisionUnlocked(unit: CurriculumUnit, profile: LearnerProfile): Boolean {
        if (!isUnitUnlocked(unit, profile)) return false
        return unit.lessons.all { it.id in profile.completedLessonIds }
    }

    fun rankTitleForXp(weeklyXp: Long): String = when {
        weeklyXp >= 1000 -> "Académicien C2"
        weeklyXp >= 600 -> "Bordeaux Grandmaster"
        weeklyXp >= 350 -> "Littéraire"
        weeklyXp >= 180 -> "Flâneur"
        weeklyXp >= 60 -> "Voyageur"
        else -> "Novice"
    }

    fun dailyQuestsFor(todayLog: DailyLog?): List<DailyQuest> {
        val claimed = todayLog?.claimedQuestIds ?: emptyList()
        val xp = (todayLog?.xpEarned ?: 0L).toInt()
        val lessons = (todayLog?.lessonsPassed ?: 0L).toInt()
        val translationsOrPron = ((todayLog?.translationsCount ?: 0L) + (todayLog?.pronunciationsCount ?: 0L)).toInt()
        return listOf(
            DailyQuest(
                id = "quest_xp_30",
                title = "Morning Espresso",
                subtitle = "Earn 30 XP today across any activity",
                currentProgress = xp.coerceAtMost(30),
                targetProgress = 30,
                plumeReward = 15,
                claimed = "quest_xp_30" in claimed
            ),
            DailyQuest(
                id = "quest_lesson_1",
                title = "Pass a Mastery Test",
                subtitle = "Complete & pass 1 lesson or unit revision test",
                currentProgress = (lessons + (todayLog?.unitRevisionsPassed ?: 0L).toInt()).coerceAtMost(1),
                targetProgress = 1,
                plumeReward = 20,
                claimed = "quest_lesson_1" in claimed
            ),
            DailyQuest(
                id = "quest_voice_2",
                title = "Parler avec Pip",
                subtitle = "Complete 2 live translations or pronunciation checks",
                currentProgress = translationsOrPron.coerceAtMost(2),
                targetProgress = 2,
                plumeReward = 20,
                claimed = "quest_voice_2" in claimed
            )
        )
    }

    fun placementQuestionsFor(targetLevel: CefrLevel): List<AssessmentQuestion> = when (targetLevel) {
        CefrLevel.A2 -> listOf(
            AssessmentQuestion("pl_a2_1", QuestionKind.FILL_BLANK, "« J'___ très soif après la marche. »", null, listOf("ai", "suis", "voudrais", "fais"), 0, "Avoir soif = to be thirsty."),
            AssessmentQuestion("pl_a2_2", QuestionKind.MULTIPLE_CHOICE, "Choose the accurate negative sentence:", null, listOf("Nous ne travaillons pas le samedi.", "Nous pas travaillons le samedi.", "Nous travaillons ne pas.", "Nous ne travaillons le samedi."), 0, "ne...pas wraps the conjugated verb."),
            AssessmentQuestion("pl_a2_3", QuestionKind.LISTENING_CHOICE, "Listen to Pip:", "Allez tout droit, puis tournez à gauche après la boulangerie.", listOf("Go straight, then turn left after the bakery.", "Turn right at the café.", "Wait at the station.", "Pay by card."), 0, "Directions comprehension."),
            AssessmentQuestion("pl_a2_4", QuestionKind.FILL_BLANK, "« Je ne mange pas ___ fromage. »", null, listOf("de", "du", "des", "de la"), 0, "Negative partitive shifts du/de la/des to de/d'."),
            AssessmentQuestion("pl_a2_5", QuestionKind.FILL_BLANK, "Complete the near future: « Demain, nous ___ visiter le Louvre. »", null, listOf("allons", "irons", "sommes allés", "venons"), 0, "Futur proche = aller + infinitive."),
            AssessmentQuestion("pl_a2_6", QuestionKind.MULTIPLE_CHOICE, "Select the accurate feminine agreement: « C'est une ___ appartement / maison ? »", null, listOf("Ce sont de vieilles maisons / un nouvel appartement.", "Un nouveau appartement / une vieil maison.", "Une beau maison / un bel livre.", "Des vieux amies."), 0, "Nouvel precedes masculine vowel/h muet; vieilles agrees feminine plural.")
        )
        CefrLevel.B1 -> listOf(
            AssessmentQuestion("pl_b1_1", QuestionKind.FILL_BLANK, "« Hier, Sophie ___ à Lyon en train. » (aller)", null, listOf("est allée", "a allé", "est allé", "allait"), 0, "Aller takes être + feminine agreement."),
            AssessmentQuestion("pl_b1_2", QuestionKind.MULTIPLE_CHOICE, "Translate: 'This book is better than the other.'", null, listOf("Ce livre est meilleur que l'autre.", "Ce livre est plus bon que l'autre.", "Ce livre est mieux que l'autre.", "Ce livre est moins bien."), 0, "Meilleur is the comparative adjective (never 'plus bon')."),
            AssessmentQuestion("pl_b1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Il neigeait quand je suis sorti de chez moi.", listOf("It was snowing when I left home.", "It will snow tomorrow.", "I stayed home because of snow.", "I bought a warm coat."), 0, "Imparfait background vs passé composé sudden event."),
            AssessmentQuestion("pl_b1_4", QuestionKind.FILL_BLANK, "« Depuis ___ habitez-vous dans ce quartier ? »", null, listOf("quand", "quelles", "où", "qui"), 0, "Depuis quand asks how long (ongoing into present)."),
            AssessmentQuestion("pl_b1_5", QuestionKind.FILL_BLANK, "Polite conditional request: « ___ me passer le sel, s'il vous plaît ? »", null, listOf("Pourriez-vous", "Pouvez-tu", "Pourrez-vous", "Puissiez-vous"), 0, "Conditionnel de politesse: Pourriez-vous."),
            AssessmentQuestion("pl_b1_6", QuestionKind.MULTIPLE_CHOICE, "Identify the direct object agreement: « La robe que j'ai ___ hier était en lin. » (acheter)", null, listOf("achetée", "acheté", "achetés", "acheter"), 0, "Preceding COD 'la robe' triggers feminine agreement → achetée.")
        )
        CefrLevel.B2 -> listOf(
            AssessmentQuestion("pl_b2_1", QuestionKind.FILL_BLANK, "« Tu as vu Paul ? Oui, je ___ ai parlé ce matin. »", null, listOf("lui", "le", "y", "en"), 0, "Parler à quelqu'un → indirect object pronoun lui."),
            AssessmentQuestion("pl_b2_2", QuestionKind.FILL_BLANK, "« Il faut que vous ___ prêts avant midi. » (être)", null, listOf("soyez", "êtes", "serez", "étiez"), 0, "Il faut que + subjunctive."),
            AssessmentQuestion("pl_b2_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Si j'ai le temps, je finirai le rapport ce soir.", listOf("If I have time, I will finish the report tonight.", "If I had time, I would finish.", "I finished the report yesterday.", "I don't have time."), 0, "Si + présent → futur simple."),
            AssessmentQuestion("pl_b2_4", QuestionKind.MULTIPLE_CHOICE, "Positive cause connector:", null, listOf("Grâce à", "À cause de", "Malgré", "Quoique"), 0, "Grâce à (+ noun) introduces positive causes."),
            AssessmentQuestion("pl_b2_5", QuestionKind.FILL_BLANK, "Relative pronoun after 'parler DE': « C'est le projet ___ je vous ai parlé. »", null, listOf("dont", "que", "qui", "où"), 0, "DE + chose → dont."),
            AssessmentQuestion("pl_b2_6", QuestionKind.MULTIPLE_CHOICE, "Passive vs active French idiom:", null, listOf("Le nouveau décret sera publié dès demain.", "Le nouveau décret est publié par on.", "Des règles ont été écrit par lui.", "On a parlé de ça à les journalistes."), 0, "Passive future + clean agreement.")
        )
        CefrLevel.C1 -> listOf(
            AssessmentQuestion("pl_c1_1", QuestionKind.FILL_BLANK, "« Si elle ___ plus tôt, elle aurait vu le directeur. »", null, listOf("était arrivée", "est arrivée", "arrivait", "arrivera"), 0, "Si + plus-que-parfait → conditionnel passé."),
            AssessmentQuestion("pl_c1_2", QuestionKind.MULTIPLE_CHOICE, "Purpose phrase with same subject:", null, listOf("Il s'entraîne afin de réussir.", "Il s'entraîne afin qu'il réussisse.", "Il s'entraîne pour que réussir.", "Il s'entraîne à moins de réussir."), 0, "Afin de + infinitive when subject matches."),
            AssessmentQuestion("pl_c1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Quoi qu'on en dise, cette réforme était indispensable.", listOf("Whatever people say, this reform was essential.", "Because everyone agreed, it passed.", "Although it failed, we tried.", "I should have voted earlier."), 0, "C1 concessive nuance."),
            AssessmentQuestion("pl_c1_4", QuestionKind.FILL_BLANK, "« ___ ce retard soit regrettable, nous poursuivons. »", null, listOf("Bien que", "Parce que", "Puisque", "Afin que"), 0, "Bien que + subjunctive."),
            AssessmentQuestion("pl_c1_5", QuestionKind.FILL_BLANK, "Verbal adjective vs participle: « Elle a avancé des preuves vraiment ___ . »", null, listOf("convaincantes", "convainquantes", "convainquant", "convaincant"), 0, "Verbal adjective agrees in feminine plural and drops 'u' → convaincantes."),
            AssessmentQuestion("pl_c1_6", QuestionKind.MULTIPLE_CHOICE, "Double pronoun affirmative imperative ('Give it [la clé] to me'):", null, listOf("Donne-la-moi !", "Donne-moi-la !", "Me la donne !", "Donne-le-moi !"), 0, "Affirmative imperative places COD before moi.")
        )
        CefrLevel.C2 -> listOf(
            AssessmentQuestion("pl_c2_1", QuestionKind.FILL_BLANK, "C2 agreement trap: « Elles étaient ___ surprises mais ___ heureuses de ce dénouement. »", null, listOf("toutes / tout", "tout / toutes", "toutes / toutes", "toute / tout"), 0, "Adverb 'tout' agrees before feminine consonant ('surprises') but stays invariable before silent h/vowel ('heureuses')!"),
            AssessmentQuestion("pl_c2_2", QuestionKind.FILL_BLANK, "Causative agreement trap: « Voici les archives qu'il a ___ numériser. »", null, listOf("fait", "faites", "faits", "faite"), 0, "'Fait' + infinitive is strictly invariable!"),
            AssessmentQuestion("pl_c2_3", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free academic C1/C2 sentence:", null, listOf("Il convient de pallier ces lacunes avant qu'il ne soit trop tard.", "Il convient de pallier à ces lacunes avant qu'il est tard.", "Malgré qu'il ait réussi, il pallie aux écueils.", "Quoique qu'il dise, il a tort."), 0, "Pallier takes direct object (no à) + avant que + ne explétif + subjunctive."),
            AssessmentQuestion("pl_c2_4", QuestionKind.LISTENING_CHOICE, "Listen to the rhetorical transition:", "Loin d'être anodin, ce choix reviendrait à ouvrir la boîte de Pandore, ne fût-ce que symboliquement.", listOf("Far from trivial, this choice would amount to opening Pandora's box, even just symbolically.", "This trivial choice solves everything neatly.", "Boxes remained sealed permanently.", "Symbolism has no relevance here."), 0, "Revenir à + ne fût-ce que + literary idiom."),
            AssessmentQuestion("pl_c2_5", QuestionKind.FILL_BLANK, "Subtle mood switch: « Il me semble que cette thèse ___ solide, quoiqu'il ___ encore quelques zones d'ombre. »", null, listOf("est / subsiste", "soit / subsiste", "est / subsistera", "soit / existe"), 0, "'Il me semble que' takes indicative ('est'); 'quoique' takes subjunctive ('subsiste')."),
            AssessmentQuestion("pl_c2_6", QuestionKind.MULTIPLE_CHOICE, "What does initial « Aussi » mean with inversion in « Aussi avons-nous différé le vote »?", null, listOf("Therefore / Consequently", "Also / As well", "Almost", "Although"), 0, "Sentence-initial Aussi + inversion expresses logical consequence.")
        )
        CefrLevel.A1 -> emptyList()
    }

    val diagnosticPlacementQuestions: List<AssessmentQuestion> = listOf(
        AssessmentQuestion(
            id = "diag_1_a1",
            kind = QuestionKind.MULTIPLE_CHOICE,
            prompt = "A1 • How do you politely order a coffee in a Parisian café?",
            frenchAudioPrompt = "Bonjour, je voudrais un café crème, s'il vous plaît.",
            options = listOf(
                "Bonjour, je voudrais un café crème, s'il vous plaît.",
                "Donne-moi café maintenant.",
                "Je suis un café crème merci.",
                "Tu veux un café pour moi ?"
            ),
            correctIndex = 0,
            explanation = "Always greet with « Bonjour », use polite « je voudrais », and finish with « s'il vous plaît »."
        ),
        AssessmentQuestion(
            id = "diag_2_a2",
            kind = QuestionKind.FILL_BLANK,
            prompt = "A2 • Complete the past tense: « Hier, Marie ___ au marché avec sa sœur. » (aller)",
            frenchAudioPrompt = null,
            options = listOf("est allée", "a allé", "est allé", "allera"),
            correctIndex = 0,
            explanation = "Aller takes être in the passé composé and agrees in feminine singular → « est allée »."
        ),
        AssessmentQuestion(
            id = "diag_3_a2",
            kind = QuestionKind.LISTENING_CHOICE,
            prompt = "A2 • Listen and choose the matching meaning:",
            frenchAudioPrompt = "Ne prenez pas le métro ce soir, il vaut mieux marcher le long de la Seine.",
            options = listOf(
                "Don't take the metro tonight; it's better to walk along the Seine.",
                "Take the metro quickly before it closes.",
                "Cross the bridge near the train station.",
                "Wait for the bus by the river."
            ),
            correctIndex = 0,
            explanation = "« Il vaut mieux » means 'it is better to' + infinitive."
        ),
        AssessmentQuestion(
            id = "diag_4_b1",
            kind = QuestionKind.FILL_BLANK,
            prompt = "B1 • « C'est le collègue ___ je t'ai parlé hier. »",
            frenchAudioPrompt = null,
            options = listOf("dont", "que", "qui", "où"),
            correctIndex = 0,
            explanation = "Parler DE quelqu'un → relative pronoun « dont »."
        ),
        AssessmentQuestion(
            id = "diag_5_b1",
            kind = QuestionKind.FILL_BLANK,
            prompt = "B1 • « Il faut absolument que nous ___ ce dossier avant vendredi. » (finir)",
            frenchAudioPrompt = null,
            options = listOf("finissions", "finissons", "finirons", "avons fini"),
            correctIndex = 0,
            explanation = "« Il faut que » triggers the present subjunctive: « que nous finissions »."
        ),
        AssessmentQuestion(
            id = "diag_6_b2",
            kind = QuestionKind.MULTIPLE_CHOICE,
            prompt = "B2 • Which sentence correctly expresses a past regret?",
            frenchAudioPrompt = null,
            options = listOf(
                "Si j'avais su, je serais venu plus tôt.",
                "Si j'aurais su, je serais venu plus tôt.",
                "Si je savais, je viendrai plus tôt.",
                "Si j'ai su, je venais plus tôt."
            ),
            correctIndex = 0,
            explanation = "Third conditional: Si + plus-que-parfait → conditionnel passé (never put -rais right after si!)."
        ),
        AssessmentQuestion(
            id = "diag_7_c1",
            kind = QuestionKind.FILL_BLANK,
            prompt = "C1 • « ___ ses efforts considérables, le comité n'a pas retenu sa candidature. »",
            frenchAudioPrompt = null,
            options = listOf("Malgré", "Bien que", "Quoique", "À moins que"),
            correctIndex = 0,
            explanation = "« Malgré » is followed directly by a noun phrase; « bien que » and « quoique » require a clause with subjunctive."
        ),
        AssessmentQuestion(
            id = "diag_8_c2",
            kind = QuestionKind.MULTIPLE_CHOICE,
            prompt = "C2 • Identify the sentence with flawless literary & agreement precision:",
            frenchAudioPrompt = null,
            options = listOf(
                "Elle semblait tout étonnée des réformes qu'il avait fait adopter.",
                "Elle semblait toute étonnée des réformes qu'il avait faites adopter.",
                "Il convient de pallier à ces lacunes quoi qu'on en dise.",
                "Quoique qu'elle dise, elle est toute heureuse."
            ),
            correctIndex = 0,
            explanation = "Adverb « tout » stays invariable before feminine vowel/h muet ('étonnée'), and causative « fait » + infinitive never agrees."
        )
    )

    fun evaluateDiagnosticPlacement(correctCount: Int): CefrLevel = when {
        correctCount >= 8 -> CefrLevel.C2
        correctCount == 7 -> CefrLevel.C1
        correctCount >= 5 -> CefrLevel.B2
        correctCount >= 4 -> CefrLevel.B1
        correctCount >= 2 -> CefrLevel.A2
        else -> CefrLevel.A1
    }

    fun levelsUnlockedUpTo(level: CefrLevel): List<String> =
        CefrLevel.entries.filter { it.ordinal <= level.ordinal }.map { it.code }
}
