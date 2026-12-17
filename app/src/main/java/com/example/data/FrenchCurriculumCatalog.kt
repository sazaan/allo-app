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
import com.example.model.StudyCard

object FrenchCurriculumCatalog {

    val boutiqueItems: List<BoutiqueItem> = listOf(
        BoutiqueItem("none", "Classic Crest", "Pip's natural golden crest", "hat", 0),
        BoutiqueItem("hat_beret", "Parisian Beret", "Left Bank artist chic for Pip", "hat", 40),
        BoutiqueItem("hat_glasses", "Café Glasses", "Golden round literary spectacles", "hat", 65),
        BoutiqueItem("hat_bowtie", "Bistro Bowtie", "Champagne-gold bow for formal French", "hat", 80),
        BoutiqueItem("hat_crown", "Sovereign Crown", "For C1 & NCLC champions", "hat", 150),
        BoutiqueItem("scarf_sage", "Sage Parisian Scarf", "Pip's signature soft sage knit", "scarf", 0),
        BoutiqueItem("scarf_gold", "Champagne Gold Scarf", "Warm sunlit harvest weave", "scarf", 45),
        BoutiqueItem("scarf_rose", "Bordeaux Rose Scarf", "Velvet evening promenade tone", "scarf", 60),
        BoutiqueItem("scarf_royal", "Seine Blue Scarf", "Crisp river-breeze twilight weave", "scarf", 75)
    )

    val allUnits: List<CurriculumUnit> by lazy {
        a1Units + a2Units + FrenchAdvancedCurriculum.b1Units + FrenchAdvancedCurriculum.b2Units + FrenchAdvancedCurriculum.c1Units
    }

    fun unitsForLevel(level: CefrLevel): List<CurriculumUnit> = allUnits.filter { it.cefr == level }

    fun placementQuestionsFor(targetLevel: CefrLevel): List<AssessmentQuestion> =
        FrenchAdvancedCurriculum.placementQuestionsFor(targetLevel)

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

