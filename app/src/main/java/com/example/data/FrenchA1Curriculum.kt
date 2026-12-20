package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * Inspire 1+ Foundation (CEFR A1 Units 1–3): Phonetics, Politeness, Identity,
 * Present Tense (-ER & core irregulars), Daily Schedule, Food/Markets, Directions & Weather.
 */
object FrenchA1Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a1_u1",
            cefr = CefrLevel.A1,
            orderInLevel = 1,
            title = "Unit 1 • Bonjour, Phonetics & Café (NCLC 1)",
            description = "Master French politeness (tu vs vous), spelling & accents, café ordering, numbers 0–1000 & classroom essentials.",
            trophyTitle = "Café Flâneur Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u1_l1",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Greetings & Politeness (Tu vs Vous)",
                    subtitle = "Bonjour, bonsoir, s'il vous plaît & registers",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Bonjour ! Comment allez-vous ?", "Hello! How are you? (formal)", "/bɔ̃.ʒuʁ kɔ.mɑ̃.t‿a.le vu/", "Always say Bonjour before any request—even in a busy bakery or shop."),
                        StudyCard("Bonsoir Madame, je vous en prie.", "Good evening Ma'am, please go ahead.", "/bɔ̃.swaʁ ma.dam/", "Switch from Bonjour to Bonsoir around 6:00 PM or dusk."),
                        StudyCard("Salut ! Ça va bien, et toi ?", "Hi! Doing well, and you? (informal)", "/sa.ly sa va bjɛ̃/", "Use Salut and tu only with friends, peers, family, or children."),
                        StudyCard("Je m'appelle Camille. Enchanté(e) !", "My name is Camille. Nice to meet you!", "/ʒə ma.pɛl ka.mij/", "Add a silent -e in writing (enchantée) if the speaker is female."),
                        StudyCard("Comment vous appelez-vous ?", "What is your name? (formal)", "/kɔ.mɑ̃ vu.z‿a.ple vu/", "Informal equivalent: Tu t'appelles comment ?"),
                        StudyCard("Excusez-moi, s'il vous plaît.", "Excuse me, please.", "/ɛks.ky.ze mwa sil vu plɛ/", "Informal: s'il te plaît (to one friend)."),
                        StudyCard("Merci beaucoup ! — De rien.", "Thank you very much! — You're welcome.", "/mɛʁ.si bo.ku/", "Polite formal response to merci: Je vous en prie."),
                        StudyCard("Au revoir et bonne journée !", "Goodbye and have a great day!", "/o ʁə.vwaʁ e bɔn ʒuʁ.ne/", "Use bonne soirée in the evening and bon week-end on Fridays.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l1_q1", QuestionKind.MULTIPLE_CHOICE, "You walk into a bakery in Lyon at 10 AM. What do you say first?", null, listOf("Bonjour !", "Comment t'appelles ?", "Tu veux du pain ?", "Bonne nuit !"), 0, "French etiquette requires greeting with Bonjour first."),
                        AssessmentQuestion("a1_u1_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Which pronoun fits speaking to your teacher, doctor, or a stranger?", null, listOf("vous", "tu", "ils", "nous"), 0, "Vous marks politeness, respect, and social distance."),
                        AssessmentQuestion("a1_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Pip's greeting:", "Bonsoir ! Comment allez-vous aujourd'hui ?", listOf("Good evening! How are you today?", "Goodbye! See you tomorrow.", "Hi friend, what's new?", "My name is Pip."), 0, "Bonsoir is the polite evening greeting."),
                        AssessmentQuestion("a1_u1_l1_q4", QuestionKind.FILL_BLANK, "Complete politely: « Merci beaucoup ! — ___ »", null, listOf("Je vous en prie.", "S'il vous plaît.", "Enchanté.", "Bonsoir."), 0, "Je vous en prie = 'You're welcome' (formal)."),
                        AssessmentQuestion("a1_u1_l1_q5", QuestionKind.FILL_BLANK, "Introduce yourself: « Je ___ Lucas. »", null, listOf("m'appelle", "t'appelles", "suis appelle", "appelle"), 0, "Reflexive verb s'appeler → je m'appelle."),
                        AssessmentQuestion("a1_u1_l1_q6", QuestionKind.MULTIPLE_CHOICE, "When leaving a café at 8:30 PM, which farewell fits best?", null, listOf("Bonne soirée !", "Bonne journée !", "Bonjour !", "De rien !"), 0, "Use bonne soirée in the evening; bonne nuit only when going to sleep."),
                        AssessmentQuestion("a1_u1_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the introduction:", "Enchantée, moi c'est Léa. Et vous ?", listOf("Nice to meet you, I'm Léa. And you?", "Good night, Léa.", "Please sit down, Léa.", "Where does Léa live?"), 0, "Moi c'est... is natural spoken French for introducing your name."),
                        AssessmentQuestion("a1_u1_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Informal 'please' when asking a close friend for help:", null, listOf("s'il te plaît", "s'il vous plaît", "je vous en prie", "comment allez-vous"), 0, "Te corresponds to tu; vous corresponds to vous.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l2",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "At the Café & Gendered Articles",
                    subtitle = "un, une, des, le, la, l', les & Je voudrais",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Je voudrais un café crème, s'il vous plaît.", "I would like a coffee with cream, please.", "/ʒə vu.dʁɛ œ̃ ka.fe kʁɛm/", "Je voudrais (conditional) is polite; avoid blunt Je veux."),
                        StudyCard("Un croissant et une baguette tradition.", "A croissant and a traditional baguette.", "/œ̃ kʁwa.sɑ̃ e yn ba.ɡɛt/", "Un = masculine singular; une = feminine singular."),
                        StudyCard("Je prends un thé vert et une tarte aux pommes.", "I'll have a green tea and an apple tart.", "/ʒə pʁɑ̃/", "Prendre (je prends, vous prenez) is the natural verb for ordering food."),
                        StudyCard("Une carafe d'eau et des serviettes, merci.", "A pitcher of tap water and napkins, thanks.", "/yn ka.ʁaf do/", "Tap water (une carafe d'eau) is always free in French restaurants."),
                        StudyCard("Le jus d'orange, la salade et l'addition.", "The orange juice, the salad, and the bill.", "/lə ʒy la sa.lad la.di.sjɔ̃/", "Definite articles: le (m.), la (f.), l' (before vowel/silent h), les (pl.)."),
                        StudyCard("Avec ou sans sucre ?", "With or without sugar?", "/a.vɛk u sɑ̃ sykʁ/", "Pair everyday opposites early: avec / sans, chaud / froid."),
                        StudyCard("C'est délicieux ! C'est sur place ou à emporter ?", "It's delicious! For here or to go?", "/syʁ plas u a ɑ̃.pɔʁ.te/", "Cafés often charge slightly less at the counter (au comptoir) or to go."),
                        StudyCard("L'addition, s'il vous plaît.", "The bill, please.", "/la.di.sjɔ̃ sil vu plɛ/", "French servers wait until you ask for l'addition rather than rushing you.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l2_q1", QuestionKind.FILL_BLANK, "Order politely: « ___ un chocolat chaud, s'il vous plaît. »", null, listOf("Je voudrais", "Je suis", "J'ai", "Je m'appelle"), 0, "Je voudrais = I would like."),
                        AssessmentQuestion("a1_u1_l2_q2", QuestionKind.FILL_BLANK, "Choose the feminine article: « ___ brioche au beurre »", null, listOf("une", "un", "le", "les"), 0, "Brioche is feminine singular → une brioche."),
                        AssessmentQuestion("a1_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the waiter:", "C'est pour consommer sur place ou à emporter ?", listOf("Is it for here or to go?", "Would you like sugar with that?", "Are you paying by card?", "How many croissants do you want?"), 0, "Sur place = dine in; à emporter = takeaway."),
                        AssessmentQuestion("a1_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Before a vowel like 'eau' (water) or 'addition', 'le/la' becomes:", null, listOf("l' (l'eau, l'addition)", "les", "un", "des"), 0, "Elision merges le/la into l' before vowels or mute h."),
                        AssessmentQuestion("a1_u1_l2_q5", QuestionKind.FILL_BLANK, "Complete with plural indefinite article: « Nous prenons ___ croissants. »", null, listOf("des", "un", "la", "l'"), 0, "Des = some / plural 'a' before plural nouns."),
                        AssessmentQuestion("a1_u1_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Which verb means 'I'll have / I'm taking' when ordering at a table?", null, listOf("Je prends", "Je fais", "Je vais", "Je suis"), 0, "Prendre is standard for ordering food and drinks."),
                        AssessmentQuestion("a1_u1_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the order:", "Je voudrais une carafe d'eau et deux expressos, s'il vous plaît.", listOf("A pitcher of tap water and two espressos, please.", "Two bottles of sparkling water.", "One tea without sugar.", "The bill and a croissant."), 0, "Une carafe d'eau = free pitcher of tap water."),
                        AssessmentQuestion("a1_u1_l2_q8", QuestionKind.MULTIPLE_CHOICE, "How do you politely ask for the check?", null, listOf("L'addition, s'il vous plaît.", "Donnez l'argent !", "Je veux payer maintenant.", "Combien ça va ?"), 0, "L'addition, s'il vous plaît is polite and natural.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l3",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Numbers 0–1000 & Euro Checkout",
                    subtitle = "Base-20 math (70, 80, 90), prices & paying",
                    xpReward = 35,
                    plumeReward = 14,
                    studyCards = listOf(
                        StudyCard("Zéro à vingt : un, cinq, dix, quinze, vingt.", "0 to 20: 1, 5, 10, 15, 20.", "/zɛ.ʁo a vɛ̃/", "Memorize 11–16 (-ze endings: onze, douze, treize, quatorze, quinze, seize)."),
                        StudyCard("Vingt-et-un, trente, quarante, cinquante, soixante.", "21, 30, 40, 50, 60.", "/swasɑ̃t/", "Add 'et' only before 1 (vingt et un, trente et un); hyphenate all others."),
                        StudyCard("70 = soixante-dix ; 75 = soixante-quinze.", "70 = 60+10; 75 = 60+15.", "/swa.sɑ̃t dis/", "In Belgium and Switzerland, 70 is septante and 90 is nonante!"),
                        StudyCard("80 = quatre-vingts ; 90 = quatre-vingt-dix.", "80 = 4×20; 90 = 4×20+10.", "/ka.tʁə.vɛ̃ dis/", "Drop the -s on quatre-vingts whenever another digit follows (quatre-vingt-deux)."),
                        StudyCard("Cent (100), deux cents (200), mille (1000).", "100, 200, 1000.", "/sɑ̃ dø sɑ̃ mil/", "Mille NEVER takes a plural -s (deux mille euros)."),
                        StudyCard("C'est combien ? — Ça fait quinze euros quarante.", "How much is it? — That comes to €15.40.", "/sɛ kɔ̃.bjɛ̃/", "Say 'euros' where the decimal sits: quinze euros quarante."),
                        StudyCard("Vous réglez comment ? Par carte ou en espèces ?", "How are you paying? By card or cash?", "/paʁ kaʁt u ɑ̃.n‿ɛs.pɛs/", "Sans contact = contactless tap-to-pay."),
                        StudyCard("Vous voulez un ticket de caisse ?", "Would you like a receipt?", "/œ̃ ti.kɛ də kɛs/", "Answer: Oui, s'il vous plaît / Non merci, pas besoin.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l3_q1", QuestionKind.MULTIPLE_CHOICE, "How do you say 72 in standard metropolitan French?", null, listOf("soixante-douze", "soixante-deux", "quatre-vingt-douze", "septante-douze"), 0, "70–79 use 60 + 10..19: 60 + 12 = soixante-douze."),
                        AssessmentQuestion("a1_u1_l3_q2", QuestionKind.MULTIPLE_CHOICE, "What number is « quatre-vingt-quatorze »?", null, listOf("94", "84", "74", "44"), 0, "4 × 20 + 14 = 94."),
                        AssessmentQuestion("a1_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the cashier:", "Ça fait vingt-trois euros cinquante, s'il vous plaît.", listOf("€23.50", "€32.50", "€23.15", "€13.50"), 0, "Vingt-trois (23) euros cinquante (50)."),
                        AssessmentQuestion("a1_u1_l3_q4", QuestionKind.FILL_BLANK, "Ask the price naturally: « Excusez-moi, ___ ? »", null, listOf("c'est combien", "comment êtes-vous", "quel âge", "où allez-vous"), 0, "C'est combien ? is the universal price question."),
                        AssessmentQuestion("a1_u1_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Which spelling of 2,000 is grammatically accurate?", null, listOf("deux mille", "deux milles", "deux-mille-s", "vingt cents"), 0, "Mille is invariable and never takes an -s."),
                        AssessmentQuestion("a1_u1_l3_q6", QuestionKind.FILL_BLANK, "Complete: « Je paie ___ carte sans contact. »", null, listOf("par", "en", "avec de", "sur"), 0, "Par carte (by card) vs en espèces (in cash)."),
                        AssessmentQuestion("a1_u1_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the phone digits / total:", "Le total s'élève à quatre-vingts euros.", listOf("€80", "€90", "€70", "€420"), 0, "Quatre-vingts = 80."),
                        AssessmentQuestion("a1_u1_l3_q8", QuestionKind.MULTIPLE_CHOICE, "What does « en espèces » mean?", null, listOf("In cash", "By check", "Contactless card", "Gift voucher"), 0, "En espèces = cash; par carte = by card.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l4",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Accents, Nasals & Liaison",
                    subtitle = "é/è/ê/ç, CaReFuL endings, u vs ou & liaisons",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("é (café) = crisp 'ay'; è / ê (crème, fête) = open 'eh'.", "Accents é (/e/) vs è/ê (/ɛ/).", "/ka.fe vs kʁɛm/", "Accent aigu tilts up right (é); grave tilts down left (è); circumflex (ê) often marks a historic silent 's' (forêt/forest)."),
                        StudyCard("ç (la cédille) turns hard C into soft /s/: français, garçon.", "Cedilla ç = soft /s/ before a, o, u.", "/fʁɑ̃.sɛ/", "Without ç, 'ca/co/cu' sound like 'ka/ko/ku'."),
                        StudyCard("an/en (/ɑ̃/), on (/ɔ̃/), in/ain (/ɛ̃/) — keep N silent!", "Nasal vowels let air flow softly.", "/ɑ̃ ɔ̃ ɛ̃/", "Never touch your tongue to the roof of your mouth for an N at the end of a nasal syllable."),
                        StudyCard("u (/y/: tu, rue) vs ou (/u/: tout, roue).", "Tight front lips for u vs back 'oo' for ou.", "/ty vs tu/", "Say 'ee' while keeping your lips rounded tight for 'oo' to produce French /y/!"),
                        StudyCard("CaReFuL: final C, R, F, L are usually pronounced (avec, chef).", "Other final consonants (s, t, d, x, p) stay silent.", "/a.vɛk ʃɛf/", "Silent finals: petit, froid, beaucoup, trois, Paris."),
                        StudyCard("Les amis (/le.z‿a.mi/) — Liaison carries silent S as /z/.", "Link silent final consonants before vowels or mute h.", "/le.z‿a.mi/", "Plural s/x links as /z/; d links as /t/ (grand_homme); n links in un_ami."),
                        StudyCard("Attention : NEVER make a liaison after 'et' (and).", "Pain et beurre; lui et elle.", "/pɛ̃ e bœʁ/", "Speaking 'et_elle' with a /t/ sound is a classic error—keep the t silent!"),
                        StudyCard("Un hôtel, un hôpital (h muet) vs un héros (h aspiré).", "Mute h allows elision/liaison; aspirated h blocks it.", "/œ̃.n‿o.tɛl/", "Say les_hôtels (/z/) but les | héros (no /z/ liaison!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Why does 'français' need the cedilla under the c (ç)?", null, listOf("To soften C to /s/ before a", "To make the vowel nasal", "To mark past tense", "To silence the final s"), 0, "Before a/o/u, plain c sounds like /k/, so ç keeps it /s/."),
                        AssessmentQuestion("a1_u1_l4_q2", QuestionKind.LISTENING_CHOICE, "Listen carefully for the liaison:", "Les amis arrivent à dix heures.", listOf("Friends arrive at 10 o'clock (liaisons /z/).", "Read the friend's book.", "Friends left at 6 o'clock.", "Let's walk to the museum."), 0, "Les_amis (/z/) and dix_heures (/z/) demonstrate mandatory plural/number liaisons."),
                        AssessmentQuestion("a1_u1_l4_q3", QuestionKind.MULTIPLE_CHOICE, "Which pair contrasts French /y/ and /u/ accurately?", null, listOf("tu (you) vs tout (all)", "café vs crème", "bon vs bonne", "et vs est"), 0, "Tu uses tight front /y/; tout uses back /u/."),
                        AssessmentQuestion("a1_u1_l4_q4", QuestionKind.FILL_BLANK, "Identify the word where the final consonant IS pronounced aloud:", null, listOf("avec", "petit", "beaucoup", "trois"), 0, "C is in CaReFuL—avec ends in pronounced /k/!"),
                        AssessmentQuestion("a1_u1_l4_q5", QuestionKind.MULTIPLE_CHOICE, "In which phrase is a liaison strictly FORBIDDEN?", null, listOf("un café et un thé", "les amis", "nous avons", "deux ans"), 0, "Never link the silent 't' in 'et' (and) to the following word."),
                        AssessmentQuestion("a1_u1_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Why is 'bonne' NOT nasal while 'bon' IS nasal?", null, listOf("Doubling the n + vowel stops the nasalization", "Only plural words are nasal", "Because b starts the word", "Bonne is masculine"), 0, "Nasalization cancels whenever n/m is doubled or followed by a pronounced vowel."),
                        AssessmentQuestion("a1_u1_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the minimal pair:", "J'ai vu toute la rue.", listOf("I saw the whole street.", "I drank cold milk.", "I read two letters.", "You took the blue bus."), 0, "Contrasts vu (/y/), toute (/u/), rue (/y/)."),
                        AssessmentQuestion("a1_u1_l4_q8", QuestionKind.MULTIPLE_CHOICE, "How does accent aigu (é) differ from accent grave (è)?", null, listOf("é is closed /e/ ('café'); è is open /ɛ/ ('crème')", "é is silent; è is nasal", "Both sound identical", "é only occurs on verbs"), 0, "é = /e/, è = /ɛ/.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u1_l5",
                    unitId = "a1_u1",
                    cefr = CefrLevel.A1,
                    orderInUnit = 5,
                    title = "Alphabet, Spelling & Class Basics",
                    subtitle = "Inspire 1 Unit 0–1: Épeler, classroom phrases & asking help",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Pouvez-vous épeler votre nom, s'il vous plaît ?", "Can you spell your last name, please?", "/pu.ve vu e.pə.le/", "French G sounds like 'zhay' and J sounds like 'zhee'—reverse of English!"),
                        StudyCard("C'est avec un accent aigu ou un e simple ?", "Is that with an acute accent or a plain e?", "/sɛ.t‿a.vɛk œ̃.n‿ak.sɑ̃/", "Useful when giving your email or address over the phone."),
                        StudyCard("Comment dit-on « notebook » en français ? — Un cahier.", "How do you say 'notebook' in French? — A notebook.", "/kɔ.mɑ̃ di tɔ̃/", "The #1 Inspire 1 classroom survival question!"),
                        StudyCard("Que veut dire ce mot ? Je ne comprends pas.", "What does this word mean? I don't understand.", "/kə vø diʁ sə mo/", "Vouloir dire = to mean."),
                        StudyCard("Pouvez-vous répéter plus lentement ?", "Could you repeat more slowly?", "/ply lɑ̃t.mɑ̃/", "Polite speed-control phrase for real conversations."),
                        StudyCard("Écoutez le dialogue, lisez et cochez la bonne réponse.", "Listen to the dialogue, read, and check the right answer.", "/e.ku.te li.ze kɔ.ʃe/", "Core exam instructions in DELF, TEF, and TCF!"),
                        StudyCard("Arobase (@), point (.), tiret (-), souligné (_).", "At sign (@), dot (.), hyphen (-), underscore (_).", "/a.ʁɔ.baz pwɛ̃ ti.ʁɛ/", "Essential to spell out your email address in admin calls."),
                        StudyCard("À la page douze, travaillez en binôme.", "On page 12, work in pairs.", "/ɑ̃ bi.nom/", "Textbook instruction vocabulary from Inspire 1.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u1_l5_q1", QuestionKind.MULTIPLE_CHOICE, "How do you ask someone to spell their last name?", null, listOf("Pouvez-vous épeler votre nom ?", "Pouvez-vous parler votre nom ?", "Comment écrivez votre âge ?", "Où habite votre nom ?"), 0, "Épeler = to spell."),
                        AssessmentQuestion("a1_u1_l5_q2", QuestionKind.MULTIPLE_CHOICE, "In French, how are the letters G and J pronounced?", null, listOf("G = 'zhay' (/ʒe/), J = 'zhee' (/ʒi/)", "Exactly like in English", "Both are silent", "G = 'gee', J = 'jay'"), 0, "French G and J swap compared to English!"),
                        AssessmentQuestion("a1_u1_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the teacher:", "Je ne comprends pas ce mot, pouvez-vous répéter plus lentement ?", listOf("I don't understand this word; could you repeat more slowly?", "Open your book to page 10.", "Write your email address.", "Work with a partner."), 0, "Comprendre = understand; plus lentement = more slowly."),
                        AssessmentQuestion("a1_u1_l5_q4", QuestionKind.FILL_BLANK, "Ask what a French word means: « Que ___ ce mot ? »", null, listOf("veut dire", "dit on", "fait il", "est ce"), 0, "Vouloir dire = to mean."),
                        AssessmentQuestion("a1_u1_l5_q5", QuestionKind.MULTIPLE_CHOICE, "When spelling out an email address, '@' is pronounced:", null, listOf("arobase", "tiret", "point", "accent"), 0, "Arobase = @; point = .; tiret = -."),
                        AssessmentQuestion("a1_u1_l5_q6", QuestionKind.FILL_BLANK, "Ask for a translation: « Comment ___ « pen » en français ? »", null, listOf("dit-on", "veut-on", "parle-t-on", "fait-on"), 0, "Comment dit-on... = How do you say..."),
                        AssessmentQuestion("a1_u1_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the exam instruction:", "Lisez le document puis cochez la bonne réponse.", listOf("Read the document then check the correct answer.", "Speak for two minutes about your family.", "Spell your first name aloud.", "Write a formal letter."), 0, "Lisez = read; cochez = check/tick."),
                        AssessmentQuestion("a1_u1_l5_q8", QuestionKind.MULTIPLE_CHOICE, "What does « en binôme » mean?", null, listOf("In pairs (2 people)", "Alone", "As a whole class", "For homework"), 0, "Un binôme = a pair of students.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u1_rev_1", QuestionKind.MULTIPLE_CHOICE, "Best greeting when entering a French pharmacy at 7:30 PM:", null, listOf("Bonsoir, Madame/Monsieur !", "Salut toi !", "Bonne nuit !", "De rien !"), 0, "Bonsoir + polite title fits evening shops."),
                AssessmentQuestion("a1_u1_rev_2", QuestionKind.FILL_BLANK, "Order cleanly: « Je ___ un thé à la menthe, s'il vous plaît. »", null, listOf("voudrais", "suis", "ai", "voulons"), 0, "Polite ordering uses je voudrais."),
                AssessmentQuestion("a1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Ça fait quatre-vingt-deux euros, vous payez par carte ?", listOf("It's €82; are you paying by card?", "It's €92 in cash.", "It's €72 with a receipt.", "It's €62 for here."), 0, "Quatre-vingt-deux = 82."),
                AssessmentQuestion("a1_u1_rev_4", QuestionKind.MULTIPLE_CHOICE, "Where IS a consonant liaison pronounced?", null, listOf("les amis (/le.z‿a.mi/)", "pain et eau", "un héros", "un café chaud"), 0, "Plural les links /z/ before vowel-initial amis."),
                AssessmentQuestion("a1_u1_rev_5", QuestionKind.FILL_BLANK, "Ask how to say something: « Comment ___ « library » en français ? »", null, listOf("dit-on", "épelle", "veut dire", "prend"), 0, "Comment dit-on... en français ?"),
                AssessmentQuestion("a1_u1_rev_6", QuestionKind.MULTIPLE_CHOICE, "Which word keeps a nasal vowel at the end?", null, listOf("croissant", "bonne", "banane", "téléphone"), 0, "Croissant ends in -ant (/ɑ̃/); bonne/banane/téléphone pronounce the n."),
                AssessmentQuestion("a1_u1_rev_7", QuestionKind.FILL_BLANK, "Choose the elided article before a vowel: « ___ addition, s'il vous plaît. »", null, listOf("L'", "Le", "La", "Un"), 0, "Addition starts with a vowel → L'addition."),
                AssessmentQuestion("a1_u1_rev_8", QuestionKind.MULTIPLE_CHOICE, "What is 79 in metropolitan French?", null, listOf("soixante-dix-neuf", "soixante-neuf", "quatre-vingt-neuf", "septante-neuf"), 0, "60 + 19 = soixante-dix-neuf.")
            )
        ),

        CurriculumUnit(
            id = "a1_u2",
            cefr = CefrLevel.A1,
            orderInLevel = 2,
            title = "Unit 2 • Identity, Countries & Present Tense (NCLC 1–2)",
            description = "Master Être & Avoir, -ER verbs, negation ne...pas, Aller, countries (en/au/aux), family possessives & dates.",
            trophyTitle = "Palais Royal Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u2_l1",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Être & Avoir Essentials",
                    subtitle = "Identity vs age, hunger, thirst & possession",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je suis canadien / canadienne. Et vous ?", "I am Canadian. And you?", "/ʒə sɥi ka.na.djɛ̃/", "Double final -n + -e for feminine nationalities ending in -ien."),
                        StudyCard("Tu es étudiant, il est médecin, nous sommes prêts.", "You are a student, he is a doctor, we are ready.", "/ty ɛ il ɛ nu sɔm/", "Jobs drop the article after être: Je suis ingénieur (NOT *un ingénieur*)."),
                        StudyCard("Vous êtes d'où ? Ils sont de Montréal.", "Where are you from? They are from Montreal.", "/vu.z‿ɛt du/", "Liaison between vous_êtes (/z/) and ils_sont."),
                        StudyCard("J'ai vingt-huit ans.", "I am 28 years old.", "/ʒɛ vɛ̃.t‿ɥi.t‿ɑ̃/", "CRITICAL: French uses AVOIR (not être!) for age."),
                        StudyCard("Tu as un frère ; elle a deux sœurs.", "You have a brother; she has two sisters.", "/ty a ɛl a/", "Avoir conjugation: j'ai, tu as, il/elle/on a, nous avons, vous avez, ils/elles ont."),
                        StudyCard("J'ai faim, j'ai soif, j'ai froid, j'ai chaud.", "I'm hungry, thirsty, cold, warm.", "/ʒɛ fɛ̃ ʒɛ swaf/", "Physical states use avoir + noun (not être!)."),
                        StudyCard("Il a besoin d'un stylo ; nous avons envie de dormir.", "He needs a pen; we feel like sleeping.", "/a.vwaʁ bə.zwɛ̃ də/", "Avoir besoin de = need; avoir envie de = feel like."),
                        StudyCard("C'est un bon ami / Il est sympathique.", "He is a good friend / He is nice.", "/sɛ.t‿œ̃ bɔ.n‿a.mi/", "Use C'est before a noun with article; use Il/Elle est before standalone adjectives.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l1_q1", QuestionKind.FILL_BLANK, "Express age accurately: « Mon frère ___ trente ans. »", null, listOf("a", "est", "es", "ont"), 0, "French uses avoir (il a) for age."),
                        AssessmentQuestion("a1_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "How do you say 'She is a doctor' with zero article errors?", null, listOf("Elle est médecin.", "Elle a médecin.", "Elle est un médecin.", "Elle sommes médecin."), 0, "Professions directly after être omit un/une."),
                        AssessmentQuestion("a1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Paul:", "J'ai très soif et un peu froid.", listOf("I am very thirsty and a bit cold.", "I am very tired and hungry.", "I am looking for a café.", "I have two sisters."), 0, "Avoir soif = thirsty; avoir froid = cold."),
                        AssessmentQuestion("a1_u2_l1_q4", QuestionKind.FILL_BLANK, "Conjugate être: « Vous ___ prêts pour le cours ? »", null, listOf("êtes", "sommes", "sont", "avez"), 0, "Vous êtes."),
                        AssessmentQuestion("a1_u2_l1_q5", QuestionKind.FILL_BLANK, "Conjugate avoir: « Mes parents ___ une maison à Nice. »", null, listOf("ont", "sont", "avons", "avez"), 0, "Mes parents (ils) → ont."),
                        AssessmentQuestion("a1_u2_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Complete before an article + noun: « ___ une excellente idée ! »", null, listOf("C'est", "Elle est", "Il est", "Ils sont"), 0, "Article + noun (une excellente idée) takes C'est."),
                        AssessmentQuestion("a1_u2_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the bio:", "Nous sommes collègues et nous avons besoin d'un café.", listOf("We are colleagues and we need a coffee.", "They are friends from Lyon.", "We want to leave early.", "You are my teacher."), 0, "Nous sommes + nous avons besoin de."),
                        AssessmentQuestion("a1_u2_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Feminine form of « il est italien »:", null, listOf("Elle est italienne.", "Elle est italien.", "Elle est italiene.", "Elle est italiennes."), 0, "-ien doubles the n + e → italienne.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l2",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Regular -ER Verbs & Negation",
                    subtitle = "Parler, habiter, aimer & the ne...pas sandwich",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je parle français, tu parles anglais, il parle espagnol.", "I speak French, you speak English, he speaks Spanish.", "/ʒə paʁl/", "Drop -ER and add -e, -es, -e, -ons, -ez, -ent."),
                        StudyCard("Nous travaillons ensemble ; vous habitez à Paris ?", "We work together; do you live in Paris?", "/nu tʁa.va.jɔ̃/", "je/tu/il/ils all sound identical! Only -ons and -ez change pronunciation."),
                        StudyCard("Ils mangent au bistro ; nous mangeons à midi.", "They eat at the bistro; we eat at noon.", "/nu mɑ̃.ʒɔ̃/", "Keep the soft /ʒ/ in nous -ons for -GER verbs: mangeons, voyageons."),
                        StudyCard("Nous commençons le cours à neuf heures.", "We start class at 9 o'clock.", "/nu kɔ.mɑ̃.sɔ̃/", "-CER verbs take a cedilla in nous: commençons."),
                        StudyCard("Je ne travaille pas le dimanche.", "I don't work on Sundays.", "/ʒə nə tʁa.vaj pa/", "Negation wraps the conjugated verb: ne + [verb] + pas."),
                        StudyCard("Je n'aime pas le bruit ; je n'habite pas loin.", "I don't like noise; I don't live far.", "/ʒə nɛm pa/", "ne becomes n' before a vowel or mute h."),
                        StudyCard("Tu regardes la télé ? — Non, je préfère lire.", "Are you watching TV? — No, I prefer reading.", "/ʒə pʁe.fɛʁ/", "Aimer/adorer/détester/préférer + infinitive expresses likes."),
                        StudyCard("Elle écoute de la musique et cherche un stage.", "She listens to music and looks for an internship.", "/ɛl e.kut/", "Écouter ('listen to') and chercher ('look for') need NO preposition!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l2_q1", QuestionKind.FILL_BLANK, "Conjugate parler: « Ils ___ trois langues couramment. »", null, listOf("parlent", "parles", "parlons", "parlez"), 0, "Ils/elles take -ent (silent aloud!)."),
                        AssessmentQuestion("a1_u2_l2_q2", QuestionKind.FILL_BLANK, "Spell 'we eat' keeping the soft g sound: « Nous ___ ensemble. »", null, listOf("mangeons", "mangons", "mangeont", "mangions"), 0, "-GER verbs keep an extra e before -ons: mangeons."),
                        AssessmentQuestion("a1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen carefully to the negative:", "Je n'habite pas dans le centre-ville.", listOf("I do not live downtown.", "I live near the train station.", "I work downtown every morning.", "I don't like downtown restaurants."), 0, "ne + habiter → n'habite pas."),
                        AssessmentQuestion("a1_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which negative sentence has the right French word order?", null, listOf("Elle n'écoute pas la radio.", "Elle écoute ne pas la radio.", "Elle pas n'écoute la radio.", "Elle ne écoute pas la radio."), 0, "ne elides to n' before a vowel and wraps the verb."),
                        AssessmentQuestion("a1_u2_l2_q5", QuestionKind.FILL_BLANK, "Watch the verb meaning 'to look for': « Je ___ mes clés. »", null, listOf("cherche", "cherche pour", "regarde à", "écoute de"), 0, "Chercher already includes 'for'—no extra pour!"),
                        AssessmentQuestion("a1_u2_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Which -ER verb forms are pronounced differently from 'je parle'?", null, listOf("nous parlons & vous parlez", "tu parles & ils parlent", "il parle & elles parlent", "None—all 6 sound identical"), 0, "Je, tu, il, ils all share the same stem pronunciation."),
                        AssessmentQuestion("a1_u2_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to Clara:", "Nous commençons le projet lundi et j'adore travailler en équipe.", listOf("We start the project Monday and I love working in a team.", "I hate Monday mornings at the office.", "She finished the project Friday.", "They don't work on Mondays."), 0, "Commençons = we begin; travailler en équipe = teamwork."),
                        AssessmentQuestion("a1_u2_l2_q8", QuestionKind.FILL_BLANK, "Complete the 'nous' form of commencer: « Nous ___ à huit heures. »", null, listOf("commençons", "commencons", "commençent", "commences"), 0, "-CER verbs add ç before -ons.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l3",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Aller & Prepositions (à / au / à la / chez)",
                    subtitle = "Going places, contractions & visiting people",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je vais, tu vas, il va, nous allons, vous allez, ils vont.", "Full conjugation of ALLER (to go).", "/ʒə vɛ nu.z‿a.lɔ̃/", "Aller is irregular despite ending in -er; notice nous allons (/z/ liaison)."),
                        StudyCard("Je vais au cinéma, au supermarché, au parc.", "I'm going to the cinema, supermarket, park.", "/o si.ne.ma/", "Contraction rule: à + le ALWAYS fuses into au!"),
                        StudyCard("Tu vas à la boulangerie, à la gare, à la poste.", "You're going to the bakery, station, post office.", "/a la bu.lɑ̃.ʒʁi/", "Feminine singular nouns stay à la (no contraction)."),
                        StudyCard("Il va à l'école, à l'hôpital, à l'université.", "He goes to school, the hospital, university.", "/a le.kɔl/", "Before vowels or mute h, use à l' regardless of gender."),
                        StudyCard("Nous allons aux toilettes / aux États-Unis.", "We're going to the restrooms / to the United States.", "/o twa.lɛt/", "Contraction rule: à + les ALWAYS fuses into aux!"),
                        StudyCard("Ce soir, je vais chez Pierre / chez le médecin.", "Tonight I'm going to Pierre's / to the doctor's.", "/ʃe pjɛʁ/", "Use CHEZ + person, profession, or pronoun (chez moi = at my place)."),
                        StudyCard("Je viens de la gare ; il revient du bureau.", "I come from the station; he comes back from the office.", "/dy by.ʁo/", "Contraction rule: de + le → du; de + les → des."),
                        StudyCard("Comment vas-tu ? — Ça va très bien, merci !", "How are you doing? — Very well, thanks!", "/kɔ.mɑ̃ va ty/", "Aller is also used for health/how you are doing.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l3_q1", QuestionKind.FILL_BLANK, "Contract 'à + le': « Dimanche, nous allons ___ musée. » (m.)", null, listOf("au", "à le", "à la", "aux"), 0, "à + le fuses obligatorily into au."),
                        AssessmentQuestion("a1_u2_l3_q2", QuestionKind.FILL_BLANK, "Going to someone's house or office: « Je vais ___ mon ami Paul. »", null, listOf("chez", "au", "à", "dans"), 0, "Chez + person = to/at someone's home or workplace."),
                        AssessmentQuestion("a1_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to where Marie is going:", "Cet après-midi, je vais à la pharmacie puis à l'aéroport.", listOf("To the pharmacy and then to the airport.", "To the bakery and the park.", "To her doctor's office and home.", "To the bank and the train station."), 0, "À la pharmacie + à l'aéroport."),
                        AssessmentQuestion("a1_u2_l3_q4", QuestionKind.FILL_BLANK, "Conjugate aller: « Mes cousins ___ au Québec cet été. »", null, listOf("vont", "allent", "allez", "va"), 0, "Ils/elles → ils vont."),
                        AssessmentQuestion("a1_u2_l3_q5", QuestionKind.FILL_BLANK, "Contract 'à + les': « Ce train va ___ Pays-Bas. » (pl.)", null, listOf("aux", "à les", "au", "en"), 0, "à + les always becomes aux."),
                        AssessmentQuestion("a1_u2_l3_q6", QuestionKind.FILL_BLANK, "Contract 'de + le': « Il sort ___ cinéma à 22h. » (m.)", null, listOf("du", "de le", "des", "au"), 0, "de + le always becomes du."),
                        AssessmentQuestion("a1_u2_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Tom's weekend:", "Samedi, nous allons chez nos grands-parents à la campagne.", listOf("Going to their grandparents' house in the countryside.", "Visiting a museum downtown.", "Staying at home alone.", "Flying abroad."), 0, "Chez nos grands-parents = at our grandparents' place."),
                        AssessmentQuestion("a1_u2_l3_q8", QuestionKind.MULTIPLE_CHOICE, "How do you say 'at my place / at home' naturally?", null, listOf("chez moi", "à ma maison de", "dans mon moi", "au moi"), 0, "Chez moi / chez toi / chez nous.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l4",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Family, Possessives & Professions",
                    subtitle = "mon/ma/mes, ton/ta/tes, son/sa/ses, notre/votre",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Mon père, ma mère et mes grands-parents.", "My father, my mother, and my grandparents.", "/mɔ̃ pɛʁ ma mɛʁ/", "Possessives agree with the OBJECT possessed, NOT the owner!"),
                        StudyCard("Son frère et sa sœur habitent à Lyon.", "His/her brother and his/her sister live in Lyon.", "/sɔ̃ fʁɛʁ e sa sœʁ/", "Son frère can mean HIS brother OR HER brother—gender matches 'frère'."),
                        StudyCard("Mon amie Sophie / son histoire est géniale !", "My (female) friend Sophie / her story is awesome!", "/mɔ̃.n‿a.mi/", "Phonetic trap: use mon/ton/son before a feminine noun starting with a vowel/mute h!"),
                        StudyCard("Notre fille, votre fils, leur oncle / leurs enfants.", "Our daughter, your son, their uncle / their children.", "/nɔtʁ vɔtʁ lœʁ/", "Plural possessives: nos, vos, leurs."),
                        StudyCard("Un serveur / une serveuse ; un acteur / une actrice.", "Waiter/waitress; actor/actress.", "/sɛʁ.vœʁ sɛʁ.vøz/", "Many professions follow -eur → -euse or -teur → -trice."),
                        StudyCard("Un informaticien / une informaticienne ; un boulanger / une boulangère.", "IT specialist; baker.", "/ɛ̃.fɔʁ.ma.ti.sjɛ̃/", "-ien → -ienne; -er → -ère."),
                        StudyCard("Un(e) journaliste, un(e) architecte, un(e) médecin.", "Journalist, architect, doctor.", "/ʒuʁ.na.list/", "Nouns ending in -e stay identical for men and women; only the article changes."),
                        StudyCard("Voici ma famille : je suis fils unique / fille unique.", "Here is my family: I'm an only child.", "/fis y.nik/", "Note: 'fils' (son) pronounces the final -s (/fis/).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l4_q1", QuestionKind.FILL_BLANK, "Possessive trap before vowel: « Voici ___ amie Julie. » (feminine noun starting with a)", null, listOf("mon", "ma", "mes", "moi"), 0, "Before any singular noun starting with a vowel/mute h, use mon/ton/son!"),
                        AssessmentQuestion("a1_u2_l4_q2", QuestionKind.MULTIPLE_CHOICE, "Sophie is talking about her brother. How does she say 'her brother'?", null, listOf("son frère", "sa frère", "ses frère", "mon frère"), 0, "Frère is masculine, so it takes son regardless of Sophie's gender."),
                        AssessmentQuestion("a1_u2_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to Marc:", "Ma sœur est informaticienne et mon père est boulanger.", listOf("My sister is an IT specialist and my dad is a baker.", "My brother works at a bank.", "My mother is a journalist.", "My parents are retired."), 0, "Informaticienne = female IT engineer; boulanger = baker."),
                        AssessmentQuestion("a1_u2_l4_q4", QuestionKind.FILL_BLANK, "Complete plural possessive: « Les élèves ouvrent ___ cahiers. »", null, listOf("leurs", "leur", "ses", "nos"), 0, "Multiple owners + multiple notebooks → leurs."),
                        AssessmentQuestion("a1_u2_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Feminine form of « un directeur » (director):", null, listOf("une directrice", "une directeuse", "une directe", "une directeur"), 0, "-teur becomes -trice (directrice, actrice)."),
                        AssessmentQuestion("a1_u2_l4_q6", QuestionKind.FILL_BLANK, "Complete: « Vous avez ___ passeports, s'il vous plaît ? »", null, listOf("vos", "votre", "tes", "nos"), 0, "Passeports is plural → vos."),
                        AssessmentQuestion("a1_u2_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the family description:", "Notre grand-mère a quatre-vingt-deux ans et habite chez nous.", listOf("Our grandmother is 82 and lives with us.", "My aunt is 72 and lives alone.", "Their grandfather is retired.", "Your sister is visiting us."), 0, "Notre grand-mère = our grandmother."),
                        AssessmentQuestion("a1_u2_l4_q8", QuestionKind.MULTIPLE_CHOICE, "How is « fils » (son) pronounced aloud?", null, listOf("/fis/ (with a clear final s)", "/fil/ (like thread)", "/fi/ (silent s)", "/fiʃ/"), 0, "Fils keeps its final s (/fis/), unlike petit.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u2_l5",
                    unitId = "a1_u2",
                    cefr = CefrLevel.A1,
                    orderInUnit = 5,
                    title = "Countries, Languages & Calendar",
                    subtitle = "Inspire 1 Countries (en/au/aux), days, months & birthdays",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("J'habite en France, en Belgique, en Suisse, en Italie.", "I live in France, Belgium, Switzerland, Italy.", "/ɑ̃ fʁɑ̃s/", "Rule: Feminine countries (usually ending in -e) and vowel-initial countries take EN."),
                        StudyCard("Il travaille au Canada, au Japon, au Maroc, au Sénégal.", "He works in Canada, Japan, Morocco, Senegal.", "/o ka.na.da/", "Rule: Masculine consonant-initial countries take AU (exception: au Mexique, au Cambodge)."),
                        StudyCard("Nous allons aux États-Unis / aux Pays-Bas.", "We are going to the USA / to the Netherlands.", "/o.z‿e.ta.z‿y.ni/", "Rule: Plural countries take AUX."),
                        StudyCard("Je viens du Brésil / de France / d'Espagne.", "I come from Brazil / France / Spain.", "/dy bʁe.zil/", "From: du (masc.), de (fem.), d' (vowel), des (plural)."),
                        StudyCard("Lundi, mardi, mercredi, jeudi, vendredi, samedi, dimanche.", "Monday through Sunday.", "/lœ̃.di maʁ.di/", "Days and months are lowercase in French! 'Le lundi' = every Monday."),
                        StudyCard("Janvier, février, mars, avril, mai, juin, juillet, août, septembre, octobre, novembre, décembre.", "All 12 months of the year.", "/ʒɑ̃.vje/", "Say 'en' before a month: Je pars en août."),
                        StudyCard("Quelle est la date d'aujourd'hui ? — C'est le quinze mai.", "What's today's date? — It's May 15th.", "/sɛ lə kɛ̃z mɛ/", "Use cardinal numbers (le 2, le 15) EXCEPT for the 1st: le 1er (premier) avril!"),
                        StudyCard("Mon anniversaire est le trois octobre.", "My birthday is October 3rd.", "/mɔ̃.n‿a.ni.vɛʁ.sɛʁ/", "Or: Je suis né(e) le 3 octobre.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u2_l5_q1", QuestionKind.FILL_BLANK, "Country rule: « Elle habite ___ Allemagne depuis un an. » (fem. / vowel)", null, listOf("en", "au", "aux", "dans"), 0, "Feminine or vowel-starting countries take en."),
                        AssessmentQuestion("a1_u2_l5_q2", QuestionKind.FILL_BLANK, "Country rule: « Mon oncle travaille ___ Japon. » (masc.)", null, listOf("au", "en", "aux", "à"), 0, "Masculine countries (not starting with a vowel) take au."),
                        AssessmentQuestion("a1_u2_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen for the date:", "La réunion est prévue le premier février à neuf heures.", listOf("The meeting is scheduled on February 1st at 9 AM.", "On February 10th at 8 AM.", "On January 1st at noon.", "Every Friday in February."), 0, "Le premier février = February 1st."),
                        AssessmentQuestion("a1_u2_l5_q4", QuestionKind.MULTIPLE_CHOICE, "Difference between « lundi » and « le lundi »:", null, listOf("lundi = this Monday; le lundi = every Monday", "Both mean yesterday", "le lundi = next month", "lundi must be capitalized"), 0, "Adding 'le' before a weekday means habitual/every week."),
                        AssessmentQuestion("a1_u2_l5_q5", QuestionKind.FILL_BLANK, "Express 'I come from Spain': « Je viens ___ Espagne. »", null, listOf("d'", "du", "des", "au"), 0, "Feminine/vowel country uses de / d' after venir."),
                        AssessmentQuestion("a1_u2_l5_q6", QuestionKind.MULTIPLE_CHOICE, "How do you write 'July 14th' naturally in French?", null, listOf("le 14 juillet", "le 14 Juillet", "en 14 juillet", "le 14e de juillet"), 0, "Use le + number + lowercase month (except le 1er)."),
                        AssessmentQuestion("a1_u2_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the traveler:", "Je viens du Brésil mais j'étudie aux États-Unis en septembre.", listOf("From Brazil, studying in the USA in September.", "From France, moving to Japan in August.", "From Canada, visiting Morocco.", "From Belgium, working in Spain."), 0, "du Brésil = from Brazil; aux États-Unis = in/to the US."),
                        AssessmentQuestion("a1_u2_l5_q8", QuestionKind.MULTIPLE_CHOICE, "How do you say 'in spring' vs 'in summer'?", null, listOf("au printemps / en été", "en printemps / au été", "à printemps / à été", "dans printemps / dans été"), 0, "Printemps takes au; été/automne/hiver take en.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u2_rev_1", QuestionKind.FILL_BLANK, "Age check: « Quel âge ___ -tu ? — J'___ vingt-deux ans. »", null, listOf("as / ai", "es / suis", "a / est", "avez / suis"), 0, "Always use avoir for age."),
                AssessmentQuestion("a1_u2_rev_2", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free negative sentence:", null, listOf("Nous n'habitons pas à Marseille.", "Nous ne habitons pas à Marseille.", "Nous habitons ne pas à Marseille.", "Nous pas habitons à Marseille."), 0, "Elision turns ne into n' before mute h."),
                AssessmentQuestion("a1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Mes parents vont au Canada chez ma tante en juillet.", listOf("My parents are going to Canada to my aunt's in July.", "My friends live in Belgium.", "My uncle works in Japan.", "Our children go to school in France."), 0, "Au Canada + chez ma tante + en juillet."),
                AssessmentQuestion("a1_u2_rev_4", QuestionKind.FILL_BLANK, "Before vowel feminine noun: « ___ école est près d'ici. » (my school)", null, listOf("Mon", "Ma", "Mes", "Moi"), 0, "École is feminine starting with é → Mon école."),
                AssessmentQuestion("a1_u2_rev_5", QuestionKind.FILL_BLANK, "Contract preposition: « Je vais ___ pharmacie puis ___ parc. »", null, listOf("à la / au", "au / à la", "en / au", "à / à le"), 0, "Pharmacie (f.) → à la; parc (m.) → au."),
                AssessmentQuestion("a1_u2_rev_6", QuestionKind.MULTIPLE_CHOICE, "Spell 'we travel' keeping soft g:", null, listOf("nous voyageons", "nous voyagons", "nous voyageons-t", "nous voyagions"), 0, "-ger verbs keep e before -ons."),
                AssessmentQuestion("a1_u2_rev_7", QuestionKind.FILL_BLANK, "Complete the date: « Aujourd'hui, c'est le ___ mai. » (1st)", null, listOf("premier", "un", "unème", "première"), 0, "Only the 1st uses premier: le 1er mai."),
                AssessmentQuestion("a1_u2_rev_8", QuestionKind.MULTIPLE_CHOICE, "Translate 'I'm thirsty and I'm an engineer':", null, listOf("J'ai soif et je suis ingénieur.", "Je suis soif et j'ai ingénieur.", "J'ai soif et je suis un ingénieur.", "Je suis soif et je suis ingénieur."), 0, "Avoir soif + être + job without article.")
            )
        ),

        CurriculumUnit(
            id = "a1_u3",
            cefr = CefrLevel.A1,
            orderInLevel = 3,
            title = "Unit 3 • Daily Life, Food & Directions (NCLC 2)",
            description = "Tell 12h/24h time, master partitive food articles, navigate French cities, describe apartments & talk weather/hobbies.",
            trophyTitle = "Flâneur de la Seine Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u3_l1",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Telling Time & Schedules (12h vs 24h)",
                    subtitle = "Quelle heure est-il ? et quart, et demie, moins le quart",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Quelle heure est-il ? — Il est neuf heures pile.", "What time is it? — It's 9 o'clock sharp.", "/kɛl œʁ ɛ.t‿il/", "Heure is always plural from 2:00 onward (deux heures)."),
                        StudyCard("Il est dix heures et quart / dix heures et demie.", "It is 10:15 / 10:30.", "/di.z‿œʁ e kaʁ/", "Quarter past = et quart; half past = et demie."),
                        StudyCard("Il est onze heures moins le quart / moins dix.", "It is 10:45 (11 minus quarter) / 10:50.", "/mwɛ̃ lə kaʁ/", "Subtract minutes from the upcoming hour with moins."),
                        StudyCard("Il est midi (12:00) ; il est minuit (00:00).", "It is noon; it is midnight.", "/mi.di mi.nɥi/", "Use midi and minuit—never say *douze heures* in casual speech!"),
                        StudyCard("À quatorze heures trente (24h clock) = deux heures et demie.", "At 14:30 = 2:30 PM.", "/ka.tɔʁz œʁ tʁɑ̃t/", "Transit, medical & official schedules in France use the 24-hour clock."),
                        StudyCard("Le magasin ouvre à 9h et ferme à 19h.", "The shop opens at 9 AM and closes at 7 PM.", "/uvʁ e fɛʁm/", "Opening hours (horaires d'ouverture) appear on every TEF Reading notice!"),
                        StudyCard("De huit heures à midi, du lundi au vendredi.", "From 8 AM to noon, Monday to Friday.", "/də ɥi.t‿œʁ a mi.di/", "Pair de... à... for time ranges; du... au... for days."),
                        StudyCard("Je suis à l'heure / en avance / en retard.", "I am on time / early / late.", "/a lœʁ ɑ̃ ʁə.taʁ/", "Key expressions for work and appointments.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l1_q1", QuestionKind.MULTIPLE_CHOICE, "How do you say 15:30 on a train schedule vs casually?", null, listOf("quinze heures trente / trois heures et demie", "trois heures trente / quinze heures quart", "quinze heures et demie / midi trente", "trois heures moins le quart"), 0, "24h format reads full numbers (quinze heures trente); 12h uses et demie."),
                        AssessmentQuestion("a1_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "What time is « Il est huit heures moins le quart »?", null, listOf("7:45", "8:15", "8:45", "7:15"), 0, "8 hours minus a quarter = 7:45."),
                        AssessmentQuestion("a1_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the museum announcement:", "Le musée ouvre à neuf heures trente et ferme à dix-huit heures.", listOf("Opens 9:30 AM, closes 6:00 PM.", "Opens 9:00 AM, closes 7:00 PM.", "Opens 10:30 AM, closes 8:00 PM.", "Closed all day today."), 0, "Dix-huit heures (18h) = 6:00 PM."),
                        AssessmentQuestion("a1_u3_l1_q4", QuestionKind.FILL_BLANK, "Ask politely what time a train leaves: « À ___ part le train ? »", null, listOf("quelle heure", "quel heure", "quelles heures", "combien heure"), 0, "Heure is feminine singular → quelle heure."),
                        AssessmentQuestion("a1_u3_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Translate 'I'm 10 minutes late':", null, listOf("J'ai dix minutes de retard / Je suis en retard.", "Je suis dix minutes retard.", "J'ai en retard.", "Je suis tard de dix."), 0, "Être en retard = to be late; avoir X minutes de retard."),
                        AssessmentQuestion("a1_u3_l1_q6", QuestionKind.FILL_BLANK, "Complete noon/midnight: « Nous déjeunons à ___ . » (12:00 PM)", null, listOf("midi", "minuit", "douze heures", "un heure"), 0, "Midi = noon; minuit = midnight."),
                        AssessmentQuestion("a1_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to Sam:", "Tu arrives à l'heure ? Moi je suis déjà en avance devant le cinéma.", listOf("He is already early outside the cinema.", "He is stuck in traffic and late.", "The film starts at midnight.", "He lost his ticket."), 0, "En avance = early; devant = in front of."),
                        AssessmentQuestion("a1_u3_l1_q8", QuestionKind.FILL_BLANK, "Complete hours: « La banque est ouverte ___ lundi ___ samedi. »", null, listOf("du / au", "de / à", "en / en", "le / le"), 0, "Masculine weekday names contract: du lundi au samedi.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l2",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Markets, Meals & Partitives",
                    subtitle = "du, de la, de l', des vs negative 'pas de'",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je mange du pain, du fromage et du poulet.", "I eat (some) bread, cheese, and chicken.", "/dy pɛ̃ dy fʁɔ.maʒ/", "Partitive articles mean an unspecified quantity of an uncountable noun: du (m.)."),
                        StudyCard("Elle boit de la soupe, de la confiture, de l'eau.", "She drinks/has soup, jam, water.", "/də la sup də lo/", "Use de la (feminine) and de l' (vowel/mute h)."),
                        StudyCard("Nous achetons des légumes, des pommes et des œufs.", "We buy vegetables, apples, and eggs.", "/de le.ɡym de.z‿ø/", "Plural countable food items take des."),
                        StudyCard("Je ne mange pas de viande ; il ne boit plus de soda.", "I don't eat meat; he no longer drinks soda.", "/pa də vjɑ̃d/", "CRITICAL NEGATION RULE: du/de la/de l'/des ALL collapse to DE (or d') after negation!"),
                        StudyCard("J'aime le fromage, mais je mange du fromage le matin.", "I love cheese (in general), and I eat some cheese in the morning.", "/ʒɛm lə fʁɔ.maʒ/", "Use le/la/les after preference verbs (aimer/détester); use du/de la when consuming."),
                        StudyCard("Un kilo de tomates, une tranche de jambon, beaucoup de fruit.", "A kilo of tomatoes, a slice of ham, lots of fruit.", "/bo.ku də/", "After quantities (beaucoup, un peu, un kilo, une bouteille), use plain DE (no du/des!)."),
                        StudyCard("Au petit-déjeuner, au déjeuner, au dîner.", "At breakfast, at lunch, at dinner.", "/o pə.ti de.ʒœ.ne/", "Note: In Quebec/Belgium/Switzerland, breakfast = déjeuner, lunch = dîner, dinner = souper!"),
                        StudyCard("Je suis allergique aux noix ; je suis végétarien(ne).", "I am allergic to nuts; I am vegetarian.", "/a.lɛʁ.ʒik o nwa/", "Essential dietary expressions for restaurants and cafés.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l2_q1", QuestionKind.FILL_BLANK, "Negative partitive: « Je ne bois pas ___ café le soir. »", null, listOf("de", "du", "des", "de la"), 0, "After pas/jamais/plus, du/de la/des collapse to plain de (or d')."),
                        AssessmentQuestion("a1_u3_l2_q2", QuestionKind.FILL_BLANK, "Uncountable masculine noun: « Tu prends ___ beurre sur ta tartine ? »", null, listOf("du", "de la", "des", "un"), 0, "Beurre is masculine → du beurre."),
                        AssessmentQuestion("a1_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the market shopper:", "Je voudrais un kilo de fraises et une bouteille d'eau minérale.", listOf("1 kg of strawberries and a bottle of mineral water.", "2 kilos of apples and orange juice.", "Fresh bread and butter.", "Soup and cheese."), 0, "Un kilo de fraises + une bouteille d'eau."),
                        AssessmentQuestion("a1_u3_l2_q4", QuestionKind.FILL_BLANK, "Contrast general preference vs eating some: « J'adore ___ chocolat ! »", null, listOf("le", "du", "de", "des"), 0, "Aimer/adorer/préférer always take definite articles (le/la/les)."),
                        AssessmentQuestion("a1_u3_l2_q5", QuestionKind.FILL_BLANK, "Quantity expression rule: « Il boit beaucoup ___ eau après le sport. »", null, listOf("d'", "de l'", "de la", "du"), 0, "Beaucoup de/d' drops the article completely."),
                        AssessmentQuestion("a1_u3_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Pronunciation check: how does « des œufs » differ from « un œuf »?", null, listOf("un œuf pronounces the f (/œf/); des œufs keeps f silent (/ø/)", "Both pronounce the f identically", "Both silence the f", "Œufs is feminine"), 0, "Classic French quirk: un œuf (/œf/) vs des œufs (/de.z‿ø/)!"),
                        AssessmentQuestion("a1_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the dietary note:", "Excusez-moi, je ne mange pas de poisson mais j'aime les légumes.", listOf("Does not eat fish, likes vegetables.", "Allergic to vegetables, loves fish.", "Never eats breakfast.", "Wants grilled fish and salad."), 0, "Ne...pas de poisson + j'aime les légumes."),
                        AssessmentQuestion("a1_u3_l2_q8", QuestionKind.FILL_BLANK, "Feminine uncountable drink: « Elle prend ___ limonade fraîche. »", null, listOf("de la", "du", "de", "des"), 0, "Limonade is feminine → de la limonade.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l3",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "City Directions & Prepositions",
                    subtitle = "Tout droit, à gauche/droite, en face de, près de",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Pardon, où est la station de métro la plus proche ?", "Excuse me, where is the nearest metro station?", "/u ɛ la sta.sjɔ̃/", "Also natural: Pour aller à la gare, s'il vous plaît ?"),
                        StudyCard("Allez tout droit, puis tournez à droite au feu.", "Go straight ahead, then turn right at the traffic light.", "/a.le tu dʁwa/", "À gauche = left; à droite = right; tout droit = straight."),
                        StudyCard("Traversez le pont et prenez la deuxième rue à gauche.", "Cross the bridge and take the second street on the left.", "/tʁa.vɛʁ.se lə pɔ̃/", "Ordinals: première (1st), deuxième (2nd), troisième (3rd)."),
                        StudyCard("La poste est en face de la mairie, à côté de la banque.", "The post office is across from city hall, next to the bank.", "/ɑ̃ fas də/", "En face de = across from; à côté de = next to."),
                        StudyCard("C'est entre le cinéma et le restaurant, derrière le parc.", "It's between the cinema and the restaurant, behind the park.", "/ɑ̃tʁ ... dɛ.ʁjɛʁ/", "Entre = between (no 'de'!); devant = in front of; derrière = behind."),
                        StudyCard("C'est près d'ici (à 5 min à pied) ou loin ?", "Is it nearby (5 min on foot) or far?", "/pʁɛ di.si/", "Remember contraction: près du parc, loin de la gare!"),
                        StudyCard("Au rond-point, continuez jusqu'au carrefour.", "At the roundabout, continue until the intersection.", "/o ʁɔ̃ pwɛ̃/", "Jusqu'à / jusqu'au = as far as / up to."),
                        StudyCard("À pied, à vélo, en métro, en bus, en voiture.", "On foot, by bike, by metro, by bus, by car.", "/a pje ɑ̃ me.tʁo/", "Transport rule: À for open/feet (à pied, à vélo); EN for enclosed vehicles (en train, en voiture).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l3_q1", QuestionKind.LISTENING_CHOICE, "Follow the directions:", "Allez tout droit sur cent mètres, puis tournez à gauche après la banque.", listOf("Go straight 100m, then turn left after the bank.", "Turn right before the bank.", "Cross the bridge to the pharmacy.", "Take the metro two stops."), 0, "Tout droit + tournez à gauche après la banque."),
                        AssessmentQuestion("a1_u3_l3_q2", QuestionKind.FILL_BLANK, "Contract 'à côté de + le': « Le café est à côté ___ théâtre. » (m.)", null, listOf("du", "de", "au", "des"), 0, "de + le contracts to du → à côté du théâtre."),
                        AssessmentQuestion("a1_u3_l3_q3", QuestionKind.MULTIPLE_CHOICE, "What is the opposite of « en face de » (across from)?", null, listOf("derrière (behind) / loin de (far)", "à gauche", "entre", "tout droit"), 0, "En face de = facing/across from; derrière = behind."),
                        AssessmentQuestion("a1_u3_l3_q4", QuestionKind.FILL_BLANK, "Transport preposition: « Je vais au travail ___ vélo et parfois ___ métro. »", null, listOf("à / en", "en / à", "par / par", "sur / dans"), 0, "À vélo / à pied vs en métro / en bus / en voiture."),
                        AssessmentQuestion("a1_u3_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Which preposition does NOT take 'de' after it?", null, listOf("entre (le parc et la gare)", "en face (de)", "près (de)", "à côté (de)"), 0, "Entre X et Y uses no 'de'."),
                        AssessmentQuestion("a1_u3_l3_q6", QuestionKind.FILL_BLANK, "Complete: « La boulangerie est ___ deux minutes à pied. »", null, listOf("à", "en", "de", "dans"), 0, "Distance/location away: C'est à 5 minutes à pied."),
                        AssessmentQuestion("a1_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the passerby:", "Excusez-moi, pour aller à l'hôtel de ville ? — Traversez la place, c'est juste devant vous.", listOf("Cross the square; it's right in front of you.", "Take the second street on your right.", "It's too far to walk.", "City hall is closed today."), 0, "Hôtel de ville = city hall; devant vous = in front of you."),
                        AssessmentQuestion("a1_u3_l3_q8", QuestionKind.MULTIPLE_CHOICE, "What does « le carrefour » mean?", null, listOf("Intersection / crossroads", "Traffic light", "Subway exit", "Pedestrian sidewalk"), 0, "Carrefour = crossroads; feu = traffic light; trottoir = sidewalk.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l4",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Home, Rooms & Furniture (Il y a)",
                    subtitle = "Inspire 1 Logement: pieces, floors, il y a / il n'y a pas de",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Dans mon appartement, il y a un salon, une cuisine et deux chambres.", "In my apartment, there is a living room, a kitchen, and two bedrooms.", "/il j‿a/", "Il y a = 'there is' AND 'there are'—never make it plural!"),
                        StudyCard("Il n'y a pas de balcon, mais il y a une belle terrasse.", "There isn't a balcony, but there is a nice terrace.", "/il nja pa də/", "Negate 'il y a' cleanly: Il n'y a pas de/d' + noun."),
                        StudyCard("La salle de bains est au deuxième étage ; les toilettes sont au rez-de-chaussée.", "The bathroom is on the 2nd floor; restrooms are on the ground floor.", "/o ʁe də ʃo.se/", "French 'rez-de-chaussée' = US 1st floor; French '1er étage' = US 2nd floor!"),
                        StudyCard("Mon bureau est lumineux, calme et spacieux.", "My home office is bright, quiet, and spacious.", "/ly.mi.nø kalm/", "Core adjectives for describing apartments in Inspire 1 & TEF."),
                        StudyCard("Sur le bureau, il y a un ordinateur ; sous la table, un tapis.", "On the desk, there's a computer; under the table, a rug.", "/syʁ ... su/", "Spatial basics: sur (on), sous (under), dans (in), contre (against)."),
                        StudyCard("Je range mes livres dans l'armoire et mes clés dans le tiroir.", "I put away my books in the wardrobe and keys in the drawer.", "/laʁ.mwaʁ/", "Furniture: le lit (bed), le canapé (sofa), la chaise (chair), la table."),
                        StudyCard("J'habite en colocation avec deux étudiants.", "I live in a shared apartment with two students.", "/ɑ̃ kɔ.lɔ.ka.sjɔ̃/", "La colocation ('la coloc') is super common among university students in France."),
                        StudyCard("Nous avons emménagé dans un quartier animé.", "We moved into a lively neighborhood.", "/œ̃ kaʁ.tje a.ni.me/", "Un quartier = neighborhood; animé = lively vs calme = quiet.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l4_q1", QuestionKind.FILL_BLANK, "Negate 'il y a': « Dans ce studio, ___ de lave-linge. »", null, listOf("il n'y a pas", "il n'est pas", "il n'y ont pas", "il y a pas ne"), 0, "Il n'y a pas de = there is no / there aren't any."),
                        AssessmentQuestion("a1_u3_l4_q2", QuestionKind.MULTIPLE_CHOICE, "In France, if the elevator button reads 'RC' (rez-de-chaussée), you are on:", null, listOf("The ground / street floor", "The top penthouse", "The basement garage", "The 2nd floor up"), 0, "Rez-de-chaussée = ground floor; 1er étage is one flight up."),
                        AssessmentQuestion("a1_u3_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the room description:", "Mon appartement est au troisième étage, il est très lumineux et il y a un grand salon.", listOf("On the 3rd floor, very bright, with a big living room.", "On the ground floor with no windows.", "A shared kitchen with no sofa.", "An office with two bathrooms."), 0, "Lumineux = bright; un salon = living room."),
                        AssessmentQuestion("a1_u3_l4_q4", QuestionKind.MULTIPLE_CHOICE, "What does « une colocation » mean?", null, listOf("Shared apartment with roommates", "Vacation hotel", "Country cottage", "Real estate agency"), 0, "Colocation = flatshare / living with roommates."),
                        AssessmentQuestion("a1_u3_l4_q5", QuestionKind.FILL_BLANK, "Spatial preposition: « Le chat dort ___ le canapé, devant la fenêtre. » (on)", null, listOf("sur", "sous", "entre", "loin"), 0, "Sur = on top of; sous = underneath."),
                        AssessmentQuestion("a1_u3_l4_q6", QuestionKind.MULTIPLE_CHOICE, "How do you say 'There are three bedrooms'?", null, listOf("Il y a trois chambres.", "Ils y ont trois chambres.", "Il y a des trois chambres.", "Là sont trois chambres."), 0, "Il y a stays singular even before plural nouns."),
                        AssessmentQuestion("a1_u3_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Claire:", "Je préfère un quartier calme parce que je travaille souvent chez moi.", listOf("She prefers a quiet neighborhood because she often works from home.", "She wants a lively nightlife district.", "She hates working in an office.", "She is moving to another country."), 0, "Un quartier calme = quiet neighborhood."),
                        AssessmentQuestion("a1_u3_l4_q8", QuestionKind.FILL_BLANK, "Identify the furniture piece you sleep in: « le ___ »", null, listOf("lit", "bureau", "fauteuil", "placard"), 0, "Le lit = bed; le fauteuil = armchair.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u3_l5",
                    unitId = "a1_u3",
                    cefr = CefrLevel.A1,
                    orderInUnit = 5,
                    title = "Weather, Seasons & Hobbies",
                    subtitle = "Quel temps fait-il ? Faire de vs Jouer à",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Quel temps fait-il aujourd'hui ? — Il fait beau / il fait mauvais.", "What's the weather like? — It's nice / bad out.", "/kɛl tɑ̃ fɛ.t‿il/", "Weather uses impersonal IL FAIT + adj (beau, chaud, froid, frais)."),
                        StudyCard("Il pleut, il neige, il y a du vent et des nuages.", "It's raining, it's snowing, it's windy and cloudy.", "/il plø il nɛʒ/", "Pleuvoir → il pleut; neiger → il neige; il y a + noun (du soleil, du vent)."),
                        StudyCard("Au printemps, en été, en automne, en hiver.", "In spring, in summer, in autumn, in winter.", "/o pʁɛ̃.tɑ̃ ɑ̃.n‿e.te/", "Note silent 'm' in automne (/o.tɔn/) and pronounced 'r' in hiver (/i.vɛʁ/)."),
                        StudyCard("Je fais du vélo, de la natation, de l'escalade, du yoga.", "I go cycling, swimming, climbing, do yoga.", "/ʒə fɛ dy ve.lo/", "FAIRE + DE (du, de la, de l', des) is used for most individual sports & activities!"),
                        StudyCard("Je joue au football, au tennis, aux échecs.", "I play soccer, tennis, chess.", "/ʒə ʒu o fut.bɔl/", "JOUER + À (au, à la, aux) for games and team/ball sports!"),
                        StudyCard("Tu joues du piano, de la guitare, du violon.", "You play piano, guitar, violin.", "/dy pja.no/", "CRITICAL CONTRAST: Jouer À = games/sports; Jouer DE = musical instruments!"),
                        StudyCard("Le week-end, j'aime cuisiner, jardiner ou aller au musée.", "On weekends, I enjoy cooking, gardening, or going to museums.", "/kɥi.zi.ne/", "Conjugate aimer/adorer/détester + infinitive verb."),
                        StudyCard("Je fais toujours du sport ; il ne joue jamais aux jeux vidéo.", "I always do sports; he never plays video games.", "/tujur ... ʒamɛ/", "Adverbs like souvent/toujours follow the conjugated verb; ne...jamais wraps it.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u3_l5_q1", QuestionKind.FILL_BLANK, "Instrument vs sport rule: « Ma cousine joue ___ violon depuis six ans. »", null, listOf("du", "au", "à la", "en"), 0, "Musical instruments take jouer DE (du/de la); sports take jouer À!"),
                        AssessmentQuestion("a1_u3_l5_q2", QuestionKind.FILL_BLANK, "Complete with faire: « En hiver, nous faisons ___ ski dans les Alpes. »", null, listOf("du", "au", "le", "en"), 0, "Faire DE + sport → du ski."),
                        AssessmentQuestion("a1_u3_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the weather forecast:", "Demain matin, il pleut sur le nord, mais l'après-midi il y aura du soleil.", listOf("Rain in the north tomorrow morning, sunny in the afternoon.", "Snow all day tomorrow.", "Hot and dry all morning.", "Strong winds tonight."), 0, "Il pleut = it's raining; du soleil = sun."),
                        AssessmentQuestion("a1_u3_l5_q4", QuestionKind.FILL_BLANK, "Complete the game expression: « Le soir, ils jouent ___ cartes. » (pl.)", null, listOf("aux", "des", "au", "de"), 0, "Games take jouer à + plural cartes → aux cartes."),
                        AssessmentQuestion("a1_u3_l5_q5", QuestionKind.MULTIPLE_CHOICE, "How do you say 'It's windy' naturally?", null, listOf("Il y a du vent.", "Il fait vent.", "Il pleut du vent.", "C'est vent."), 0, "Weather nouns (soleil, vent, nuages, orage) use il y a + partitive."),
                        AssessmentQuestion("a1_u3_l5_q6", QuestionKind.FILL_BLANK, "Choose the negative frequency: « Je ___ regarde ___ la télévision. » (never)", null, listOf("ne / jamais", "ne / pas", "jamais / pas", "ne / toujours"), 0, "ne...jamais replaces pas to mean 'never'."),
                        AssessmentQuestion("a1_u3_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to Paul's hobbies:", "Je préfère la natation à la course à pied, et je joue au tennis le samedi.", listOf("He prefers swimming over running, and plays tennis Saturdays.", "He runs every morning and plays piano.", "He hates tennis in summer.", "He swims only on Sundays."), 0, "La natation = swimming; la course à pied = running."),
                        AssessmentQuestion("a1_u3_l5_q8", QuestionKind.MULTIPLE_CHOICE, "How is « automne » pronounced?", null, listOf("/o.tɔn/ (silent m)", "/o.tɔm/", "/o.tyn/", "/o.tɔ.mə/"), 0, "The 'm' in automne is silent.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u3_rev_1", QuestionKind.FILL_BLANK, "Negative food rule: « Non merci, je ne veux pas ___ fromage. »", null, listOf("de", "du", "des", "le"), 0, "Partitives collapse to de in negatives."),
                AssessmentQuestion("a1_u3_rev_2", QuestionKind.MULTIPLE_CHOICE, "What time is « onze heures moins le quart »?", null, listOf("10:45", "11:15", "11:45", "10:15"), 0, "11 minus a quarter = 10:45."),
                AssessmentQuestion("a1_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the city guide:", "Pour la mairie, prenez la première rue à droite, c'est en face du parc.", listOf("Take the first street right; it's across from the park.", "Turn left after the bridge.", "Wait at the bus stop next to the café.", "Go straight two kilometers."), 0, "Première rue à droite + en face du parc."),
                AssessmentQuestion("a1_u3_rev_4", QuestionKind.FILL_BLANK, "Sport vs music: « Elle fait ___ natation et joue ___ guitare. »", null, listOf("de la / de la", "à la / à la", "la / du", "du / à la"), 0, "Faire de la natation + jouer de la guitare."),
                AssessmentQuestion("a1_u3_rev_5", QuestionKind.FILL_BLANK, "Quantity rule: « Il y a beaucoup ___ soleil en été à Nice. »", null, listOf("de", "du", "des", "le"), 0, "Beaucoup de + noun (no partitive)."),
                AssessmentQuestion("a1_u3_rev_6", QuestionKind.MULTIPLE_CHOICE, "How do you say 'It's raining' in French?", null, listOf("Il pleut.", "Il fait pluie.", "C'est pleut.", "Il a pluie."), 0, "Pleuvoir → Il pleut."),
                AssessmentQuestion("a1_u3_rev_7", QuestionKind.FILL_BLANK, "Describe your flat: « Au premier étage, il n'y ___ balcon. »", null, listOf("a pas de", "est pas un", "a pas du", "a ne pas"), 0, "Il n'y a pas de + noun."),
                AssessmentQuestion("a1_u3_rev_8", QuestionKind.MULTIPLE_CHOICE, "Which transport preposition is correct?", null, listOf("en train / à pied", "à train / en pied", "au train / dans pied", "par pied"), 0, "En for vehicles you sit inside; à for pied/vélo/moto.")
            )
        )
    )
}
