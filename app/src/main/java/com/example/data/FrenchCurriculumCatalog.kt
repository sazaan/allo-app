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
        a1Units +
            a2Units +
            FrenchIntermediateCurriculum.b1Units +
            FrenchAdvancedCurriculum.b2Units +
            FrenchAdvancedCurriculum.c1Units
    }

    val totalLessonsCount: Int by lazy { allUnits.sumOf { it.lessons.size } }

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
            title = "Unit 1 • Bonjour, Phonetics & Café (NCLC 1)",
            description = "Greet Parisians warmly, decode French accents, order coffee, and count euros.",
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
                        AssessmentQuestion("a1_u1_l1_q1", prompt = "Which phrase is the polite way to greet a shopkeeper when entering?", options = listOf("Bonjour !", "Salut toi !", "Au revoir !", "Bonne nuit !"), correctIndex = 0, explanation = "Bonjour is standard polite French throughout the daytime."),
                        AssessmentQuestion("a1_u1_l1_q2", kind = QuestionKind.LISTENING_CHOICE, prompt = "Listen to Pip and choose the matching English meaning:", frenchAudioPrompt = "Enchanté, comment allez-vous ?", options = listOf("Nice to meet you, how are you?", "Excuse me, where is the metro?", "Goodnight, see you tomorrow", "Thank you for the coffee"), correctIndex = 0, explanation = "Enchanté = nice to meet you; comment allez-vous = how are you (formal)."),
                        AssessmentQuestion("a1_u1_l1_q3", kind = QuestionKind.FILL_BLANK, prompt = "Complete politely: « Un café, ___ ! » (please, formal)", options = listOf("s'il vous plaît", "merci", "bonjour", "salut"), correctIndex = 0, explanation = "S'il vous plaît means please in polite/formal situations."),
                        AssessmentQuestion("a1_u1_l1_q4", prompt = "What do you say when leaving a bakery during the day?", options = listOf("Bonne journée !", "Enchanté !", "S'il te plaît !", "De rien !"), correctIndex = 0, explanation = "Bonne journée wishes someone a pleasant day ahead."),
                        AssessmentQuestion("a1_u1_l1_q5", prompt = "How do you introduce yourself in French?", options = listOf("Je m'appelle...", "Tu t'appelles...", "Il s'appelle...", "Merci beaucoup..."), correctIndex = 0, explanation = "Je m'appelle literally means 'I call myself'.")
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
                        AssessmentQuestion("a1_u1_l2_q1", prompt = "Which is the most polite way to order at a café?", options = listOf("Je voudrais un thé.", "Donne-moi un thé.", "Je veux un thé.", "Prends un thé."), correctIndex = 0, explanation = "Je voudrais (I would like) uses the polite conditional."),
                        AssessmentQuestion("a1_u1_l2_q2", kind = QuestionKind.LISTENING_CHOICE, prompt = "Listen carefully: what is the customer asking for?", frenchAudioPrompt = "L'addition, s'il vous plaît.", options = listOf("The bill, please", "Another croissant", "The menu", "A glass of water"), correctIndex = 0, explanation = "L'addition means the check/bill."),
                        AssessmentQuestion("a1_u1_l2_q3", kind = QuestionKind.FILL_BLANK, prompt = "Choose the right article: « Je voudrais ___ croissant au beurre. »", options = listOf("un", "une", "des", "la"), correctIndex = 0, explanation = "Croissant is masculine singular, so it takes 'un'."),
                        AssessmentQuestion("a1_u1_l2_q4", prompt = "What does « une carafe d'eau » get you in Paris?", options = listOf("A free pitcher of tap water", "Sparkling bottled water", "Hot tea", "Orange juice"), correctIndex = 0, explanation = "Une carafe d'eau is free tap water served at the table."),
                        AssessmentQuestion("a1_u1_l2_q5", prompt = "Translate: « C'est délicieux ! »", options = listOf("It's delicious!", "It's expensive!", "I'm hungry!", "Where is the waiter?"), correctIndex = 0, explanation = "C'est délicieux expresses enjoyment of food or drink.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l3",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Numbers & Paying",
                    subtitle = "1–100, euros & C'est combien ?",
                    xpReward = 30,
                    plumeReward = 12,
                    studyCards = listOf(
                        StudyCard("C'est combien ? / Ça fait combien ?", "How much is it?", "/sɛ kɔ̃.bjɛ̃/", "Ça fait combien ? is very natural at checkout."),
                        StudyCard("Ça fait douze euros cinquante.", "That comes to 12.50 euros.", "/sa fɛ du.z‿ø.ʁo sɛ̃.kɑ̃t/", "Notice the liaison in douze_euros (/z/)."),
                        StudyCard("Je paie par carte bancaire.", "I'm paying by bank card.", "/ʒə pɛ paʁ kaʁt bɑ̃.kɛʁ/", "Often shortened to « par carte » or « sans contact »."),
                        StudyCard("Soixante-dix (70), quatre-vingts (80), quatre-vingt-dix (90)", "70 (60+10), 80 (4x20), 90 (4x20+10)", "/swa.sɑ̃t.dis katʁ.vɛ̃/", "In France, 70/80/90 build mathematically; in Belgium/Switzerland you'll also hear septante/nonante.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l3_q1", prompt = "How do you ask 'How much does it cost?' at a market?", options = listOf("C'est combien ?", "Quelle heure est-il ?", "Où habitez-vous ?", "Comment ça va ?"), correctIndex = 0, explanation = "C'est combien ? asks for the price."),
                        AssessmentQuestion("a1_u1_l3_q2", kind = QuestionKind.LISTENING_CHOICE, prompt = "Listen to the total price:", frenchAudioPrompt = "Ça fait quinze euros.", options = listOf("15 euros", "5 euros", "20 euros", "12 euros"), correctIndex = 0, explanation = "Quinze = 15."),
                        AssessmentQuestion("a1_u1_l3_q3", kind = QuestionKind.FILL_BLANK, prompt = "Complete: « Je paie ___ carte, s'il vous plaît. »", options = listOf("par", "dans", "sous", "chez"), correctIndex = 0, explanation = "Payer par carte means to pay by card."),
                        AssessmentQuestion("a1_u1_l3_q4", prompt = "What number is « quatre-vingt-deux »?", options = listOf("82", "42", "92", "72"), correctIndex = 0, explanation = "Quatre-vingts (4×20 = 80) + deux = 82."),
                        AssessmentQuestion("a1_u1_l3_q5", prompt = "What does « sans contact » mean when paying?", options = listOf("Tap / contactless payment", "Cash only", "Split the bill", "Receipt please"), correctIndex = 0, explanation = "Sans contact refers to contactless card/phone tap.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l4",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "French Sounds & Accents",
                    subtitle = "é, è, ç, silent endings & nasal vowels",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Le café, la crème, la fête", "Acute é (/e/), grave è (/ɛ/), circumflex ê", "/ka.fe kʁɛm fɛt/", "é sounds crisp like 'café'; è/ê sounds open like 'bet'."),
                        StudyCard("Garçon, français, ça va", "La cédille (ç) softens C to /s/", "/ɡaʁ.sɔ̃ fʁɑ̃.sɛ/", "Without ç before a/o/u, C sounds like /k/!"),
                        StudyCard("Bon, pain, croissant, un", "Nasal vowels keep the final N silent", "/bɔ̃ pɛ̃ kʁwa.sɑ̃/", "Never pronounce a hard trailing 'n' after an, en, in, on, un."),
                        StudyCard("Les amis ont huit ans.", "Liaison links silent final S/X as /z/", "/le.z‿a.mi ɔ̃ ɥi.t‿ɑ̃/", "Required between plural articles/adjectives and following vowel sounds.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l4_q1", prompt = "What does the cedilla (ç) do in « français »?", options = listOf("Makes C sound like S (/s/)", "Makes C silent", "Adds a nasal vowel", "Makes C sound like K"), correctIndex = 0, explanation = "Ç ensures C sounds like /s/ before a, o, or u."),
                        AssessmentQuestion("a1_u1_l4_q2", kind = QuestionKind.LISTENING_CHOICE, prompt = "Listen to the liaison:", frenchAudioPrompt = "Mes amis habitent à Lyon.", options = listOf("My friends live in Lyon.", "My brother lives in Lyon.", "They love Lyon.", "Welcome to Lyon."), correctIndex = 0, explanation = "Mes_amis links with a soft /z/ sound."),
                        AssessmentQuestion("a1_u1_l4_q3", prompt = "Which vowel sound is crisp and raised like the end of 'café'?", options = listOf("é (accent aigu)", "è (accent grave)", "ô", "u"), correctIndex = 0, explanation = "Accent aigu (é) produces the closed /e/ vowel."),
                        AssessmentQuestion("a1_u1_l4_q4", prompt = "How many letters are pronounced at the very end of « croissants »?", options = listOf("The final T and S are both silent", "Both T and S are pronounced", "Only S is pronounced", "Only T is pronounced"), correctIndex = 0, explanation = "Croissant ends in nasal /ɑ̃/ with silent -ts.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u1_rev_1", QuestionKind.MULTIPLE_CHOICE, "You walk into a Parisian café at 10 AM. What do you say first?", null, listOf("Bonjour ! Je voudrais un café, s'il vous plaît.", "Bonne nuit ! L'addition.", "Salut, je veux ça.", "Au revoir !"), 0, "Polite greeting + Je voudrais + s'il vous plaît sets the right tone."),
                AssessmentQuestion("a1_u1_rev_2", QuestionKind.LISTENING_CHOICE, "Listen and choose the correct translation:", "Ça fait vingt euros, s'il vous plaît.", listOf("That's 20 euros, please.", "That's 12 euros, please.", "How much is the tea?", "Here is a pitcher of water."), 0, "Vingt = 20."),
                AssessmentQuestion("a1_u1_rev_3", QuestionKind.FILL_BLANK, "Complete the introduction: « Enchanté, je ___ Sophie. »", null, listOf("m'appelle", "voudrais", "paie", "suis combien"), 0, "Je m'appelle introduces your name."),
                AssessmentQuestion("a1_u1_rev_4", QuestionKind.MULTIPLE_CHOICE, "Which option means 'the bill, please'?", null, listOf("L'addition, s'il vous plaît.", "Une carafe d'eau, s'il vous plaît.", "C'est délicieux !", "Bonne journée !"), 0, "L'addition is the bill."),
                AssessmentQuestion("a1_u1_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which number equals 75?", null, listOf("soixante-quinze", "soixante-cinq", "quatre-vingt-cinq", "cinquante-quinze"), 0, "60 (soixante) + 15 (quinze) = 75."),
                AssessmentQuestion("a1_u1_rev_6", QuestionKind.LISTENING_CHOICE, "Listen to the parting wish:", "Merci beaucoup et bonne journée !", listOf("Thank you very much and have a great day!", "Excuse me, I pay by card.", "Nice to meet you!", "I would like two croissants."), 0, "Bonne journée = have a good day.")
            )
        ),
        CurriculumUnit(
            id = "a1_u2",
            cefr = CefrLevel.A1,
            orderInLevel = 2,
            title = "Unit 2 • Core Verbs, Time & Directions (NCLC 1–2)",
            description = "Master être, avoir, -ER/-IR/-RE verbs, telling time, and navigating city streets.",
            trophyTitle = "Montmartre Navigator Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u2_l1",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Être & Avoir",
                    subtitle = "Identity, nationality, feelings & age",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Je suis étudiant(e) à Montréal.", "I am a student in Montreal.", "/ʒə sɥi.z‿e.ty.djɑ̃/", "Être (to be): je suis, tu es, il/elle est, nous sommes, vous êtes, ils sont."),
                        StudyCard("J'ai vingt-cinq ans.", "I am 25 years old.", "/ʒɛ vɛ̃t.sɛ̃k ɑ̃/", "French uses avoir (to have) for age, hunger, and thirst!"),
                        StudyCard("Nous sommes prêts à partir.", "We are ready to leave.", "/nu sɔm pʁɛ a paʁ.tiʁ/", "Plural adjective prêts adds a silent -s."),
                        StudyCard("Vous avez un passeport ?", "Do you have a passport?", "/vu.z‿a.ve œ̃ pas.pɔʁ/", "Notice the /z/ liaison between vous and avez.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l1_q1", QuestionKind.FILL_BLANK, "Complete: « J'___ très faim ! » (I am very hungry)", null, listOf("ai", "suis", "es", "voudrais"), 0, "French expresses hunger with avoir: j'ai faim."),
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
                    title = "Present Tense Verbs & Negation",
                    subtitle = "-ER, -IR, -RE patterns & ne...pas",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Je parle français ; vous finissez bientôt.", "I speak French; you finish soon.", "/ʒə paʁl/ • /vu fi.ni.se/", "-ER: -e,-es,-e,-ons,-ez,-ent. Regular -IR adds -iss- in plural (nous finissons)."),
                        StudyCard("Je ne travaille pas le dimanche.", "I don't work on Sundays.", "/ʒə nə tʁa.vaj pa lə di.mɑ̃ʃ/", "Wrap ne ... pas around the conjugated verb."),
                        StudyCard("Ils attendent le bus.", "They are waiting for the bus.", "/il.z‿a.tɑ̃d/", "Regular -RE verbs (attendre, vendre): -s, -s, -, -ons, -ez, -ent."),
                        StudyCard("Ils aiment écouter de la musique.", "They love listening to music.", "/il.z‿ɛm e.ku.te/", "When two verbs meet, conjugate the first and keep the second in infinitive.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l2_q1", QuestionKind.FILL_BLANK, "Conjugate parler: « Nous ___ français ensemble. »", null, listOf("parlons", "parlez", "parlent", "parle"), 0, "With nous, -ER verbs end in -ons: nous parlons."),
                        AssessmentQuestion("a1_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "How do you make 'J'aime le café' negative?", null, listOf("Je n'aime pas le café.", "Je pas aime le café.", "Je aime ne pas le café.", "Non j'aime le café."), 0, "Ne becomes n' before a vowel and wraps around aime."),
                        AssessmentQuestion("a1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen and choose the meaning:", "Ils habitent près du parc.", listOf("They live near the park.", "They work at the station.", "We don't speak English.", "You love French music."), 0, "Ils habitent = they live; près du parc = near the park."),
                        AssessmentQuestion("a1_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "In « Ils parlent », how is the -ent ending pronounced?", null, listOf("Completely silent", "Pronounced like 'on'", "Pronounced like 'ant'", "Pronounced like 'ay'"), 0, "Verb ending -ent in 3rd-person plural is always silent!"),
                        AssessmentQuestion("a1_u2_l2_q5", QuestionKind.FILL_BLANK, "Conjugate finir: « Nous ___ les exercices. »", null, listOf("finissons", "finons", "finissent", "finis"), 0, "Regular -IR verbs take -issons for nous.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l3",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Around Town & Directions",
                    subtitle = "Tout droit, à gauche, au/du",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Où est la station de métro ?", "Where is the metro station?", "/u ɛ la sta.sjɔ̃ də me.tʁo/", "Où (accent grave) means where; ou (no accent) means or."),
                        StudyCard("Allez tout droit, puis tournez à gauche.", "Go straight ahead, then turn left.", "/a.le tu dʁwa pɥi tuʁ.ne a ɡoʃ/", "À droite = to the right; à gauche = to the left."),
                        StudyCard("La boulangerie est en face du musée.", "The bakery is across from the museum.", "/ɑ̃ fas dy my.ze/", "de + le contracts into du; à + le contracts into au."),
                        StudyCard("C'est loin à pied ?", "Is it far on foot?", "/sɛ lwɛ̃ a pje/", "Use à pied (on foot), en métro, en bus, en train.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Which direction means 'straight ahead'?", null, listOf("Tout droit", "À droite", "À gauche", "En face"), 0, "Tout droit = straight ahead (careful: à droite = right!)."),
                        AssessmentQuestion("a1_u2_l3_q2", QuestionKind.LISTENING_CHOICE, "Listen to the directions:", "Tournez à droite après la pharmacie.", listOf("Turn right after the pharmacy.", "Turn left before the station.", "Go straight to the museum.", "Wait across from the bakery."), 0, "Tournez à droite = turn right."),
                        AssessmentQuestion("a1_u2_l3_q3", QuestionKind.FILL_BLANK, "Complete the contraction: « Le café est en face ___ parc. » (de + le)", null, listOf("du", "de la", "des", "au"), 0, "de + le always contracts to du."),
                        AssessmentQuestion("a1_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "How do you say 'on foot' in French?", null, listOf("à pied", "en pied", "par pied", "de pied"), 0, "À pied is the fixed expression for walking."),
                        AssessmentQuestion("a1_u2_l3_q5", QuestionKind.MULTIPLE_CHOICE, "What is the difference between « où » and « ou »?", null, listOf("où = where, ou = or", "où = or, ou = where", "Both mean where", "où = yes, ou = no"), 0, "The grave accent distinguishes où (where) from ou (or).")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l4",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Telling Time, Days & Seasons",
                    subtitle = "Quelle heure est-il ? & le calendrier",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Quelle heure est-il ? Il est huit heures et quart.", "What time is it? It's 8:15.", "/kɛl œʁ ɛ.t‿il/", "et quart (:15), et demie (:30), moins le quart (:45)."),
                        StudyCard("Le cours commence à quatorze heures trente.", "Class starts at 2:30 PM (14:30).", "/a ka.tɔʁz œʁ tʁɑ̃t/", "French timetables & exams (TEF/TCF) use the 24-hour clock!"),
                        StudyCard("Je travaille du lundi au vendredi.", "I work from Monday to Friday.", "/dy lœ̃.di o vɑ̃.dʁə.di/", "Days & months are NOT capitalized in French: lundi, janvier, mars."),
                        StudyCard("Au printemps, en été, en automne, en hiver.", "In spring, summer, fall, winter.", "/o pʁɛ̃.tɑ̃ ɑ̃.n‿e.te/", "Notice au printemps vs en été / en automne / en hiver.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What time is « seize heures trente » on a French train ticket?", null, listOf("4:30 PM", "6:30 AM", "6:30 PM", "4:15 PM"), 0, "16:30 in the 24-hour clock is 4:30 PM."),
                        AssessmentQuestion("a1_u2_l4_q2", QuestionKind.LISTENING_CHOICE, "Listen for the appointment time:", "Le rendez-vous est à neuf heures moins le quart.", listOf("8:45", "9:15", "9:30", "9:45"), 0, "Neuf heures moins le quart = quarter to nine (8:45)."),
                        AssessmentQuestion("a1_u2_l4_q3", QuestionKind.FILL_BLANK, "Complete the season phrase: « ___ printemps, il fait doux. »", null, listOf("Au", "En", "À la", "Dans"), 0, "Printemps uses au (au printemps), unlike the other three seasons (en)."),
                        AssessmentQuestion("a1_u2_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Which day comes after mercredi?", null, listOf("jeudi", "mardi", "vendredi", "dimanche"), 0, "lundi, mardi, mercredi, jeudi, vendredi, samedi, dimanche.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u2_rev_1", QuestionKind.FILL_BLANK, "Complete: « Bonjour, j'___ vingt-huit ans et je ___ informaticien. »", null, listOf("ai / suis", "suis / ai", "ai / ai", "suis / suis"), 0, "Use avoir for age (j'ai) and être for profession (je suis)."),
                AssessmentQuestion("a1_u2_rev_2", QuestionKind.MULTIPLE_CHOICE, "Choose the grammatically accurate negative sentence:", null, listOf("Je n'habite pas à Nice.", "Je ne pas habite à Nice.", "Je habite ne pas à Nice.", "Je n'habite à Nice pas."), 0, "n' ... pas wraps around the conjugated verb."),
                AssessmentQuestion("a1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen and follow the route:", "Allez tout droit, puis tournez à gauche.", listOf("Go straight ahead, then turn left.", "Turn right, then cross the bridge.", "Wait across from the pharmacy.", "Go straight on foot to the hotel."), 0, "Tout droit = straight; à gauche = left."),
                AssessmentQuestion("a1_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « Vous ___ un plan de la ville ? » (avoir)", null, listOf("avez", "êtes", "a", "ont"), 0, "Vous avez = you have."),
                AssessmentQuestion("a1_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "What time is « dix heures et demie »?", null, listOf("10:30", "10:15", "9:45", "12:10"), 0, "et demie = :30."),
                AssessmentQuestion("a1_u2_rev_6", QuestionKind.MULTIPLE_CHOICE, "Select the accurate contraction: « Je vais ___ musée. » (à + le)", null, listOf("au", "à le", "du", "aux"), 0, "à + le contracts to au.")
            )
        ),
        CurriculumUnit(
            id = "a1_u3",
            cefr = CefrLevel.A1,
            orderInLevel = 3,
            title = "Unit 3 • Family, Food & Daily Routine (NCLC 2)",
            description = "Describe loved ones, shop with partitive articles (du/de la/des), and narrate daily habits.",
            trophyTitle = "Boulangerie & Family Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u3_l1",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Family, Possessives & Descriptions",
                    subtitle = "Mon, ma, mes & adjective agreement",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Mon frère est grand ; ma sœur est intelligente.", "My brother is tall; my sister is smart.", "/mɔ̃ fʁɛʁ ɛ ɡʁɑ̃ ma sœʁ/", "Possessives agree with the NOUN owned: mon (m), ma (f), mes (pl)."),
                        StudyCard("Mon amie s'appelle Léa.", "My (female) friend's name is Léa.", "/mɔ̃.n‿a.mi/", "Before a feminine vowel/silent h word (amie, école), use mon/ton/son for smooth flow!"),
                        StudyCard("Notre appartement a deux chambres lumineuses.", "Our apartment has two bright bedrooms.", "/nɔtʁ a.paʁ.tə.mɑ̃/", "Adjectives usually follow the noun and match gender/number (lumineuses)."),
                        StudyCard("Mes parents sont très accueillants.", "My parents are very welcoming.", "/me pa.ʁɑ̃/", "Votre (your sg), vos (your pl), leur (their sg), leurs (their pl).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l1_q1", QuestionKind.FILL_BLANK, "Before a feminine vowel noun: « ___ université est grande. » (my)", null, listOf("Mon", "Ma", "Mes", "Mien"), 0, "Always use mon/ton/son before feminine words starting with a vowel."),
                        AssessmentQuestion("a1_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Plural possessive for « mes parents » vs « ___ enfants » (their children):", null, listOf("leurs enfants", "leur enfants", "son enfants", "notre enfants"), 0, "Plural noun (enfants) → leurs."),
                        AssessmentQuestion("a1_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the family description:", "Ma tante habite à Toulouse avec ses deux enfants.", listOf("My aunt lives in Toulouse with her two children.", "My uncle lives in Paris.", "My sister has one cat.", "Our grandparents visit Toulouse."), 0, "Ma tante = my aunt."),
                        AssessmentQuestion("a1_u3_l1_q4", QuestionKind.FILL_BLANK, "Adjective agreement: « J'aime les maisons ___. » (grand, fem. plural)", null, listOf("grandes", "grand", "grande", "grands"), 0, "Maison is feminine plural → grandes.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l2",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Groceries & Partitive Articles",
                    subtitle = "Du pain, de la confiture, pas de sucre",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je prends du pain, de la confiture et des œufs.", "I have some bread, jam, and eggs.", "/dy pɛ̃ də la kɔ̃.fi.tyʁ/", "Partitives mean 'some' of an uncountable item: du (m), de la (f), de l' (vowel), des (pl)."),
                        StudyCard("Je ne bois pas de lait le soir.", "I don't drink milk in the evening.", "/pa də lɛ/", "After negative ne...pas, du / de la / des become simply DE (or d')!"),
                        StudyCard("Un kilo de pommes et une bouteille d'huile", "A kilo of apples and a bottle of oil", "/œ̃ ki.lo də pɔm/", "Quantities (beaucoup de, un peu de, un verre de) also take plain DE."),
                        StudyCard("Je voudrais deux cents grammes de fromage.", "I would like 200 grams of cheese.", "/dø sɑ̃ ɡʁam/", "Essential phrase at a French fromagerie or market.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l2_q1", QuestionKind.FILL_BLANK, "Affirmative partitive: « Le matin, je bois ___ thé vert. » (le thé = masc.)", null, listOf("du", "de la", "des", "de"), 0, "Masculine uncountable → du."),
                        AssessmentQuestion("a1_u3_l2_q2", QuestionKind.FILL_BLANK, "Negative rule: « Je ne mange pas ___ viande. »", null, listOf("de", "de la", "du", "des"), 0, "In negation, partitives drop to de/d'."),
                        AssessmentQuestion("a1_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the bakery order:", "Je voudrais une baguette bien cuite et un peu de beurre.", listOf("A well-baked baguette and a little butter.", "Two loaves of bread and jam.", "Only a bottle of water.", "Two croissants without butter."), 0, "Un peu de = a little bit of."),
                        AssessmentQuestion("a1_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which takes DE (not des) because of a quantity word?", null, listOf("Beaucoup de légumes", "J'aime les légumes", "Je mange des légumes", "Ce sont des légumes"), 0, "Beaucoup de + noun never becomes 'beaucoup des'.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l3",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Daily Routine & Reflexive Verbs",
                    subtitle = "Se réveiller, se doucher, se coucher",
                    xpReward = 40,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Je me réveille à sept heures.", "I wake up at 7 o'clock.", "/ʒə mə ʁe.vɛj/", "Reflexive pronouns: me (je), te (tu), se (il/elle), nous (nous), vous (vous), se (ils)."),
                        StudyCard("Nous nous promenons souvent le soir.", "We often go for a walk in the evening.", "/nu nu pʁɔm.nɔ̃/", "Yes, 'nous nous' and 'vous vous' repeat naturally!"),
                        StudyCard("Elle ne se dépêche jamais le week-end.", "She never rushes on weekends.", "/ɛl nə sə de.pɛʃ ʒa.mɛ/", "Negation wraps around both pronoun + verb: ne [pronoun verb] pas/jamais."),
                        StudyCard("À quelle heure te couches-tu ?", "What time do you go to bed?", "/a kɛl œʁ/", "Informal: Tu te couches à quelle heure ?")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l3_q1", QuestionKind.FILL_BLANK, "Complete: « Tu ___ brosses les dents après le repas. »", null, listOf("te", "me", "se", "vous"), 0, "Tu → reflexive pronoun te."),
                        AssessmentQuestion("a1_u3_l3_q2", QuestionKind.MULTIPLE_CHOICE, "How do you say 'We get dressed' (s'habiller)?", null, listOf("Nous nous habillons.", "Nous s'habillons.", "Nous habillons.", "Vous nous habillez."), 0, "Nous requires nous nous + verb."),
                        AssessmentQuestion("a1_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the routine:", "D'habitude, je me couche vers vingt-deux heures.", listOf("Usually I go to bed around 10 PM.", "I wake up at 10 AM.", "I go to work at 10 PM.", "I never sleep late."), 0, "Se coucher = to go to bed; vers 22h = around 10 PM."),
                        AssessmentQuestion("a1_u3_l3_q4", QuestionKind.MULTIPLE_CHOICE, "Which sentence is negated properly?", null, listOf("Il ne se lève pas tôt.", "Il se ne lève pas tôt.", "Il ne lève se pas tôt.", "Il pas se lève tôt."), 0, "ne goes right before the reflexive pronoun se.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u3_rev_1", QuestionKind.FILL_BLANK, "Complete: « ___ école est près de ___ maison. » (my)", null, listOf("Mon / ma", "Ma / ma", "Ma / mon", "Mes / ma"), 0, "École is feminine starting with a vowel → mon école; maison starts with m → ma maison."),
                AssessmentQuestion("a1_u3_rev_2", QuestionKind.FILL_BLANK, "Complete: « Vous voulez ___ fromage ? Non merci, je ne mange pas ___ fromage. »", null, listOf("du / de", "de / du", "des / de", "le / des"), 0, "Affirmative takes du; negative takes de."),
                AssessmentQuestion("a1_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the morning routine:", "Chaque matin, elle se lève à six heures et prépare du café.", listOf("Every morning she gets up at 6 AM and makes coffee.", "She sleeps until noon.", "She buys tea at the bakery.", "Her brother wakes up at 6 AM."), 0, "Se lève à 6h + prépare du café."),
                AssessmentQuestion("a1_u3_rev_4", QuestionKind.MULTIPLE_CHOICE, "Select the accurate plural agreement:", null, listOf("De jolies fleurs fraîches", "De joli fleurs frais", "Des jolies fleur fraîche", "De jolis fleurs fraîches"), 0, "Fleur is feminine plural → jolies + fraîches."),
                AssessmentQuestion("a1_u3_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which phrase means 'We never go to bed late'?", null, listOf("Nous ne nous couchons jamais tard.", "Nous ne couchons nous jamais tard.", "Nous nous ne couchons jamais tard.", "Nous ne nous couchons pas jamais."), 0, "ne ... jamais wraps around 'nous couchons'.")
            )
        )
    )

    private val a2Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a2_u1",
            cefr = CefrLevel.A2,
            orderInLevel = 1,
            title = "Unit 4 • Passé Composé Stories (NCLC 3)",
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
                        StudyCard("Nous avons pris le train de neuf heures.", "We took the 9 o'clock train.", "/nu.z‿a.vɔ̃ pʁi lə tʁɛ̃/", "Irregular past participles: prendre → pris, faire → fait, voir → vu, écrire → écrit."),
                        StudyCard("Tu n'as pas encore lu ce livre ?", "Haven't you read this book yet?", "/ty na pa.z‿ɑ̃.kɔʁ ly/", "Negation wraps around the auxiliary verb: n'as pas."),
                        StudyCard("J'ai beaucoup aimé le film !", "I really liked the movie!", "/ʒɛ bo.ku ɛ.me lə film/", "Short adverbs like beaucoup, déjà, bien sit between avoir and the participle.")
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
            title = "Unit 5 • Imparfait, Future & Wellness (NCLC 3–4)",
            description = "Describe childhood habits, background scenes, upcoming plans, and doctor visits.",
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
                        AssessmentQuestion("a2_u2_l1_q4", QuestionKind.FILL_BLANK, "Only irregular stem in imparfait: « Quand tu ___ jeune... » (être)", null, listOf("étais", "es", "sois", "faisais"), 0, "Être uses the irregular stem ét-: j'étais, tu étais.")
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
                AssessmentQuestion("a2_u2_rev_2", QuestionKind.MULTIPLE_CHOICE, "Select the accurate near-future sentence:", null, listOf("Ils vont déménager en juin.", "Ils ont déménagé en juin.", "Ils déménageaient en juin.", "Ils vont déménagé en juin."), 0, "Aller conjugated + infinitive déménager."),
                AssessmentQuestion("a2_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Il pleuvait fort quand mon bus est arrivé.", listOf("It was raining hard when my bus arrived.", "It will rain tomorrow morning.", "The bus didn't stop.", "I took an umbrella to work."), 0, "Imparfait background + passé composé arrival."),
                AssessmentQuestion("a2_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « Elle a mal ___ yeux après l'écran. » (plural: les yeux)", null, listOf("aux", "au", "à la", "à"), 0, "à + les = aux."),
                AssessmentQuestion("a2_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "Which expression means 'since yesterday'?", null, listOf("depuis hier", "demain matin", "pendant demain", "chez hier"), 0, "Depuis + time point expresses duration starting in the past.")
            )
        ),
        CurriculumUnit(
            id = "a2_u3",
            cefr = CefrLevel.A2,
            orderInLevel = 3,
            title = "Unit 6 • Pragmatics, Housing & Questions (NCLC 4)",
            description = "Bridge to B1/TEF Section A: ask natural questions, book apartments, and handle phone calls.",
            trophyTitle = "NCLC 4 Bridge Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u3_l1",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Asking Questions Three Ways",
                    subtitle = "Est-ce que, Qui/Que/Quand & Inversion",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Est-ce que le loyer inclut le chauffage ?", "Does the rent include heating?", "/ɛs.kə lə lwa.je/", "Est-ce que + subject + verb is clean, polite, and great for TEF/TCF A2–B2."),
                        StudyCard("Quel jour visitez-vous l'appartement ?", "Which day are you visiting the apartment?", "/kɛl ʒuʁ vi.zi.te vu/", "Inversion (verb-subject) elevates spoken and written questions!"),
                        StudyCard("Que cherchez-vous ? / Qu'est-ce que vous cherchez ?", "What are you looking for?", "/kə ʃɛʁ.ʃe vu/", "Quel(le)(s) agrees with the noun; Que asks 'what'."),
                        StudyCard("Depuis combien de temps travaillez-vous ici ?", "How long have you worked here?", "/də.pɥi kɔ̃.bjɛ̃ də tɑ̃/", "Use present tense + depuis for actions still continuing now!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l1_q1", QuestionKind.FILL_BLANK, "Complete: « ___ heure part le train ? » (fem. heure)", null, listOf("À quelle", "À quel", "À quels", "Auquel"), 0, "Heure is feminine singular → quelle heure."),
                        AssessmentQuestion("a2_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "How do you ask 'How long have you lived in Quebec?' accurately?", null, listOf("Depuis combien de temps habitez-vous au Québec ?", "Pour combien de temps avez-vous habité au Québec ?", "Combien habitez-vous ?", "Quand êtes-vous habité au Québec ?"), 0, "Depuis combien de temps + present tense."),
                        AssessmentQuestion("a2_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the inquiry:", "Où se trouve l'arrêt de bus le plus proche ?", listOf("Where is the closest bus stop located?", "When does the next bus arrive?", "How much is a bus ticket?", "Does this bus go downtown?"), 0, "Se trouver = to be located; le plus proche = the closest."),
                        AssessmentQuestion("a2_u3_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Identify the formal inverted question:", null, listOf("Parlez-vous anglais ?", "Vous parlez anglais ?", "Est-ce que vous parlez anglais ?", "Parlez vous anglais ?"), 0, "Formal inversion joins verb and pronoun with a hyphen.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l2",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Housing & Rental Advertisements",
                    subtitle = "Meublé, charges comprises, bail, caution",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Studio meublé, charges comprises, proche métro", "Furnished studio, utilities included, near metro", "/sty.djo mø.ble/", "TEF/TCF Reading Section A loves real estate classifieds!"),
                        StudyCard("Le dépôt de garantie (la caution) équivaut à un mois de loyer.", "The security deposit equals one month's rent.", "/la ko.sjɔ̃/", "Caution = security deposit; bail = lease agreement."),
                        StudyCard("L'appartement est disponible dès le 1er juillet.", "The apartment is available from July 1st.", "/dɛ lə pʁə.mje/", "Dès = as early as / starting from."),
                        StudyCard("Y a-t-il un ascenseur ou un balcon ?", "Is there an elevator or a balcony?", "/ja.t‿il/", "Y a-t-il adds a phonetic -t- between a and il.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "In a French apartment listing, what does « CC / charges comprises » mean?", null, listOf("Utilities / building fees included", "Parking space required", "Unfurnished apartment", "Short-term vacation only"), 0, "Charges comprises (CC) means water/building maintenance are included."),
                        AssessmentQuestion("a2_u3_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What is the opposite of « meublé »?", null, listOf("vide / non meublé", "lumineux", "calme", "neuf"), 0, "Meublé = furnished; vide / non meublé = unfurnished."),
                        AssessmentQuestion("a2_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the landlord:", "Le trois-pièces est au quatrième étage sans ascenseur.", listOf("The 2-bedroom (3-room) flat is on the 4th floor with no elevator.", "There are 3 bathrooms with an elevator.", "The studio is on the ground floor.", "Rent includes heating and internet."), 0, "Trois-pièces = 3 main rooms; sans ascenseur = walk-up."),
                        AssessmentQuestion("a2_u3_l2_q4", QuestionKind.FILL_BLANK, "Complete the formal 'is there' question: « Y ___ -il une cave ? »", null, listOf("a-t", "a", "est-t", "ont"), 0, "Inversion of il y a is y a-t-il.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u3_l3",
                    unitId = "a2_u3",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Invitations, Phone Calls & Excuses",
                    subtitle = "Accepter, refuser poliment & au téléphone",
                    xpReward = 50,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Allô, c'est de la part de qui ?", "Hello, who is calling?", "/sɛ də la paʁ də ki/", "Standard polite French telephone etiquette."),
                        StudyCard("Je suis désolé(e), j'ai un empêchement.", "I'm sorry, something unexpected came up.", "/ʒɛ œ̃.n‿ɑ̃.pɛʃ.mɑ̃/", "Polite way to decline an invitation without oversharing."),
                        StudyCard("Avec grand plaisir ! On se retrouve devant la gare ?", "With great pleasure! Shall we meet outside the station?", "/ɔ̃ sə ʁə.tʁuv/", "Se retrouver = to meet up at an agreed spot."),
                        StudyCard("Ne quittez pas, je vous passe le service client.", "Hold on, I'm transferring you to customer service.", "/nə ki.te pa/", "Common phrase in TEF/TCF Listening phone dialogues.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "You hear « Ne quittez pas » on the phone. What should you do?", null, listOf("Stay on the line (hold)", "Hang up immediately", "Leave a voicemail", "Call back tomorrow"), 0, "Ne quittez pas literally means 'don't leave the line' (please hold)."),
                        AssessmentQuestion("a2_u3_l3_q2", QuestionKind.MULTIPLE_CHOICE, "Best polite way to turn down a dinner invitation:", null, listOf("C'est très gentil, mais j'ai déjà quelque chose de prévu.", "Non, je ne veux pas venir.", "Tu me déranges.", "J'ai oublié ton nom."), 0, "Compliment + reason ('I already have plans') keeps it warm and polite."),
                        AssessmentQuestion("a2_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the voicemail:", "Je suis navrée, j'ai raté mon train ; on reporte à demain ?", listOf("She missed her train and asks to postpone until tomorrow.", "She arrived early at the café.", "She is calling from the restaurant.", "She wants to cancel permanently."), 0, "Reporter = to postpone/reschedule."),
                        AssessmentQuestion("a2_u3_l3_q4", QuestionKind.FILL_BLANK, "Complete the phone greeting: « C'est de la ___ de Mme Laurent. »", null, listOf("part", "côté", "voix", "fois"), 0, "De la part de = on behalf of / calling from.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u3_rev_1", QuestionKind.FILL_BLANK, "Question: « Depuis ___ habitez-vous à Ottawa ? »", null, listOf("quand", "quelles", "que", "dont"), 0, "Depuis quand = since when / how long."),
                AssessmentQuestion("a2_u3_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which listing includes water and building maintenance?", null, listOf("T2 rénové, charges comprises", "Studio vide, hors charges", "Maison à rénover", "Sous-location sans bail"), 0, "Charges comprises = utilities/maintenance included."),
                AssessmentQuestion("a2_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the phone exchange:", "Bonjour, je souhaiterais savoir si le studio rue Victor Hugo est encore libre.", listOf("Caller wants to know if the studio is still available.", "Caller is cancelling a lease.", "Caller is reporting a leak.", "Caller asks for directions to the station."), 0, "Est encore libre = is still available."),
                AssessmentQuestion("a2_u3_rev_4", QuestionKind.FILL_BLANK, "Complete: « ___ -t-il un parking privé ? »", null, listOf("Y a", "Est", "Ont", "Va"), 0, "Y a-t-il = is there."),
                AssessmentQuestion("a2_u3_rev_5", QuestionKind.MULTIPLE_CHOICE, "Meaning of « reporter un rendez-vous »:", null, listOf("To reschedule / postpone an appointment", "To report someone", "To repeat a sentence", "To confirm an invoice"), 0, "Reporter = to postpone (false friend alert!).")
            )
        )
    )
}