    private val a1Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a1_u1",
            cefr = CefrLevel.A1,
            orderInLevel = 1,
            title = "Unit 1 • Bonjour & Café Essentials",
            description = "Greet Parisians warmly, order coffee politely, and count with ease.",
            trophyTitle = "Café Flâneur Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u1_l1",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Greetings & Politeness",
                    subtitle = "Bonjour, bonsoir, merci & s'il vous plaît",
                    xpReward = 25,
                    plumeReward = 10,
                    studyCards = listOf(
                        StudyCard("Bonjour ! Comment allez-vous ?", "Hello! How are you? (polite)", "/bɔ̃.ʒuʁ kɔ.mɑ̃.t‿a.le vu/", "Always say Bonjour when entering a shop in France."),
                        StudyCard("Enchanté(e), je m'appelle Pip.", "Nice to meet you, my name is Pip.", "/ɑ̃.ʃɑ̃.te ʒə ma.pɛl pip/", "Add a silent -e in writing if the speaker is feminine."),
                        StudyCard("S'il vous plaît & Merci beaucoup", "Please & Thank you very much", "/sil vu plɛ/ • /mɛʁ.si bo.ku/", "Use vous with strangers and people you just met."),
                        StudyCard("Excusez-moi, bonne journée !", "Excuse me, have a nice day!", "/ɛk.sky.ze mwa bɔn ʒuʁ.ne/", "Said warmly when leaving a bakery or café.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            id = "a1_u1_l1_q1",
                            prompt = "Which phrase is the polite way to greet a shopkeeper when entering?",
                            options = listOf("Bonjour !", "Salut toi !", "Au revoir !", "Bonne nuit !"),
                            correctIndex = 0,
                            explanation = "Bonjour is standard polite French throughout the daytime."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l1_q2",
                            kind = QuestionKind.LISTENING_CHOICE,
                            prompt = "Listen to Pip and choose the matching English meaning:",
                            frenchAudioPrompt = "Enchanté, comment allez-vous ?",
                            options = listOf("Nice to meet you, how are you?", "Excuse me, where is the metro?", "Goodnight, see you tomorrow", "Thank you for the coffee"),
                            correctIndex = 0,
                            explanation = "Enchanté = nice to meet you; comment allez-vous = how are you (formal)."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l1_q3",
                            kind = QuestionKind.FILL_BLANK,
                            prompt = "Complete politely: « Un café, ___ ! » (please, formal)",
                            options = listOf("s'il vous plaît", "merci", "bonjour", "salut"),
                            correctIndex = 0,
                            explanation = "S'il vous plaît means please in polite/formal situations."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l1_q4",
                            prompt = "What do you say when leaving a bakery during the day?",
                            options = listOf("Bonne journée !", "Enchanté !", "S'il te plaît !", "De rien !"),
                            correctIndex = 0,
                            explanation = "Bonne journée wishes someone a pleasant day ahead."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l1_q5",
                            prompt = "How do you introduce yourself in French?",
                            options = listOf("Je m'appelle...", "Tu t'appelles...", "Il s'appelle...", "Merci beaucoup..."),
                            correctIndex = 0,
                            explanation = "Je m'appelle literally means 'I call myself'."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l2",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Ordering at a Café",
                    subtitle = "Je voudrais, un croissant, l'addition",
                    xpReward = 30,
                    plumeReward = 12,
                    studyCards = listOf(
                        StudyCard("Je voudrais un café crème, s'il vous plaît.", "I would like a coffee with cream, please.", "/ʒə vu.dʁɛ œ̃ ka.fe kʁɛm/", "Je voudrais is softer and more polite than Je veux (I want)."),
                        StudyCard("Un croissant et une carafe d'eau", "A croissant and a pitcher of tap water", "/œ̃ kʁwa.sɑ̃ e yn ka.ʁaf do/", "Tap water (une carafe d'eau) is complimentary in French cafés."),
                        StudyCard("L'addition, s'il vous plaît.", "The bill, please.", "/la.di.sjɔ̃ sil vu plɛ/", "Waiters wait for you to ask for l'addition rather than rushing you."),
                        StudyCard("C'est délicieux !", "It is delicious!", "/sɛ de.li.sjø/", "Notice C'est + masculine singular adjective even for feminine nouns.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            id = "a1_u1_l2_q1",
                            prompt = "Which is the most polite way to order at a café?",
                            options = listOf("Je voudrais un thé.", "Donne-moi un thé.", "Je veux un thé.", "Prends un thé."),
                            correctIndex = 0,
                            explanation = "Je voudrais (I would like) uses the polite conditional."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l2_q2",
                            kind = QuestionKind.LISTENING_CHOICE,
                            prompt = "Listen carefully: what is the customer asking for?",
                            frenchAudioPrompt = "L'addition, s'il vous plaît.",
                            options = listOf("The bill, please", "Another croissant", "The menu", "A glass of water"),
                            correctIndex = 0,
                            explanation = "L'addition means the check/bill."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l2_q3",
                            kind = QuestionKind.FILL_BLANK,
                            prompt = "Choose the right article: « Je voudrais ___ croissant au beurre. »",
                            options = listOf("un", "une", "des", "la"),
                            correctIndex = 0,
                            explanation = "Croissant is masculine singular, so it takes 'un'."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l2_q4",
                            prompt = "What does « une carafe d'eau » get you in Paris?",
                            options = listOf("A free pitcher of tap water", "Sparkling bottled water", "Hot tea", "Orange juice"),
                            correctIndex = 0,
                            explanation = "Une carafe d'eau is free tap water served at the table."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l2_q5",
                            prompt = "Translate: « C'est délicieux ! »",
                            options = listOf("It's delicious!", "It's expensive!", "I'm hungry!", "Where is the waiter?"),
                            correctIndex = 0,
                            explanation = "C'est délicieux expresses enjoyment of food or drink."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l3",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Numbers & Paying",
                    subtitle = "1–20, euros & C'est combien ?",
                    xpReward = 30,
                    plumeReward = 12,
                    studyCards = listOf(
                        StudyCard("C'est combien ? / Ça fait combien ?", "How much is it?", "/sɛ kɔ̃.bjɛ̃/", "Ça fait combien ? is very natural at checkout."),
                        StudyCard("Ça fait douze euros cinquante.", "That comes to 12.50 euros.", "/sa fɛ du.z‿ø.ʁo sɛ̃.kɑ̃t/", "Notice the liaison in douze_euros (/z/)."),
                        StudyCard("Je paie par carte bancaire.", "I'm paying by bank card.", "/ʒə pɛ paʁ kaʁt bɑ̃.kɛʁ/", "Often shortened to « par carte » or « sans contact »."),
                        StudyCard("Un, cinq, dix, quinze, vingt", "1, 5, 10, 15, 20", "/œ̃ sɛ̃k dis kɛ̃z vɛ̃/", "The 't' in vingt is silent when counting alone.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            id = "a1_u1_l3_q1",
                            prompt = "How do you ask 'How much does it cost?' at a market?",
                            options = listOf("C'est combien ?", "Quelle heure est-il ?", "Où habitez-vous ?", "Comment ça va ?"),
                            correctIndex = 0,
                            explanation = "C'est combien ? asks for the price."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l3_q2",
                            kind = QuestionKind.LISTENING_CHOICE,
                            prompt = "Listen to the total price:",
                            frenchAudioPrompt = "Ça fait quinze euros.",
                            options = listOf("15 euros", "5 euros", "20 euros", "12 euros"),
                            correctIndex = 0,
                            explanation = "Quinze = 15."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l3_q3",
                            kind = QuestionKind.FILL_BLANK,
                            prompt = "Complete: « Je paie ___ carte, s'il vous plaît. »",
                            options = listOf("par", "dans", "sous", "chez"),
                            correctIndex = 0,
                            explanation = "Payer par carte means to pay by card."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l3_q4",
                            prompt = "Which number comes right after dix-neuf (19)?",
                            options = listOf("vingt", "douze", "quatorze", "seize"),
                            correctIndex = 0,
                            explanation = "19 is dix-neuf and 20 is vingt."
                        ),
                        AssessmentQuestion(
                            id = "a1_u1_l3_q5",
                            prompt = "What does « sans contact » mean when paying?",
                            options = listOf("Tap / contactless payment", "Cash only", "Split the bill", "Receipt please"),
                            correctIndex = 0,
                            explanation = "Sans contact refers to contactless card/phone tap."
                        )
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u1_rev_1", QuestionKind.MULTIPLE_CHOICE, "You walk into a Parisian café at 10 AM. What do you say first?", null, listOf("Bonjour ! Je voudrais un café, s'il vous plaît.", "Bonne nuit ! L'addition.", "Salut, je veux ça.", "Au revoir !"), 0, "Polite greeting + Je voudrais + s'il vous plaît sets the right tone."),
                AssessmentQuestion("a1_u1_rev_2", QuestionKind.LISTENING_CHOICE, "Listen and choose the correct translation:", "Ça fait vingt euros, s'il vous plaît.", listOf("That's 20 euros, please.", "That's 12 euros, please.", "How much is the tea?", "Here is a pitcher of water."), 0, "Vingt = 20."),
                AssessmentQuestion("a1_u1_rev_3", QuestionKind.FILL_BLANK, "Complete the introduction: « Enchanté, je ___ Sophie. »", null, listOf("m'appelle", "voudrais", "paie", "suis combien"), 0, "Je m'appelle introduces your name."),
                AssessmentQuestion("a1_u1_rev_4", QuestionKind.MULTIPLE_CHOICE, "Which option means 'the bill, please'?", null, listOf("L'addition, s'il vous plaît.", "Une carafe d'eau, s'il vous plaît.", "C'est délicieux !", "Bonne journée !"), 0, "L'addition is the bill."),
                AssessmentQuestion("a1_u1_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which French noun is masculine?", null, listOf("croissant", "carafe", "addition", "journée"), 0, "Un croissant is masculine; la carafe, l'addition, and la journée are feminine."),
                AssessmentQuestion("a1_u1_rev_6", QuestionKind.LISTENING_CHOICE, "Listen to the parting wish:", "Merci beaucoup et bonne journée !", listOf("Thank you very much and have a great day!", "Excuse me, I pay by card.", "Nice to meet you!", "I would like two croissants."), 0, "Bonne journée = have a good day.")
            )
        ),
        CurriculumUnit(
            id = "a1_u2",
            cefr = CefrLevel.A1,
            orderInLevel = 2,
            title = "Unit 2 • Daily Life & Directions",
            description = "Master être & avoir, regular -ER verbs, and navigating neighborhoods.",
            trophyTitle = "Montmartre Navigator Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u2_l1",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Être & Avoir",
                    subtitle = "Identity, feelings & age",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Je suis étudiant(e) à Montréal.", "I am a student in Montreal.", "/ʒə sɥi.z‿e.ty.djɑ̃/", "Être (to be): je suis, tu es, il/elle est, nous sommes, vous êtes."),
                        StudyCard("J'ai vingt-cinq ans.", "I am 25 years old.", "/ʒɛ vɛ̃t.sɛ̃k ɑ̃/", "French uses avoir (to have) for age, hunger, and thirst!"),
                        StudyCard("Nous sommes prêts à partir.", "We are ready to leave.", "/nu sɔm pʁɛ a paʁ.tiʁ/", "Plural adjective prêts adds a silent -s."),
                        StudyCard("Vous avez un passeport ?", "Do you have a passport?", "/vu.z‿a.ve œ̃ pas.pɔʁ/", "Notice the /z/ liaison between vous and avez.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l1_q1", QuestionKind.FILL_BLANK, "Complete with the right verb: « J'___ très faim ! » (I am very hungry)", null, listOf("ai", "suis", "es", "voudrais"), 0, "French expresses hunger with avoir: j'ai faim."),
                        AssessmentQuestion("a1_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "How do you say 'We are in Paris'?", null, listOf("Nous sommes à Paris.", "Nous avons à Paris.", "Vous êtes à Paris.", "Ils ont à Paris."), 0, "Nous sommes = we are."),
                        AssessmentQuestion("a1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen and pick the matching meaning:", "Vous êtes très gentil !", listOf("You are very kind!", "You have a big dog!", "We are tired!", "I am 30 years old."), 0, "Vous êtes = you are; gentil = kind."),
                        AssessmentQuestion("a1_u2_l1_q4", QuestionKind.FILL_BLANK, "Complete: « Elle ___ trente ans. »", null, listOf("a", "est", "suis", "sont"), 0, "Age always uses avoir: elle a trente ans."),
                        AssessmentQuestion("a1_u2_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Which form of être matches 'ils' (they)?", null, listOf("sont", "ont", "êtes", "est"), 0, "Ils sont = they are; ils ont = they have.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l2",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Regular -ER Verbs & Negation",
                    subtitle = "Parler, travailler & ne...pas",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Je parle un peu français.", "I speak a little French.", "/ʒə paʁl œ̃ pø fʁɑ̃.sɛ/", "-ER endings: -e, -es, -e, -ons, -ez, -ent (-ent is silent!)."),
                        StudyCard("Je ne travaille pas le dimanche.", "I don't work on Sundays.", "/ʒə nə tʁa.vaj pa lə di.mɑ̃ʃ/", "Wrap ne ... pas around the conjugated verb."),
                        StudyCard("Vous habitez à Lyon ?", "Do you live in Lyon?", "/vu.z‿a.bi.te a ljɔ̃/", "Adding rising intonation turns any statement into a polite question."),
                        StudyCard("Ils aiment écouter de la musique.", "They love listening to music.", "/il.z‿ɛm e.ku.te/", "When two verbs meet, conjugate the first and keep the second in infinitive.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l2_q1", QuestionKind.FILL_BLANK, "Conjugate parler: « Nous ___ français ensemble. »", null, listOf("parlons", "parlez", "parlent", "parle"), 0, "With nous, -ER verbs end in -ons: nous parlons."),
                        AssessmentQuestion("a1_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "How do you make 'J'aime le café' negative?", null, listOf("Je n'aime pas le café.", "Je pas aime le café.", "Je aime ne pas le café.", "Non j'aime le café."), 0, "Ne becomes n' before a vowel and wraps around aime."),
                        AssessmentQuestion("a1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen and choose the meaning:", "Ils habitent près du parc.", listOf("They live near the park.", "They work at the station.", "We don't speak English.", "You love French music."), 0, "Ils habitent = they live; près du parc = near the park."),
                        AssessmentQuestion("a1_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "In « Ils parlent », how is the -ent ending pronounced?", null, listOf("Completely silent", "Pronounced like 'on'", "Pronounced like 'ant'", "Pronounced like 'ay'"), 0, "Verb ending -ent in 3rd-person plural is always silent!"),
                        AssessmentQuestion("a1_u2_l2_q5", QuestionKind.FILL_BLANK, "Complete: « Tu ___ le matin ? » (travailler)", null, listOf("travailles", "travaille", "travaillez", "travaillons"), 0, "With tu, regular -ER verbs take -es.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l3",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Around Town & Directions",
                    subtitle = "Tout droit, à gauche, la gare",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Où est la station de métro ?", "Where is the metro station?", "/u ɛ la sta.sjɔ̃ də me.tʁo/", "Où (with an accent grave) means where; ou (no accent) means or."),
                        StudyCard("Allez tout droit, puis tournez à gauche.", "Go straight ahead, then turn left.", "/a.le tu dʁwa pɥi tuʁ.ne a ɡoʃ/", "À droite = to the right; à gauche = to the left."),
                        StudyCard("La boulangerie est en face du musée.", "The bakery is across from the museum.", "/ɑ̃ fas dy my.ze/", "de + le contracts into du."),
                        StudyCard("C'est loin à pied ?", "Is it far on foot?", "/sɛ lwɛ̃ a pje/", "Use à pied (on foot), en métro, en bus.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Which direction means 'straight ahead'?", null, listOf("Tout droit", "À droite", "À gauche", "En face"), 0, "Tout droit = straight ahead (careful: à droite = right!)."),
                        AssessmentQuestion("a1_u2_l3_q2", QuestionKind.LISTENING_CHOICE, "Listen to the directions:", "Tournez à droite après la pharmacie.", listOf("Turn right after the pharmacy.", "Turn left before the station.", "Go straight to the museum.", "Wait across from the bakery."), 0, "Tournez à droite = turn right."),
                        AssessmentQuestion("a1_u2_l3_q3", QuestionKind.FILL_BLANK, "Complete the contraction: « Le café est en face ___ parc. » (de + le)", null, listOf("du", "de la", "des", "au"), 0, "de + le always contracts to du."),
                        AssessmentQuestion("a1_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "How do you say 'on foot' in French?", null, listOf("à pied", "en pied", "par pied", "de pied"), 0, "À pied is the fixed expression for walking."),
                        AssessmentQuestion("a1_u2_l3_q5", QuestionKind.MULTIPLE_CHOICE, "What is the difference between « où » and « ou »?", null, listOf("où = where, ou = or", "où = or, ou = where", "Both mean where", "où = yes, ou = no"), 0, "The grave accent distinguishes où (where) from ou (or).")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u2_rev_1", QuestionKind.FILL_BLANK, "Complete: « Bonjour, j'___ vingt-huit ans et je ___ informaticien. »", null, listOf("ai / suis", "suis / ai", "ai / ai", "suis / suis"), 0, "Use avoir for age (j'ai) and être for profession (je suis)."),
                AssessmentQuestion("a1_u2_rev_2", QuestionKind.MULTIPLE_CHOICE, "Choose the grammatically correct negative sentence:", null, listOf("Je n'habite pas à Nice.", "Je ne pas habite à Nice.", "Je habite ne pas à Nice.", "Je n'habite à Nice pas."), 0, "n' ... pas wraps around the conjugated verb."),
                AssessmentQuestion("a1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen and follow the route:", "Allez tout droit, puis tournez à gauche.", listOf("Go straight ahead, then turn left.", "Turn right, then cross the bridge.", "Wait across from the pharmacy.", "Go straight on foot to the hotel."), 0, "Tout droit = straight; à gauche = left."),
                AssessmentQuestion("a1_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « Vous ___ un plan de la ville ? » (avoir)", null, listOf("avez", "êtes", "a", "ont"), 0, "Vous avez = you have."),
                AssessmentQuestion("a1_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which sentence means 'They speak French'?", null, listOf("Ils parlent français.", "Ils parlez français.", "Nous parlons français.", "Vous parlez français."), 0, "Ils parlent is 3rd-person plural."),
                AssessmentQuestion("a1_u2_rev_6", QuestionKind.MULTIPLE_CHOICE, "Select the correct contraction: « Je vais ___ musée. » (à + le)", null, listOf("au", "à le", "du", "aux"), 0, "à + le contracts to au.")
            )
        )
    )

    private val a2Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a2_u1",
            cefr = CefrLevel.A2,
            orderInLevel = 1,
            title = "Unit 3 • Passé Composé Stories",
            description = "Narrate completed events with avoir & être and compare things clearly.",
            trophyTitle = "Storyteller of the Seine Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u1_l1",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Passé Composé with Avoir",
                    subtitle = "J'ai mangé, j'ai vu, j'ai fait",
                    xpReward = 40,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Hier, j'ai visité le Louvre.", "Yesterday, I visited the Louvre.", "/jɛʁ ʒɛ vi.zi.te lə luvʁ/", "-ER verbs form past participles with -é: visiter → visité."),
                        StudyCard("Nous avons pris le train de neuf heures.", "We took the 9 o'clock train.", "/nu.z‿a.vɔ̃ pʁi lə tʁɛ̃/", "Irregular past participles: prendre → pris, faire → fait, voir → vu."),
                        StudyCard("Tu n'as pas encore lu ce livre ?", "Haven't you read this book yet?", "/ty na pa.z‿ɑ̃.kɔʁ ly/", "Negation wraps around the auxiliary verb: n'as pas."),
                        StudyCard("J'ai beaucoup aimé le film !", "I really liked the movie!", "/ʒɛ bo.ku ɛ.me lə film/", "Short adverbs like beaucoup sit between avoir and the participle.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l1_q1", QuestionKind.FILL_BLANK, "Complete in the past: « Hier soir, nous ___ un bon film. » (voir)", null, listOf("avons vu", "sommes vu", "avons voir", "voyons"), 0, "Voir uses avoir and its past participle is vu."),
                        AssessmentQuestion("a2_u1_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Where does 'ne ... pas' go in the passé composé?", null, listOf("Around avoir/être: Je n'ai pas mangé.", "At the end: J'ai mangé ne pas.", "After the participle: J'ai ne mangé pas.", "Before the subject."), 0, "Always wrap ne...pas around the conjugated auxiliary (ai/es/a)."),
                        AssessmentQuestion("a2_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to what happened yesterday:", "J'ai fait une promenade au jardin.", listOf("I took a walk in the garden.", "I am going to the garden.", "I bought flowers yesterday.", "I forgot my umbrella."), 0, "Faire une promenade → j'ai fait une promenade."),
                        AssessmentQuestion("a2_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What is the past participle of 'prendre' (to take)?", null, listOf("pris", "prendu", "prené", "prent"), 0, "Prendre is irregular: pris."),
                        AssessmentQuestion("a2_u1_l1_q5", QuestionKind.FILL_BLANK, "Complete: « Elle a ___ la vérité. » (dire)", null, listOf("dit", "disé", "diré", "du"), 0, "Dire → dit.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l2",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Passé Composé with Être",
                    subtitle = "Aller, venir, partir & agreement",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Marie est allée à Lyon.", "Marie went to Lyon.", "/ma.ʁi ɛ.t‿a.le a ljɔ̃/", "With être, the past participle agrees in gender & number (+e, +s, +es)."),
                        StudyCard("Ils sont partis très tôt.", "They left very early.", "/il sɔ̃ paʁ.ti tʁɛ to/", "Movement/state verbs (DR & MRS VANDERTRAMP + reflexives) use être."),
                        StudyCard("Je me suis réveillé(e) à sept heures.", "I woke up at 7 o'clock.", "/ʒə mə sɥi ʁe.vɛ.je/", "All reflexive verbs (se lever, se réveiller) take être."),
                        StudyCard("Nous sommes revenus dimanche.", "We came back on Sunday.", "/nu sɔm ʁəv.ny/", "Revenir → revenu(e)(s).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l2_q1", QuestionKind.FILL_BLANK, "Complete with agreement: « Sophie et Claire sont ___ en France. » (aller)", null, listOf("allées", "allé", "allés", "allée"), 0, "Feminine plural subject takes -ées with être."),
                        AssessmentQuestion("a2_u1_l2_q2", QuestionKind.MULTIPLE_CHOICE, "Which verb ALWAYS uses être in passé composé?", null, listOf("se lever (reflexive)", "manger", "regarder", "finir"), 0, "All reflexive verbs take être."),
                        AssessmentQuestion("a2_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen and choose the matching event:", "Nous sommes arrivés à la gare.", listOf("We arrived at the train station.", "We ate at the restaurant.", "We stayed at home.", "We called a taxi."), 0, "Arriver uses être: nous sommes arrivés."),
                        AssessmentQuestion("a2_u1_l2_q4", QuestionKind.FILL_BLANK, "Complete: « Tu ___ venu seul ? »", null, listOf("es", "as", "est", "a"), 0, "Venir takes être → tu es venu."),
                        AssessmentQuestion("a2_u1_l2_q5", QuestionKind.MULTIPLE_CHOICE, "What is the past participle of 'naître' (to be born)?", null, listOf("né", "naissu", "naît", "naité"), 0, "Naître → né(e).")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l3",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Shopping & Comparisons",
                    subtitle = "Plus...que, moins...que & meilleur",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Ce manteau est plus chaud que la veste.", "This coat is warmer than the jacket.", "/ply ʃo kə/", "plus + adjective + que = more ... than."),
                        StudyCard("Ce restaurant est meilleur que l'autre.", "This restaurant is better than the other.", "/mɛ.jœʁ kə/", "Never say 'plus bon' — always use meilleur(e)!"),
                        StudyCard("Avez-vous une taille au-dessus ?", "Do you have one size up?", "/yn taj o.d(ə).sy/", "Essential phrase when trying on clothes."),
                        StudyCard("C'est aussi rapide en métro qu'en taxi.", "It's as fast by metro as by taxi.", "/o.si ʁa.pid kɑ̃/", "aussi + adjective + que = as ... as.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l3_q1", QuestionKind.MULTIPLE_CHOICE, "How do you say 'better' (adjective) in French?", null, listOf("meilleur", "plus bon", "mieux bon", "moins bon"), 0, "Meilleur replaces 'plus bon'."),
                        AssessmentQuestion("a2_u1_l3_q2", QuestionKind.FILL_BLANK, "Complete: « Ce train est ___ cher que l'avion. » (less expensive)", null, listOf("moins", "meilleur", "mieux", "aussi"), 0, "moins + adjective + que = less ... than."),
                        AssessmentQuestion("a2_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the boutique question:", "Je peux l'essayer en taille moyenne ?", listOf("Can I try it on in medium size?", "Where is the exit?", "Can I pay in cash?", "Is this on sale?"), 0, "Essayer = to try on; taille moyenne = medium size."),
                        AssessmentQuestion("a2_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "Which means 'as comfortable as'?", null, listOf("aussi confortable que", "plus confortable de", "meilleur confortable", "autant confortable"), 0, "Aussi + adjective + que expresses equality."),
                        AssessmentQuestion("a2_u1_l3_q5", QuestionKind.MULTIPLE_CHOICE, "What is the comparative adverb for 'better' (as in 'speaks better')?", null, listOf("mieux", "meilleur", "plus bien", "bon"), 0, "Mieux is the adverb ('parle mieux'); meilleur is the adjective.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « Hier, Julie ___ au cinéma puis elle ___ ses amis. »", null, listOf("est allée / a vu", "a allé / est vu", "est allé / a voir", "a allée / a vu"), 0, "Aller takes être with feminine agreement (est allée); voir takes avoir (a vu)."),
                AssessmentQuestion("a2_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Choose the right comparison: « Cette pâtisserie est ___ que celle du coin. »", null, listOf("meilleure", "plus bonne", "mieux", "meilleur"), 0, "Pâtisserie is feminine, so use meilleure."),
                AssessmentQuestion("a2_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the morning routine:", "Je me suis levé à six heures et demie.", listOf("I got up at 6:30.", "I went to bed at 6:30.", "I arrived at 7:30.", "I missed the train."), 0, "Se lever in passé composé = je me suis levé."),
                AssessmentQuestion("a2_u1_rev_4", QuestionKind.FILL_BLANK, "Negate correctly: « Nous ___ pris le bus. »", null, listOf("n'avons pas", "ne sommes pas", "avons ne pas", "pas avons"), 0, "Prendre takes avoir, and n'...pas wraps around avons."),
                AssessmentQuestion("a2_u1_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which verb pair both take ÊTRE in the passé composé?", null, listOf("partir & arriver", "manger & partir", "prendre & venir", "faire & rester"), 0, "Partir and arriver are both DR MRS VANDERTRAMP verbs."),
                AssessmentQuestion("a2_u1_rev_6", QuestionKind.MULTIPLE_CHOICE, "Translate: 'He speaks French better than me.'", null, listOf("Il parle mieux français que moi.", "Il parle meilleur français que moi.", "Il parle plus bien que moi.", "Il parle aussi bon que moi."), 0, "Parler is a verb, so modify it with the adverb mieux.")
            )
        ),
        CurriculumUnit(
            id = "a2_u2",
            cefr = CefrLevel.A2,
            orderInLevel = 2,
            title = "Unit 4 • Imparfait & Future Plans",
            description = "Describe childhood habits, weather, and upcoming plans smoothly.",
            trophyTitle = "Horizon A2 Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u2_l1",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Imparfait vs Passé Composé",
                    subtitle = "Background descriptions vs sudden actions",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Quand j'étais petit, j'habitais à Nantes.", "When I was little, I used to live in Nantes.", "/kɑ̃ ʒe.tɛ pə.ti/", "Use imparfait for ongoing states, habits, and age in the past."),
                        StudyCard("Il pleuvait quand je suis sorti.", "It was raining when I went out.", "/il plø.vɛ kɑ̃ ʒə sɥi sɔʁ.ti/", "Imparfait = background scene; Passé composé = interrupting event."),
                        StudyCard("Chaque été, nous allions chez mes grands-parents.", "Every summer, we used to go to my grandparents'.", "/nu.z‿a.ljɔ̃/", "Take the nous present stem (all-) + -ais, -ais, -ait, -ions, -iez, -aient.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l1_q1", QuestionKind.FILL_BLANK, "Complete the background scene: « Il ___ beau quand nous sommes arrivés. »", null, listOf("faisait", "a fait", "fait", "fera"), 0, "Weather background in the past uses the imparfait: il faisait beau."),
                        AssessmentQuestion("a2_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Which tense expresses a repeated childhood habit ('used to')?", null, listOf("L'imparfait", "Le passé composé", "Le futur proche", "L'impératif"), 0, "L'imparfait describes habitual or repeated past actions."),
                        AssessmentQuestion("a2_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen and select the meaning:", "Je lisais un roman quand le téléphone a sonné.", listOf("I was reading a novel when the phone rang.", "I read a novel after calling.", "I will read a novel tonight.", "I bought a new phone."), 0, "Ongoing reading (imparfait) interrupted by phone ringing (passé composé)."),
                        AssessmentQuestion("a2_u2_l1_q4", QuestionKind.FILL_BLANK, "What is the only irregular stem in the imparfait? « Quand tu ___ jeune... » (être)", null, listOf("étais", "es", "sois", "faisais"), 0, "Être uses the irregular stem ét-: j'étais, tu étais.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u2_l2",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Near Future & Daily Wellness",
                    subtitle = "Aller + infinitif & health vocabulary",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Demain, je vais prendre rendez-vous.", "Tomorrow, I'm going to make an appointment.", "/ʒə vɛ pʁɑ̃dʁ ʁɑ̃.de.vu/", "Futur proche = present of aller + infinitive."),
                        StudyCard("J'ai mal à la gorge depuis hier.", "I've had a sore throat since yesterday.", "/ʒɛ mal a la ɡɔʁʒ/", "Avoir mal à + body part (au dos, à la tête, aux yeux)."),
                        StudyCard("Il faut boire beaucoup d'eau.", "You need to drink plenty of water.", "/il fo bwaʁ bo.ku do/", "Il faut + infinitive expresses general necessity.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l2_q1", QuestionKind.FILL_BLANK, "Complete: « J'ai mal ___ dos. » (masculine: le dos)", null, listOf("au", "à la", "aux", "en"), 0, "à + le = au → j'ai mal au dos."),
                        AssessmentQuestion("a2_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "How do you form the near future (futur proche)?", null, listOf("aller (present) + infinitive", "avoir + past participle", "être + infinitive", "faire + noun"), 0, "Example: Nous allons voyager."),
                        AssessmentQuestion("a2_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the weekend plan:", "Samedi, nous allons visiter le marché.", listOf("On Saturday, we're going to visit the market.", "On Sunday, we visited the museum.", "We need to buy medicine.", "I have a headache."), 0, "Nous allons visiter = we are going to visit."),
                        AssessmentQuestion("a2_u2_l2_q4", QuestionKind.FILL_BLANK, "Complete: « Il ___ dormir huit heures par nuit. »", null, listOf("faut", "fait", "a", "va"), 0, "Il faut + infinitive = one must / you need to.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u2_rev_1", QuestionKind.FILL_BLANK, "Combine both past tenses: « Quand j'___ enfant, j'___ du vélo tous les jours. »", null, listOf("étais / faisais", "ai été / ai fait", "étais / ai fait", "suis / fais"), 0, "Both describe ongoing childhood habits → imparfait."),
                AssessmentQuestion("a2_u2_rev_2", QuestionKind.MULTIPLE_CHOICE, "Select the correct near-future sentence:", null, listOf("Ils vont déménager en juin.", "Ils ont déménagé en juin.", "Ils déménageaient en juin.", "Ils vont déménagé en juin."), 0, "Aller conjugated + infinitive déménager."),
                AssessmentQuestion("a2_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Il pleuvait fort quand mon bus est arrivé.", listOf("It was raining hard when my bus arrived.", "It will rain tomorrow morning.", "The bus didn't stop.", "I took an umbrella to work."), 0, "Imparfait background + passé composé arrival."),
                AssessmentQuestion("a2_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « Elle a mal ___ yeux après l'écran. » (plural: les yeux)", null, listOf("aux", "au", "à la", "à"), 0, "à + les = aux."),
                AssessmentQuestion("a2_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which expression means 'since yesterday'?", null, listOf("depuis hier", "demain matin", "pendant demain", "chez hier"), 0, "Depuis + time point expresses duration starting in the past.")
            )
        )
    )
}
