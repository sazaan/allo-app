package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * Inspire 1+ Expansion (CEFR A1 Units 4–6): Daily Reflexives, Modals, Clothing & BAGS Adjectives,
 * Shopping & Demonstratives, Futur Proche, Passé Récent, Imperative, Irregular -IR/-RE, Health & A1 Capstone.
 */
object FrenchA1ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a1_u4",
            cefr = CefrLevel.A1,
            orderInLevel = 4,
            title = "Unit 4 • Routines, Modals & Shopping (NCLC 2)",
            description = "Narrate daily reflexive routines, use modal verbs (pouvoir/vouloir/devoir), agree adjectives & shop for clothes.",
            trophyTitle = "Galerie Vivienne Badge",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u4_l1",
                    unitId = "a1_u4",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Daily Routine & Reflexive Verbs",
                    subtitle = "Se réveiller, se lever, se doucher, se coucher",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je me réveille à sept heures et je me lève vite.", "I wake up at 7 AM and get up quickly.", "/ʒə mə ʁe.vɛj/", "Notice se lever adds a grave accent on je/tu/il/ils: je me lève (vs nous nous levons)."),
                        StudyCard("Tu te brosses les dents ; il se rase.", "You brush your teeth; he shaves.", "/ty tə bʁɔs le dɑ̃/", "CRITICAL: Use definite articles (les dents, les mains) instead of 'my/your' with body parts + reflexives!"),
                        StudyCard("Elle se douche, se coiffe et s'habille.", "She showers, combs her hair, and gets dressed.", "/ɛl sa.bij/", "Reflexive pronouns: me (m'), te (t'), se (s'), nous, vous, se (s')."),
                        StudyCard("Nous nous dépêchons pour ne pas rater le bus.", "We hurry so as not to miss the bus.", "/nu nu de.pɛ.ʃɔ̃/", "Yes, 'nous nous' repeats once for subject and once for object—totally normal!"),
                        StudyCard("Vous vous reposez le week-end ?", "Do you rest on the weekend?", "/vu vu ʁə.po.ze/", "Se reposer = to rest; se promener = to take a walk."),
                        StudyCard("Je ne me couche pas tard en semaine.", "I don't go to bed late on weekdays.", "/ʒə nə mə kuʃ pa/", "In negation, 'ne' sits BEFORE the reflexive pronoun: ne me couche pas."),
                        StudyCard("D'abord je prends mon café, ensuite je pars.", "First I have coffee, then I leave.", "/da.bɔʁ ... ɑ̃.sɥit/", "Sequence markers: d'abord, puis, ensuite, enfin."),
                        StudyCard("Elle s'endort vers vingt-trois heures.", "She falls asleep around 11 PM.", "/ɛl sɑ̃.dɔʁ/", "Dormir = to sleep; s'endormir = to fall asleep.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u4_l1_q1", QuestionKind.FILL_BLANK, "Body part rule: « Tous les matins, je me lave ___ mains. » (the/my hands)", null, listOf("les", "mes", "des", "une"), 0, "Reflexive verbs use definite articles (les/le/la) with body parts."),
                        AssessmentQuestion("a1_u4_l1_q2", QuestionKind.FILL_BLANK, "Negate the reflexive cleanly: « Tu ___ tard le dimanche. » (don't wake up)", null, listOf("ne te réveilles pas", "te ne réveilles pas", "ne réveilles pas te", "pas ne te réveilles"), 0, "ne wraps BOTH the reflexive pronoun and verb: ne + te + réveilles + pas."),
                        AssessmentQuestion("a1_u4_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Leo's morning:", "Je me lève à six heures et demie, je me douche et je pars à sept heures.", listOf("Gets up at 6:30, showers, leaves at 7:00.", "Wakes up at 7:30 and skips breakfast.", "Goes to bed at 6:30 PM.", "Works from home on weekdays."), 0, "Se lever = get up; se doucher = shower."),
                        AssessmentQuestion("a1_u4_l1_q4", QuestionKind.FILL_BLANK, "Conjugate se lever for nous: « Nous ___ à huit heures. »", null, listOf("nous levons", "nous lèvons", "se levons", "me levons"), 0, "Nous takes nous + -ons without grave accent."),
                        AssessmentQuestion("a1_u4_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Difference between « se réveiller » and « se lever »:", null, listOf("se réveiller = wake up (open eyes); se lever = get out of bed", "Both mean go to sleep", "se lever = brush teeth", "se réveiller = get dressed"), 0, "Réveil = alarm clock / waking up; lever = rising."),
                        AssessmentQuestion("a1_u4_l1_q6", QuestionKind.FILL_BLANK, "Elided reflexive before vowel: « Léa ___ vite avant le travail. » (gets dressed)", null, listOf("s'habille", "se habille", "m'habille", "t'habilles"), 0, "Habille begins with mute h → s'habille."),
                        AssessmentQuestion("a1_u4_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to their routine:", "Le soir, nous nous promenons souvent au bord de la rivière.", listOf("In the evening, they often walk along the river.", "They drive to the airport every morning.", "They go to bed at 8 PM.", "They stay inside reading."), 0, "Se promener = to go for a walk/stroll."),
                        AssessmentQuestion("a1_u4_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Sequence your morning naturally: « D'abord, ..., puis, ... » — which closes a sequence?", null, listOf("enfin", "avant", "jamais", "combien"), 0, "D'abord (first) → puis/ensuite (next) → enfin (finally).")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u4_l2",
                    unitId = "a1_u4",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Modals: Pouvoir, Vouloir, Devoir",
                    subtitle = "Ability, desire, obligation & polite invitations",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Pouvoir (can): je peux, tu peux, il peut, nous pouvons, vous pouvez, ils peuvent.", "Express possibility or ask permission.", "/ʒə pø/", "Est-ce que je peux entrer ? / Puis-je vous aider ? (very formal!)."),
                        StudyCard("Vouloir (want): je veux, tu veux, il veut, nous voulons, vous voulez, ils veulent.", "Express wishes directly (or use je voudrais politely).", "/ʒə vø/", "Tu veux venir au cinéma ce soir ?"),
                        StudyCard("Devoir (must / have to): je dois, tu dois, il doit, nous devons, vous devez, ils doivent.", "Express obligation or necessity.", "/ʒə dwa/", "Je dois réviser mon français ce soir."),
                        StudyCard("Il faut + infinitive = One must / It is necessary to.", "Impersonal obligation (super common!).", "/il fo/", "Il faut acheter des billets avant de monter."),
                        StudyCard("Savoir (know how): je sais nager, tu sais parler français ?", "Use SAVOIR for skills and facts!", "/ʒə sɛ na.ʒe/", "CRITICAL DISTINCTION: Savoir = skills/facts; Connaître = people/places."),
                        StudyCard("Je connais bien Paris ; je connais ton frère.", "I know Paris well; I know your brother.", "/ʒə kɔ.nɛ/", "Always follow CONNAÎTRE directly with a noun (no 'que', no verb!)."),
                        StudyCard("Désolé(e), je ne peux pas venir samedi, je dois travailler.", "Sorry, I can't come Saturday, I have to work.", "/ʒə nə pø pa/", "Essential A1 invitation refusal pattern."),
                        StudyCard("Tu dois absolument goûter cette tarte !", "You absolutely must try this tart!", "/ty dwa.z‿ap.sɔ.ly.mɑ̃/", "Devoir can also express warm enthusiasm.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u4_l2_q1", QuestionKind.FILL_BLANK, "Savoir vs Connaître: « Vous ___ faire du ski ? » (skill)", null, listOf("savez", "connaissez", "pouvez de", "devez à"), 0, "Savoir + infinitive means 'to know how to' do a skill."),
                        AssessmentQuestion("a1_u4_l2_q2", QuestionKind.FILL_BLANK, "Savoir vs Connaître: « Oui, je ___ bien Montréal ! » (city)", null, listOf("connais", "sais", "peux", "dois"), 0, "Places and people always take connaître."),
                        AssessmentQuestion("a1_u4_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to Tom's reply:", "J'aimerais bien venir, mais je dois finir un dossier urgent pour demain.", listOf("He'd love to come, but has to finish an urgent file for tomorrow.", "He already finished his work and is coming.", "He refuses because he dislikes cinema.", "He doesn't know where the office is."), 0, "Je dois finir = I have to finish."),
                        AssessmentQuestion("a1_u4_l2_q4", QuestionKind.FILL_BLANK, "Conjugate pouvoir for ils: « Les étudiants ___ utiliser la bibliothèque. »", null, listOf("peuvent", "pouvons", "pouvez", "peut"), 0, "Stem shifts to peuv- → ils peuvent."),
                        AssessmentQuestion("a1_u4_l2_q5", QuestionKind.MULTIPLE_CHOICE, "Which sentence gives a rule using 'il faut' accurately?", null, listOf("Il faut arriver à l'heure.", "Il faut que arriver à l'heure.", "Nous faut arrivons à l'heure.", "Il fais arriver à l'heure."), 0, "Il faut + infinitive directly expresses general rules."),
                        AssessmentQuestion("a1_u4_l2_q6", QuestionKind.FILL_BLANK, "Conjugate devoir for vous: « Vous ___ présenter votre passeport à l'entrée. »", null, listOf("devez", "doivent", "devons", "dois"), 0, "Vous devez."),
                        AssessmentQuestion("a1_u4_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the polite request:", "Est-ce que vous pouvez ouvrir la fenêtre, s'il vous plaît ?", listOf("Can you open the window, please?", "Must we close the door?", "Do you want to sit down?", "Do you know the address?"), 0, "Vous pouvez = can you."),
                        AssessmentQuestion("a1_u4_l2_q8", QuestionKind.MULTIPLE_CHOICE, "Which modal phrasing is softest when ordering in a boutique or café?", null, listOf("Je voudrais...", "Je veux...", "Je dois...", "Il faut que je..."), 0, "Je voudrais softens requests compared to Je veux.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u4_l3",
                    unitId = "a1_u4",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Clothing, Colors & Adjective Rules",
                    subtitle = "Gender/number agreement, BAGS placement & beau/nouveau/vieux",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Un manteau noir, une robe bleue, des chaussures noires.", "A black coat, a blue dress, black shoes.", "/yn ʁɔb blø/", "Most French adjectives go AFTER the noun and match its gender (-e) and plural (-s)."),
                        StudyCard("Des chaussettes blanches, une jupe grise, un pantalon vert.", "White socks, a gray skirt, green pants.", "/blɑ̃ʃ ... ɡʁiz/", "Irregular feminine colors: blanc → blanche; violet → violette; marron/orange NEVER change!"),
                        StudyCard("BAGS rule BEFORE noun: beau, joli, grand, petit, bon, nouveau, vieux.", "Beauty, Age, Goodness, Size precede the noun!", "/yn pə.tit ʁɔb/", "Say 'une petite voiture rouge' (size BEFORE, color AFTER)."),
                        StudyCard("Un beau pull / un bel imperméable / une belle veste.", "A handsome sweater / raincoat / jacket.", "/œ̃ bɛl/", "Beau→bel, nouveau→nouvel, vieux→vieil before a masculine vowel/mute h!"),
                        StudyCard("C'est en coton, en laine, en cuir ou en soie ?", "Is it cotton, wool, leather, or silk?", "/ɑ̃ kɔ.tɔ̃ ɑ̃ lɛn/", "Materials always use EN + fabric noun."),
                        StudyCard("À rayures, à pois, à carreaux, uni.", "Striped, polka-dot, plaid, solid-colored.", "/a ʁɛ.jyʁ a pwa/", "Patterns take À + noun (une chemise à carreaux)."),
                        StudyCard("Quelle taille faites-vous ? — Je fais du 38 / du M.", "What size do you wear? — I wear a 38 / Medium.", "/kɛl taj fɛt vu/", "Shoes use 'pointure' (Je chausse du 41); clothes use 'taille'."),
                        StudyCard("Ça me va très bien ! La cabine d'essayage est là-bas.", "It fits me great! The fitting room is over there.", "/sa mə va/", "Aller bien à quelqu'un = to suit/fit someone well.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u4_l3_q1", QuestionKind.FILL_BLANK, "Agreement: « Elle porte une chemise ___ et des bottes ___. »", null, listOf("blanche / marron", "blanc / marrons", "blanches / marronne", "blanche / marrones"), 0, "Blanc→blanche; marron and orange are invariable!"),
                        AssessmentQuestion("a1_u4_l3_q2", QuestionKind.MULTIPLE_CHOICE, "Place BAGS + color adjectives properly for 'a pretty red dress':", null, listOf("une jolie robe rouge", "une robe jolie rouge", "une rouge jolie robe", "une jolie rouge robe"), 0, "Beauty (jolie) goes BEFORE noun; color (rouge) goes AFTER."),
                        AssessmentQuestion("a1_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the boutique clerk:", "Vous faites quelle pointure ? Nous avons ces baskets en quarante-deux.", listOf("Asks shoe size; has the sneakers in size 42.", "Asks sweater color; only medium left.", "Says fitting rooms are closed.", "Says the jacket is 100% wool."), 0, "Pointure = shoe size; baskets = sneakers."),
                        AssessmentQuestion("a1_u4_l3_q4", QuestionKind.FILL_BLANK, "Masculine vowel form of 'new': « C'est un ___ appartement. »", null, listOf("nouvel", "nouveau", "nouvelle", "nouveaux"), 0, "Before masculine singular vowel/mute h: bel, nouvel, vieil."),
                        AssessmentQuestion("a1_u4_l3_q5", QuestionKind.FILL_BLANK, "Material preposition: « Ce manteau chaud est ___ laine. »", null, listOf("en", "à", "de la", "avec"), 0, "Materials take en (en laine, en coton, en cuir)."),
                        AssessmentQuestion("a1_u4_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « une chemise à rayures »:", null, listOf("A striped shirt", "A solid black shirt", "A polka-dot dress", "A plaid scarf"), 0, "À rayures = striped; à pois = polka-dot; à carreaux = plaid."),
                        AssessmentQuestion("a1_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Emma:", "J'aime beaucoup cette veste verte, je peux l'essayer ?", listOf("She likes the green jacket and asks to try it on.", "She wants to return a sweater.", "She prefers a blue coat.", "She asks for the receipt."), 0, "Essayer = to try on."),
                        AssessmentQuestion("a1_u4_l3_q8", QuestionKind.MULTIPLE_CHOICE, "How does a store assistant ask 'How does it fit?' or say 'It suits you'?", null, listOf("Ça vous va très bien !", "Ça vous fait très grand !", "Vous êtes beau vêtement !", "Ça marche la taille !"), 0, "Ça vous va bien = It fits/suits you nicely.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u4_l4",
                    unitId = "a1_u4",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Demonstratives & Shopping Drills",
                    subtitle = "Ce, cet, cette, ces + -ci/-là, discounts & payments",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Ce sac, cet imperméable, cette écharpe, ces gants.", "This/that bag, raincoat, scarf, these gloves.", "/sə sɛt sɛt se/", "Use CET before masculine singular nouns starting with a vowel/mute h!"),
                        StudyCard("Tu préfères cette veste-ci ou celle-là / cette veste-là ?", "Do you prefer this jacket here or that one there?", "/sɛt vɛst si/", "Add -ci ('here'/closer) and -là ('there'/farther) to contrast items."),
                        StudyCard("Je cherche un cadeau pour ma mère.", "I am looking for a gift for my mother.", "/œ̃ ka.do/", "Plural of cadeau is des cadeaux (-eau takes -x!)."),
                        StudyCard("Cet article est en promotion / en solde à moins trente pour cent.", "This item is on sale at 30% off.", "/ɑ̃ pʁɔ.mo.sjɔ̃/", "En solde = seasonal sale; en promotion = special discount."),
                        StudyCard("Est-ce que je peux échanger si la taille ne convient pas ?", "Can I exchange it if the size doesn't fit?", "/e.ʃɑ̃.ʒe/", "Gardez le ticket de caisse pour un échange ou un remboursement."),
                        StudyCard("Combien coûte ce manteau-là ? — Il fait cent vingt euros.", "How much does that coat cost? — It's €120.", "/kɔ̃.bjɛ̃ kut/", "Coûter = to cost."),
                        StudyCard("C'est un peu trop cher pour mon budget.", "That's a little too expensive for my budget.", "/tʁo ʃɛʁ/", "Cheap / good value = pas cher / bon marché."),
                        StudyCard("Je vais prendre ces chaussures, merci !", "I'll take these shoes, thanks!", "/se ʃo.syʁ/", "All plural nouns—masculine OR feminine—take CES.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u4_l4_q1", QuestionKind.FILL_BLANK, "Masculine vowel demonstrative: « J'adore ___ ordinateur portable. »", null, listOf("cet", "ce", "cette", "ces"), 0, "Ordinateur is masculine singular starting with 'o' → cet."),
                        AssessmentQuestion("a1_u4_l4_q2", QuestionKind.FILL_BLANK, "Feminine noun demonstrative: « Combien coûte ___ montre ? » (f.)", null, listOf("cette", "cet", "ce", "ces"), 0, "Montre (watch) is feminine singular → cette."),
                        AssessmentQuestion("a1_u4_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the store sign:", "Toutes les vestes d'hiver sont en solde à moins quarante pour cent.", listOf("All winter jackets are on sale at 40% off.", "Jackets are 14 euros each.", "Returns are no longer accepted.", "The store closes at 4 PM."), 0, "En solde à -40% = 40% off sale."),
                        AssessmentQuestion("a1_u4_l4_q4", QuestionKind.MULTIPLE_CHOICE, "How do you form the plural of « un cadeau » (a gift)?", null, listOf("des cadeaux", "des cadeaus", "les cadeau", "des cadeauxs"), 0, "Nouns in -eau/-au take -x in the plural."),
                        AssessmentQuestion("a1_u4_l4_q5", QuestionKind.FILL_BLANK, "Contrast two pairs: « Je préfère ces lunettes-___ à celles-là. »", null, listOf("ci", "ici", "si", "cet"), 0, "Attach -ci for 'this one here' vs -là for 'that one there'."),
                        AssessmentQuestion("a1_u4_l4_q6", QuestionKind.MULTIPLE_CHOICE, "What does « un remboursement » mean?", null, listOf("A refund", "A discount", "A fitting room", "A shopping bag"), 0, "Remboursement = refund; échange = exchange."),
                        AssessmentQuestion("a1_u4_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the shopper:", "Cet écharpe en soie est jolie, mais un peu trop chère ; vous avez quelque chose de moins cher ?", listOf("Asks for something cheaper than the pretty silk scarf.", "Buys three scarves immediately.", "Asks where the exit is.", "Pays in cash."), 0, "Moins cher = less expensive."),
                        AssessmentQuestion("a1_u4_l4_q8", QuestionKind.FILL_BLANK, "Plural demonstrative for feminine noun 'robes': « ___ robes sont superbes. »", null, listOf("Ces", "Cettes", "Ses", "Cette"), 0, "Ces works for all plural nouns (m. & f.).")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u4_rev_1", QuestionKind.FILL_BLANK, "Reflexive + body part: « Les enfants se brossent ___ dents. »", null, listOf("les", "leurs", "des", "ses"), 0, "Reflexive verbs use definite articles (les) for body parts."),
                AssessmentQuestion("a1_u4_rev_2", QuestionKind.FILL_BLANK, "Savoir vs Connaître: « Tu ___ cette actrice ? — Non, mais je ___ chanter ses chansons ! »", null, listOf("connais / sais", "sais / connais", "connais / connais", "sais / sais"), 0, "Person → connaître; skill/verb → savoir."),
                AssessmentQuestion("a1_u4_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the routine:", "D'abord je me réveille à sept heures, puis je prends mon petit-déjeuner et cet après-midi je fais du shopping.", listOf("Wakes at 7, has breakfast, shops this afternoon.", "Works all evening and sleeps late.", "Buys train tickets at 6 AM.", "Goes running before showering."), 0, "Sequence markers + reflexive."),
                AssessmentQuestion("a1_u4_rev_4", QuestionKind.FILL_BLANK, "Demonstrative before vowel: « Regarde ___ arbre magnifique ! » (m.)", null, listOf("cet", "ce", "cette", "ces"), 0, "Arbre is m. singular vowel-initial → cet."),
                AssessmentQuestion("a1_u4_rev_5", QuestionKind.MULTIPLE_CHOICE, "Order 'a nice green sweater' cleanly:", null, listOf("un joli pull vert", "un pull joli vert", "un vert joli pull", "une jolie pull verte"), 0, "Joli (BAGS) before noun, vert (color) after."),
                AssessmentQuestion("a1_u4_rev_6", QuestionKind.FILL_BLANK, "Negate reflexive: « Je ___ avant minuit ce soir. » (not going to bed)", null, listOf("ne me couche pas", "me ne couche pas", "ne couche pas me", "pas me couche"), 0, "ne + reflexive pronoun + verb + pas."),
                AssessmentQuestion("a1_u4_rev_7", QuestionKind.FILL_BLANK, "Complete modal 'ils': « Ils ___ partir tôt demain. » (devoir)", null, listOf("doivent", "devons", "doit", "devent"), 0, "Devoir → ils doivent."),
                AssessmentQuestion("a1_u4_rev_8", QuestionKind.MULTIPLE_CHOICE, "What is « un échange » in a store?", null, listOf("An exchange for another item/size", "A cash tip", "A fitting room", "A clearance sale"), 0, "Échanger = to exchange.")
            )
        ),

        CurriculumUnit(
            id = "a1_u5",
            cefr = CefrLevel.A1,
            orderInLevel = 5,
            title = "Unit 5 • Near Future, Recent Past & Imperative",
            description = "Talk about upcoming plans (futur proche), what just happened (passé récent), give instructions & master key -IR/-RE verbs.",
            trophyTitle = "Horloge de Lyon Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u5_l1",
                    unitId = "a1_u5",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Futur Proche (Aller + Infinitive)",
                    subtitle = "Demain, ce soir, l'année prochaine & negation",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Ce soir, je vais cuisiner des crêpes.", "Tonight, I am going to make crepes.", "/ʒə vɛ kɥi.zi.ne/", "Formula: present tense of ALLER + infinitive = near/certain future."),
                        StudyCard("Qu'est-ce que tu vas faire ce week-end ?", "What are you going to do this weekend?", "/kɛs.kə ty va fɛʁ/", "Notice the infinitive stays untouched at the end."),
                        StudyCard("Nous allons déménager à Bordeaux le mois prochain.", "We are going to move to Bordeaux next month.", "/nu.z‿a.lɔ̃ de.me.na.ʒe/", "Time markers: demain, ce soir, bientôt, la semaine prochaine."),
                        StudyCard("Je ne vais pas sortir ce soir ; il pleut.", "I'm not going to go out tonight; it's raining.", "/ʒə nə vɛ pa sɔʁ.tiʁ/", "CRITICAL: Negation wraps ONLY aller: ne vais pas + infinitive!"),
                        StudyCard("Elle va se reposer pendant les vacances.", "She is going to rest during vacation.", "/ɛl va sə ʁə.po.ze/", "With reflexives, the pronoun matches the SUBJECT before the infinitive (je vais ME reposer)."),
                        StudyCard("Vous allez visiter le château de Versailles ?", "Are you going to visit Versailles palace?", "/vu.z‿a.le vi.zi.te/", "Use visiter for places/monuments, and rendre visite à for people!"),
                        StudyCard("Je vais rendre visite à mes grands-parents.", "I am going to visit my grandparents.", "/ʁɑ̃dʁ vi.zit a/", "Trap alert: NEVER say *visiter ma grand-mère*—always rendre visite à!"),
                        StudyCard("Ils vont prendre le TGV de 8 heures.", "They are going to take the 8 o'clock high-speed train.", "/il vɔ̃ pʁɑ̃dʁ/", "TGV = Train à Grande Vitesse.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u5_l1_q1", QuestionKind.FILL_BLANK, "Build the near future: « Demain, nous ___ un film français. » (voir)", null, listOf("allons voir", "voyons", "allons voyons", "sommes voir"), 0, "Aller conjugated (allons) + infinitive (voir)."),
                        AssessmentQuestion("a1_u5_l1_q2", QuestionKind.FILL_BLANK, "Place negation accurately: « Il ___ voyager seul. » (not going to)", null, listOf("ne va pas", "va ne pas", "ne pas va", "va pas"), 0, "ne...pas wraps only the conjugated verb aller."),
                        AssessmentQuestion("a1_u5_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Claire's weekend plans:", "Samedi matin, je vais me lever tard, puis je vais rendre visite à ma tante.", listOf("Sleep in Saturday, then visit her aunt.", "Visit a museum with her brother.", "Take the train early Friday.", "Stay home and study all weekend."), 0, "Se lever tard = get up late; rendre visite à = visit a person."),
                        AssessmentQuestion("a1_u5_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which sentence correctly uses 'visit a person' vs 'visit a place'?", null, listOf("Je vais rendre visite à mon oncle et visiter Paris.", "Je vais visiter mon oncle et rendre visite à Paris.", "Je vais visiter à mon oncle.", "Je vais voir musée."), 0, "Visiter = places; rendre visite à = people."),
                        AssessmentQuestion("a1_u5_l1_q5", QuestionKind.FILL_BLANK, "Reflexive in futur proche: « Nous allons ___ tôt demain. » (se coucher)", null, listOf("nous coucher", "se coucher", "me coucher", "couchons"), 0, "The reflexive pronoun changes to match 'nous' → nous coucher."),
                        AssessmentQuestion("a1_u5_l1_q6", QuestionKind.FILL_BLANK, "Complete future marker: « Je pars en stage la semaine ___. » (next)", null, listOf("prochaine", "dernier", "avant", "tard"), 0, "Semaine is feminine → la semaine prochaine."),
                        AssessmentQuestion("a1_u5_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Nous n'allons pas prendre la voiture parce qu'il y a trop de circulation.", listOf("They won't take the car due to heavy traffic.", "They are buying a new car next week.", "Traffic is very light today.", "They missed the morning train."), 0, "La circulation = traffic."),
                        AssessmentQuestion("a1_u5_l1_q8", QuestionKind.MULTIPLE_CHOICE, "What does « bientôt » mean?", null, listOf("Soon", "Yesterday", "Never", "Slowly"), 0, "À bientôt = See you soon.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u5_l2",
                    unitId = "a1_u5",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Passé Récent (Venir de + Infinitive)",
                    subtitle = "Saying 'I just did...' naturally in everyday French",
                    xpReward = 40,
                    plumeReward = 15,
                    studyCards = listOf(
                        StudyCard("Je viens d'arriver à Paris !", "I just arrived in Paris!", "/ʒə vjɛ̃ da.ʁi.ve/", "Formula: present tense of VENIR + DE (or d') + infinitive = 'just did'."),
                        StudyCard("Conjugate venir: je viens, tu viens, il vient, nous venons, vous venez, ils viennent.", "Present tense forms of VENIR.", "/vjɛ̃ və.nɔ̃ vjɛn/", "Notice double 'n' in ils viennent!"),
                        StudyCard("Le train vient de partir il y a cinq minutes.", "The train just left five minutes ago.", "/vjɛ̃ də paʁ.tiʁ/", "'Il y a + duration' after a past action means 'ago'."),
                        StudyCard("Nous venons de terminer le dîner.", "We just finished dinner.", "/nu və.nɔ̃ də tɛʁ.mi.ne/", "Extremely natural in everyday conversation and listening dialogues!"),
                        StudyCard("Elle vient de m'envoyer un message.", "She just sent me a text message.", "/ɛl vjɛ̃ də mɑ̃.vwa.je/", "Object pronouns sit directly before the infinitive (m'envoyer)."),
                        StudyCard("Ils viennent de se marier à Toulouse.", "They just got married in Toulouse.", "/il vjɛn də sə ma.ʁje/", "Reflexive pronoun stays right before infinitive: de se marier."),
                        StudyCard("Vous venez d'où ? — Je viens de Lyon.", "Where are you coming from? — I'm from Lyon.", "/vu və.ne du/", "Without an infinitive, venir de means 'to come from' a place!"),
                        StudyCard("Pas d'inquiétude, la réunion vient à peine de commencer.", "No worries, the meeting has barely just started.", "/vjɛ̃.t‿a pɛn də/", "À peine = barely / just moments ago.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u5_l2_q1", QuestionKind.FILL_BLANK, "Build 'just arrived': « Excusez-moi, je ___ d'arriver. »", null, listOf("viens", "vais", "suis", "vient"), 0, "Je viens de + infinitive = I just..."),
                        AssessmentQuestion("a1_u5_l2_q2", QuestionKind.FILL_BLANK, "Complete with ils: « Nos amis ___ de trouver un appartement ! »", null, listOf("viennent", "vienent", "venons", "vont"), 0, "Ils/elles form doubles the n: viennent."),
                        AssessmentQuestion("a1_u5_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the station update:", "Le TGV pour Marseille vient de partir à l'instant, le prochain est dans une heure.", listOf("The train to Marseille just left; next one is in an hour.", "The Marseille train is delayed one hour.", "The train arrives in five minutes.", "Tickets are sold out."), 0, "Vient de partir = just departed."),
                        AssessmentQuestion("a1_u5_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Translate « Il est parti il y a dix minutes »:", null, listOf("He left ten minutes ago.", "He will leave in ten minutes.", "He has been gone for ten days.", "There are ten trains."), 0, "'Il y a + time' before/after past tense = ago!"),
                        AssessmentQuestion("a1_u5_l2_q5", QuestionKind.FILL_BLANK, "Remember the preposition in passé récent: « Tu viens ___ finir ? »", null, listOf("de", "à", "du", "pour"), 0, "Always venir DE + infinitive."),
                        AssessmentQuestion("a1_u5_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Contrast « Je vais manger » vs « Je viens de manger »:", null, listOf("I am going to eat vs I just ate", "I just ate vs I am going to eat", "I like eating vs I hate eating", "Both mean yesterday"), 0, "Aller + inf = near future; venir de + inf = recent past."),
                        AssessmentQuestion("a1_u5_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to Emma:", "Je viens d'acheter ce livre, il a l'air passionnant.", listOf("She just bought the book and it looks fascinating.", "She is going to return the book.", "She lost her library book.", "She wrote a book last year."), 0, "Avoir l'air = to seem/look."),
                        AssessmentQuestion("a1_u5_l2_q8", QuestionKind.FILL_BLANK, "Complete with vous: « Vous ___ de téléphoner au client ? »", null, listOf("venez", "viennent", "venons", "avez"), 0, "Vous venez de + infinitive.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u5_l3",
                    unitId = "a1_u5",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "L'Impératif (Advice, Recipes & Rules)",
                    subtitle = "Tu / nous / vous forms, dropping final -s & negative commands",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Parle plus fort ! Écoutez bien ! Prenons le bus !", "Speak louder! Listen carefully! Let's take the bus!", "/paʁl e.ku.te pʁə.nɔ̃/", "Imperative uses ONLY 3 forms (tu, nous, vous) and omits the subject pronoun."),
                        StudyCard("Regarde ! Mange ! Va à la pharmacie !", "Look! Eat! Go to the pharmacy!", "/ʁə.ɡaʁd ... va/", "CRITICAL SPELLING RULE: Drop the final -s on tu-commands for -ER verbs and aller (va, parle)!"),
                        StudyCard("Ne fumez pas ici ! N'oublie pas ton parapluie !", "Don't smoke here! Don't forget your umbrella!", "/nə fy.me pa/", "Negative commands simply wrap the imperative with ne...pas."),
                        StudyCard("Fais attention ! Finis tes devoirs !", "Be careful! Finish your homework!", "/fɛ.z‿a.tɑ̃.sjɔ̃/", "-IR and -RE verbs keep their final -s in tu form (finis, prends, fais)."),
                        StudyCard("Sois patient ! Ayez confiance ! Sachez que...", "Be patient! Have confidence! Know that...", "/swa pa.sjɑ̃/", "4 irregular imperative stems: être (sois/soyons/soyez), avoir (aie/ayons/ayez), savoir (sache), vouloir (veuillez)."),
                        StudyCard("Veuillez patienter quelques instants, s'il vous plaît.", "Please wait a few moments.", "/vø.je pa.sjɑ̃.te/", "Veuillez + infinitive = ultra-polite official 'Please...' on signs & emails."),
                        StudyCard("Lève-toi ! Dépêchons-nous ! Asseyez-vous !", "Get up! Let's hurry! Have a seat!", "/lɛv twa/", "In affirmative reflexive commands, 'te' becomes TOI and attaches with a hyphen!"),
                        StudyCard("Ne te lève pas encore ! Ne vous inquiétez pas.", "Don't get up yet! Don't worry.", "/nə vu.z‿ɛ̃.kje.te pa/", "In NEGATIVE reflexive commands, the pronoun goes back BEFORE the verb (ne te lève pas).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u5_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Pick the accurately spelled 'tu' imperative of aller/parler:", null, listOf("Va tout droit et parle français !", "Vas tout droit et parles français !", "Allez tout droit et parle !", "Tu va tout droit !"), 0, "Drop final -s for tu-form -ER verbs and aller: Va, Parle, Mange!"),
                        AssessmentQuestion("a1_u5_l3_q2", QuestionKind.FILL_BLANK, "Affirmative reflexive command (tu): « Il est huit heures, ___ ! » (se lever)", null, listOf("lève-toi", "te lève", "lève-te", "lèves-toi"), 0, "Affirmative command attaches -toi after the verb."),
                        AssessmentQuestion("a1_u5_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the polite sign/agent:", "Veuillez composter votre billet avant de monter dans le train.", listOf("Please validate/stamp your ticket before boarding the train.", "Do not board without luggage.", "Sit anywhere inside the train.", "Wait until tomorrow morning."), 0, "Veuillez + infinitive = polite formal request; composter = stamp/validate."),
                        AssessmentQuestion("a1_u5_l3_q4", QuestionKind.FILL_BLANK, "Negative reflexive command (vous): « ___ , tout va bien ! » (don't worry)", null, listOf("Ne vous inquiétez pas", "Inquiétez-vous ne pas", "Ne inquiétez-vous pas", "Pas vous inquiétez"), 0, "Negative commands keep pronoun before verb: Ne vous inquiétez pas."),
                        AssessmentQuestion("a1_u5_l3_q5", QuestionKind.FILL_BLANK, "Irregular imperative of être (tu): « ___ prudent sur la route ! »", null, listOf("Sois", "Es", "Être", "Sais"), 0, "Être imperative: sois, soyons, soyez."),
                        AssessmentQuestion("a1_u5_l3_q6", QuestionKind.MULTIPLE_CHOICE, "How do you say 'Let's eat together!'?", null, listOf("Mangeons ensemble !", "Nous mangeons ensemble !", "Mangez ensemble !", "Allons manger tu !"), 0, "Imperative 'nous' drops 'nous': Mangeons !"),
                        AssessmentQuestion("a1_u5_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the recipe instruction:", "Coupez les tomates, ajoutez du sel et ne mettez pas trop d'huile.", listOf("Cut tomatoes, add salt, don't put too much oil.", "Boil water for 20 minutes.", "Serve cold with bread.", "Wash the apples first."), 0, "Couper = cut; mettre = put."),
                        AssessmentQuestion("a1_u5_l3_q8", QuestionKind.FILL_BLANK, "Imperative of avoir (vous): « ___ la gentillesse de signer ici. »", null, listOf("Ayez", "Avez", "Soyez", "Sachez"), 0, "Avoir imperative (vous) → Ayez.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u5_l4",
                    unitId = "a1_u5",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Essential -IR & -RE Verbs",
                    subtitle = "Finir/choisir vs partir/sortir/dormir & prendre/boire/lire",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Finir / Choisir: je finis, tu finis, il finit, nous finissons, vous finissez, ils finissent.", "Regular -IR verbs insert -iss- in plural forms!", "/nu fi.ni.sɔ̃/", "Same pattern: réussir (succeed), remplir (fill out a form), réfléchir (think)."),
                        StudyCard("Partir / Sortir / Dormir: je pars, tu pars, il part, nous partons.", "3-consonant-drop -IR verbs drop the stem consonant in singular!", "/ʒə paʁ nu paʁ.tɔ̃/", "Also sortir (go out), sentir (feel/smell), servir (serve)."),
                        StudyCard("Prendre (apprender / comprendre): je prends, nous prenons, ils prennent.", "Singular -d, plural -n / -nn.", "/ʒə pʁɑ̃ nu pʁə.nɔ̃/", "Learn prendre once and get comprendre (understand) & apprendre (learn) free!"),
                        StudyCard("Boire: je bois, nous buvons, vous buvez, ils boivent.", "Stem vowel alternates oi / uv!", "/ʒə bwa nu by.vɔ̃/", "Boire du thé, boire de l'eau."),
                        StudyCard("Lire / Écrire: je lis, nous lisons ; j'écris, nous écrivons.", "Read & write add -s- / -v- in plural!", "/ʒə li ... ʒe.kʁi/", "Je lis un roman ; vous écrivez un courriel."),
                        StudyCard("Attendre / Répondre / Vendre: j'attends, il attend, nous attendons.", "Regular -RE verbs: -s, -s, (nothing!), -ons, -ez, -ent.", "/ʒa.tɑ̃ il a.tɑ̃/", "Notice NO -t on the il/elle form of -dRE verbs (il attend, il répond)!"),
                        StudyCard("Dire / Faire: vous dites (NOT *disezn*), vous faites (NOT *faisez*).", "Two ultra-common irregular 'vous' endings!", "/vu dit vu fɛt/", "Remember the 3 verbs ending in -tes for vous: vous êtes, vous faites, vous dites!"),
                        StudyCard("Mettre / Permettre / Promettre: je mets, nous mettons.", "To put / put on clothes / set the table.", "/ʒə mɛ nu mɛ.tɔ̃/", "Drop one t in singular (mets), keep two t's in plural (mettons).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u5_l4_q1", QuestionKind.FILL_BLANK, "Regular -IR plural: « Nous ___ le formulaire d'inscription. » (remplir)", null, listOf("remplissons", "remplons", "remplissent", "remplis"), 0, "Remplir follows finir → nous remplissons."),
                        AssessmentQuestion("a1_u5_l4_q2", QuestionKind.FILL_BLANK, "Conjugate prendre (ils): « Les passagers ___ leurs bagages. »", null, listOf("prennent", "prendent", "prenons", "prends"), 0, "Prendre in ils/elles doubles the n → prennent."),
                        AssessmentQuestion("a1_u5_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the office colleague:", "Qu'est-ce que vous dites ? Je finis ce rapport et je sors à cinq heures.", listOf("Asks what you said; finishes report and leaves at 5.", "Writes a letter and goes to sleep.", "Drinks coffee and waits for noon.", "Reads two newspapers."), 0, "Vous dites = you say; je sors = I leave/go out."),
                        AssessmentQuestion("a1_u5_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Which irregular 'vous' form is strictly accurate?", null, listOf("Vous faites / Vous dites", "Vous faisez / Vous disez", "Vous faites / Vous disez", "Vous faisez / Vous dites"), 0, "Only être (êtes), faire (faites), and dire (dites) end in -tes."),
                        AssessmentQuestion("a1_u5_l4_q5", QuestionKind.FILL_BLANK, "Regular -RE 3rd person: « Paul ___ à l'e-mail ce matin. » (répondre)", null, listOf("répond", "répondt", "réponds", "réponde"), 0, "-DRE verbs take no ending in il/elle: il répond, il attend, il vend."),
                        AssessmentQuestion("a1_u5_l4_q6", QuestionKind.FILL_BLANK, "Conjugate boire (nous): « Nous ___ du jus de pomme. »", null, listOf("buvons", "boivons", "bois", "buvent"), 0, "Boire stem changes to buv- in nous/vous."),
                        AssessmentQuestion("a1_u5_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Lea:", "Le train part dans dix minutes, mes parents attendent déjà sur le quai.", listOf("Train leaves in 10 min; parents waiting on platform.", "Parents arrived an hour late.", "Train was cancelled.", "She is reading on the bench."), 0, "Part = leaves; sur le quai = on the platform."),
                        AssessmentQuestion("a1_u5_l4_q8", QuestionKind.FILL_BLANK, "Conjugate écrire (nous): « Nous ___ une carte postale de Nice. »", null, listOf("écrivons", "écrisons", "écrions", "écrivent"), 0, "Écrire plural stem is écriv-.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u5_rev_1", QuestionKind.FILL_BLANK, "Futur proche negation: « Demain, je ___ sortir tôt. »", null, listOf("ne vais pas", "vais ne pas", "ne pas vais", "suis pas"), 0, "ne...pas wraps aller."),
                AssessmentQuestion("a1_u5_rev_2", QuestionKind.FILL_BLANK, "Passé récent: « Le film ___ de commencer ! »", null, listOf("vient", "va", "est", "a"), 0, "Venir de + infinitive = just happened."),
                AssessmentQuestion("a1_u5_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the coach:", "Sois prêt à huit heures, prends ta bouteille d'eau et ne cours pas trop vite !", listOf("Be ready at 8, take water, don't run too fast.", "Go to sleep early and skip practice.", "Come back tomorrow afternoon.", "Drink soda after lunch."), 0, "Imperative: Sois + prends + ne cours pas."),
                AssessmentQuestion("a1_u5_rev_4", QuestionKind.MULTIPLE_CHOICE, "Which imperative drops its final -s?", null, listOf("Mange ta soupe !", "Finis ton devoir !", "Prends le métro !", "Dis la vérité !"), 0, "-ER verbs drop final -s in tu imperative."),
                AssessmentQuestion("a1_u5_rev_5", QuestionKind.FILL_BLANK, "Visit person vs place: « Je vais ___ mon grand-père dimanche. »", null, listOf("rendre visite à", "visiter", "visiter à", "regarder"), 0, "Rendre visite à for people."),
                AssessmentQuestion("a1_u5_rev_6", QuestionKind.FILL_BLANK, "Complete irregular plural: « Elles ___ du thé vert. » (boire)", null, listOf("boivent", "buvent", "bois", "buvons"), 0, "Boire → elles boivent."),
                AssessmentQuestion("a1_u5_rev_7", QuestionKind.FILL_BLANK, "Affirmative reflexive imperative: « ___ un instant, s'il vous plaît ! » (sit down)", null, listOf("Asseyez-vous", "Vous asseyez", "Ne vous asseyez", "Asseyez-toi"), 0, "Formal affirmative reflexive attaches -vous."),
                AssessmentQuestion("a1_u5_rev_8", QuestionKind.MULTIPLE_CHOICE, "What does « Qu'est-ce que vous faites ? » use?", null, listOf("vous faites (irregular)", "vous faisez", "vous fons", "vous fairez"), 0, "Vous faites.")
            )
        ),

        CurriculumUnit(
            id = "a1_u6",
            cefr = CefrLevel.A1,
            orderInLevel = 6,
            title = "Unit 6 • Questions, Health & A1 Certification Finish",
            description = "Master all 3 question forms, train/airport travel, body & pharmacy visits, and intro to Passé Composé.",
            trophyTitle = "DELF A1 / NCLC 2 Diplôme",
            lessons = listOf(
                CurriculumLesson(
                    id = "a1_u6_l1",
                    unitId = "a1_u6",
                    cefr = CefrLevel.A1,
                    orderInUnit = 1,
                    title = "Asking Questions Three Ways",
                    subtitle = "Intonation, Est-ce que, Inversion & Interrogative words",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Tu parles français ? / Est-ce que tu parles français ? / Parles-tu français ?", "Casual, neutral & formal ways to ask yes/no questions.", "/ɛs.kə ... paʁl ty/", "Master all 3: rising voice (casual), est-ce que (standard), inversion (formal)."),
                        StudyCard("Parle-t-il français ? Aime-t-elle le jazz ?", "Does he speak French? Does she love jazz?", "/paʁl til/", "Insert -t- between a verb ending in a vowel and il/elle/on during inversion!"),
                        StudyCard("Qui (who), Que / Qu'est-ce que (what), Quoi (what after prep).", "Asking about people vs things.", "/ki kə kwa/", "Use 'quoi' after prepositions or at the end: Tu fais quoi ? / De quoi parles-tu ?"),
                        StudyCard("Où (where), Quand (when), Pourquoi (why) → Parce que (because).", "Location, time & reason.", "/u kɑ̃ puʁ.kwa/", "Notice the grave accent distinguishes où (where) from ou (or)!"),
                        StudyCard("Comment (how), Combien de (how many), Quel(le)(s) (which/what).", "Manner, quantity & choice.", "/kɔ.mɑ̃ kɔ̃.bjɛ̃/", "Combien de + plural noun (Combien de jours ?) uses plain DE!"),
                        StudyCard("Quel âge as-tu ? Quelle heure est-il ? Quels livres lis-tu ?", "Quel agrees in gender and number with its noun!", "/kɛl aʒ kɛl œʁ/", "Quel (m.s.), quelle (f.s.), quels (m.pl.), quelles (f.pl.)."),
                        StudyCard("À quelle heure ? Depuis quand ? Jusqu'à quand ?", "At what time? Since when? Until when?", "/də.pɥi kɑ̃/", "Prepositions sit right at the START of formal French questions."),
                        StudyCard("Pourriez-vous me dire... ? Savez-vous si... ?", "Could you tell me...? Do you know if...?", "/sa.ve vu si/", "Polite TEF Section A conversation starters.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u6_l1_q1", QuestionKind.FILL_BLANK, "Inversion phonetic bridge: « À quelle heure ___ le musée ? » (fermer, il)", null, listOf("ferme-t-il", "ferme-il", "fermes-il", "est-ferme il"), 0, "Add -t- between vowel-final verb and il/elle/on: ferme-t-il."),
                        AssessmentQuestion("a1_u6_l1_q2", QuestionKind.FILL_BLANK, "Choose the right 'what' after a preposition: « Tu penses à ___ ? »", null, listOf("quoi", "que", "qu'est-ce que", "quel"), 0, "Always use quoi after prepositions (à quoi, de quoi, avec quoi)."),
                        AssessmentQuestion("a1_u6_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the inquiry:", "Combien de billets voulez-vous et pour quel jour ?", listOf("Asks how many tickets and for which day.", "Asks where the ticket booth is.", "Says tickets are sold out.", "Asks if you want a refund."), 0, "Combien de = how many; quel jour = which day."),
                        AssessmentQuestion("a1_u6_l1_q4", QuestionKind.FILL_BLANK, "Agree 'quel': « ___ saisons préférez-vous ? » (f.pl.)", null, listOf("Quelles", "Quels", "Quelle", "Quel"), 0, "Saison is feminine → plural Quelles."),
                        AssessmentQuestion("a1_u6_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Difference between « ou » and « où »:", null, listOf("ou = or; où = where", "ou = where; où = or", "They are interchangeable", "où = because"), 0, "Grave accent changes 'or' (ou) to 'where' (où)."),
                        AssessmentQuestion("a1_u6_l1_q6", QuestionKind.FILL_BLANK, "Quantity question: « ___ étudiants il y a dans la classe ? »", null, listOf("Combien d'", "Combien des", "Quels", "Comment"), 0, "Combien de/d' drops the article."),
                        AssessmentQuestion("a1_u6_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the reason:", "Pourquoi apprenez-vous le français ? — Parce que je veux étudier à Montréal.", listOf("Learning French to study in Montreal.", "Already living in Lyon for work.", "Prefers Spanish over French.", "Traveling next week for fun."), 0, "Pourquoi → Parce que."),
                        AssessmentQuestion("a1_u6_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Which question is in clean formal inverted order?", null, listOf("Avez-vous une réservation ?", "Est-ce que vous avez-vous une réservation ?", "Avez vous une réservation ?", "Vous avez-t-il une réservation ?"), 0, "Verb-subject inversion uses a hyphen and drops est-ce que.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u6_l2",
                    unitId = "a1_u6",
                    cefr = CefrLevel.A1,
                    orderInUnit = 2,
                    title = "Train Station, Tickets & Airport",
                    subtitle = "Aller-retour, voie, correspondance, retard & hôtel",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("Un billet aller-retour en deuxième classe pour Lyon, s'il vous plaît.", "A round-trip ticket in 2nd class to Lyon, please.", "/a.le ʁə.tuʁ/", "Aller simple = one-way; aller-retour = round-trip."),
                        StudyCard("C'est un train direct ou avec une correspondance ?", "Is it a direct train or with a transfer?", "/yn kɔ.ʁɛs.pɔ̃.dɑ̃s/", "Une correspondance = train/metro connection or transfer."),
                        StudyCard("Le train part de la voie quatre, voiture douze, place quarante-cinq.", "Train departs track 4, car 12, seat 45.", "/vwa katʁ/", "Track = la voie or le quai (platform); car = la voiture."),
                        StudyCard("Le vol a trente minutes de retard ; l'embarquement porte B4.", "The flight is 30 min delayed; boarding gate B4.", "/lɑ̃.baʁk.mɑ̃/", "À l'heure = on time; annulé = cancelled; retardé = delayed."),
                        StudyCard("Où puis-je récupérer mes bagages et passer la douane ?", "Where can I claim baggage and pass customs?", "/la dwan/", "La valise = suitcase; le sac à dos = backpack; la douane = customs."),
                        StudyCard("J'ai réservé une chambre double avec petit-déjeuner inclus.", "I booked a double room with breakfast included.", "/ʁe.zɛʁ.ve/", "Compris / inclus = included."),
                        StudyCard("Pouvez-vous me faire un tarif réduit étudiant ?", "Can you give me a student discount rate?", "/ta.ʁif ʁe.dɥi/", "Tarif plein = full fare; tarif réduit = discounted fare."),
                        StudyCard("Bon voyage et bon séjour à Nice !", "Have a good trip and pleasant stay in Nice!", "/bɔ̃ se.ʒuʁ/", "Un séjour = a stay/visit.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u6_l2_q1", QuestionKind.MULTIPLE_CHOICE, "At the ticket counter, what do you ask for if you are returning home too?", null, listOf("Un aller-retour", "Un aller simple", "Une correspondance", "Une voie"), 0, "Aller-retour = round trip; aller simple = one-way."),
                        AssessmentQuestion("a1_u6_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « une correspondance » mean at a train or metro station?", null, listOf("A transfer / connection", "A lost luggage office", "A dining car", "A ticket refund"), 0, "Prendre une correspondance = make a transfer."),
                        AssessmentQuestion("a1_u6_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the PA announcement:", "En raison d'un incident technique, le train pour Lille partira voie six avec vingt minutes de retard.", listOf("Train to Lille leaves track 6 with a 20-minute delay.", "Train to Lille is cancelled today.", "Boarding starts immediately on track 2.", "Passengers must transfer at Lyon."), 0, "Voie six + vingt minutes de retard."),
                        AssessmentQuestion("a1_u6_l2_q4", QuestionKind.FILL_BLANK, "Ask about a connection: « Est-ce que ce train est ___ ? »", null, listOf("direct", "aller-retour", "retardé", "annulé"), 0, "Train direct = nonstop without transfers."),
                        AssessmentQuestion("a1_u6_l2_q5", QuestionKind.MULTIPLE_CHOICE, "Translate « la douane »:", null, listOf("Customs (border control)", "The platform", "The sleeper car", "The hotel reception"), 0, "Passer la douane = go through customs."),
                        AssessmentQuestion("a1_u6_l2_q6", QuestionKind.FILL_BLANK, "Ask for your seat: « Quelle est ma ___ ? — Voiture 4, siège 18. »", null, listOf("place", "voie", "valise", "douane"), 0, "La place / le siège = seat; la voiture = train car."),
                        AssessmentQuestion("a1_u6_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen at the hotel:", "Votre chambre est prête au deuxième étage ; le petit-déjeuner est servi de sept heures à dix heures.", listOf("Room ready on 2nd floor; breakfast served 7–10 AM.", "Check-in starts after 4 PM.", "Breakfast costs 20 euros extra.", "Wi-Fi is only in the lobby."), 0, "Servi de 7h à 10h."),
                        AssessmentQuestion("a1_u6_l2_q8", QuestionKind.MULTIPLE_CHOICE, "Opposite of « à l'heure » (on time):", null, listOf("en retard", "direct", "en solde", "à emporter"), 0, "En retard = delayed/late.")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u6_l3",
                    unitId = "a1_u6",
                    cefr = CefrLevel.A1,
                    orderInUnit = 3,
                    title = "Body, Health & Pharmacy",
                    subtitle = "Avoir mal à (au/à la/aux), symptoms & chez le médecin",
                    xpReward = 45,
                    plumeReward = 16,
                    studyCards = listOf(
                        StudyCard("J'ai mal à la tête, à la gorge et au dos.", "I have a headache, a sore throat, and a backache.", "/ʒɛ mal a la tɛt/", "Formula: AVOIR MAL À + contracted article + body part (au / à la / à l' / aux)!"),
                        StudyCard("Il a mal aux dents ; elle a mal aux yeux ; j'ai mal à l'estomac.", "He has a toothache; her eyes hurt; my stomach hurts.", "/mal o dɑ̃ ... o.z‿jø/", "Notice plural eye: un œil (/œj/) → deux yeux (/jø/)!"),
                        StudyCard("Je suis fatigué(e), j'ai de la fièvre et je tousse beaucoup.", "I am tired, I have a fever, and I cough a lot.", "/ʒɛ də la fjɛvʁ/", "Enrhumé(e) = have a cold; grippé(e) = have the flu."),
                        StudyCard("Prenez ce médicament deux fois par jour après les repas.", "Take this medicine twice a day after meals.", "/dø fwa paʁ ʒuʁ/", "La pharmacie = pharmacy (look for the glowing green cross in France!)."),
                        StudyCard("Avez-vous une ordonnance ? — Oui, voici la prescription du docteur.", "Do you have a prescription? — Yes, here is the doctor's prescription.", "/yn ɔʁ.dɔ.nɑ̃s/", "False friend alert: une ordonnance = medical prescription!"),
                        StudyCard("La tête, les yeux, le nez, la bouche, le bras, la main, la jambe, le pied.", "Head, eyes, nose, mouth, arm, hand, leg, foot.", "/la tɛt le.z‿jø/", "Core Inspire 1 body vocabulary."),
                        StudyCard("Reposez-vous bien et buvez beaucoup d'eau !", "Get plenty of rest and drink lots of water!", "/ʁə.po.ze vu bjɛ̃/", "Standard doctor's advice in French dialogues."),
                        StudyCard("Je voudrais prendre rendez-vous chez le dentiste.", "I would like to make an appointment at the dentist.", "/pʁɑ̃dʁ ʁɑ̃.de vu/", "Prendre rendez-vous = make an appointment.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u6_l3_q1", QuestionKind.FILL_BLANK, "Masculine body part: « J'ai très mal ___ ventre aujourd'hui. »", null, listOf("au", "à la", "aux", "de"), 0, "Ventre is masculine → avoir mal au ventre."),
                        AssessmentQuestion("a1_u6_l3_q2", QuestionKind.FILL_BLANK, "Plural body part: « Après cette marche, j'ai mal ___ pieds. »", null, listOf("aux", "au", "à les", "à la"), 0, "à + les pieds contracts to aux pieds."),
                        AssessmentQuestion("a1_u6_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen at the pharmacy:", "Prenez un comprimé matin et soir pendant cinq jours avec un grand verre d'eau.", listOf("Take one pill morning and evening for 5 days with water.", "Apply cream once a week.", "Come back for an appointment Friday.", "Do not eat before noon."), 0, "Un comprimé = a tablet/pill; matin et soir = morning and evening."),
                        AssessmentQuestion("a1_u6_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What is « une ordonnance » at a French pharmacy?", null, listOf("A doctor's prescription", "An appointment card", "An ambulance", "A bandage"), 0, "Une ordonnance = medical prescription."),
                        AssessmentQuestion("a1_u6_l3_q5", QuestionKind.FILL_BLANK, "Irregular plural of 'un œil' (an eye): « Il a de beaux ___. »", null, listOf("yeux", "œils", "œux", "yeus"), 0, "Un œil → des yeux!"),
                        AssessmentQuestion("a1_u6_l3_q6", QuestionKind.FILL_BLANK, "Make an appointment: « Je voudrais ___ rendez-vous pour jeudi. »", null, listOf("prendre", "faire", "avoir à", "mettre"), 0, "Fixed collocation: prendre rendez-vous."),
                        AssessmentQuestion("a1_u6_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the patient:", "Docteur, j'ai de la fièvre depuis hier soir et j'ai mal à la gorge.", listOf("Has had a fever since last night and has a sore throat.", "Broke an arm while skiing.", "Feels healthy and needs a vaccine.", "Has a toothache since Monday."), 0, "Fièvre = fever; mal à la gorge = sore throat."),
                        AssessmentQuestion("a1_u6_l3_q8", QuestionKind.MULTIPLE_CHOICE, "How do you recognize a French pharmacy on the street?", null, listOf("A green illuminated cross", "A red crescent", "A blue star", "A gold baguette sign"), 0, "French pharmacies display a green cross (la croix verte).")
                    )
                ),
                CurriculumLesson(
                    id = "a1_u6_l4",
                    unitId = "a1_u6",
                    cefr = CefrLevel.A1,
                    orderInUnit = 4,
                    title = "Bridge to A2: First Steps in Past Tense",
                    subtitle = "Intro to Passé Composé (j'ai parlé / je suis allé) & A1 Mastery Review",
                    xpReward = 50,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Hier, j'ai visité le Louvre et j'ai mangé au bistro.", "Yesterday, I visited the Louvre and ate at the bistro.", "/jɛʁ ʒɛ vi.zi.te/", "Passé composé for completed past actions: AVOIR (j'ai) + -é participle."),
                        StudyCard("Tu as fini ton livre ? Il a pris le métro.", "Did you finish your book? He took the metro.", "/ty a fi.ni/", "-IR → -i (fini, choisi); irregulars to preview: pris, fait, vu, bu."),
                        StudyCard("Je suis allé(e) à la plage ; elle est arrivée tôt.", "I went to the beach; she arrived early.", "/ʒə sɥi.z‿a.le/", "Key movement verbs (aller, venir, arriver, partir) use ÊTRE + gender/plural ending!"),
                        StudyCard("Je n'ai pas regardé le match hier soir.", "I didn't watch the game last night.", "/ʒə nɛ pa ʁə.ɡaʁ.de/", "Negation wraps the helper verb (n'ai pas), keeping the participle outside."),
                        StudyCard("Avant-hier, la semaine dernière, le mois dernier, l'an dernier.", "Day before yesterday, last week, last month, last year.", "/a.vɑ̃ tjɛʁ/", "Notice dernier (m.) vs dernière (f. semaine)."),
                        StudyCard("C'était super ! C'était vraiment génial !", "It was super! It was really awesome!", "/se.tɛ sy.pɛʁ/", "Memorize C'était (it was) to react immediately to past stories."),
                        StudyCard("Maintenant je sais saluer, commander, décrire ma journée et poser des questions.", "Now I can greet, order, describe my day, and ask questions.", "/mɛ̃t.nɑ̃ ʒə sɛ/", "You have mastered the entire Inspire 1 / CEFR A1 syllabus!"),
                        StudyCard("En route vers le niveau A2 et NCLC 3–4 !", "Onward to level A2 and NCLC 3–4!", "/ɑ̃ ʁut/", "Pass Unit 6 Revision to unlock CEFR A2.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a1_u6_l4_q1", QuestionKind.FILL_BLANK, "Past tense of -ER verb: « Hier soir, nous ___ un bon film. » (regarder)", null, listOf("avons regardé", "sommes regardé", "avons regardons", "regardons"), 0, "Regarder takes avoir + past participle -é → avons regardé."),
                        AssessmentQuestion("a1_u6_l4_q2", QuestionKind.FILL_BLANK, "Negate past tense: « Elle ___ son passeport. » (didn't find)", null, listOf("n'a pas trouvé", "a ne pas trouvé", "n'est pas trouvé", "ne trouve pas hier"), 0, "Wrap avoir: n'a pas + trouvé."),
                        AssessmentQuestion("a1_u6_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to Tom's yesterday:", "Hier matin, je suis allé à la gare et j'ai acheté un billet pour Marseille.", listOf("Went to the station yesterday morning and bought a ticket to Marseille.", "Will travel to Marseille next week.", "Missed his train at night.", "Visited a museum with Claire."), 0, "Je suis allé + j'ai acheté."),
                        AssessmentQuestion("a1_u6_l4_q4", QuestionKind.FILL_BLANK, "Complete past movement with être: « Marie ___ à Paris hier. » (arriver)", null, listOf("est arrivée", "a arrivé", "est arrivé", "a arrivée"), 0, "Arriver uses être and agrees with feminine Marie → est arrivée."),
                        AssessmentQuestion("a1_u6_l4_q5", QuestionKind.FILL_BLANK, "Time expression 'last week': « Je suis parti la semaine ___. »", null, listOf("dernière", "dernier", "prochaine", "hier"), 0, "Semaine is feminine → dernière."),
                        AssessmentQuestion("a1_u6_l4_q6", QuestionKind.MULTIPLE_CHOICE, "How do you react 'It was amazing!' to a friend's trip story?", null, listOf("C'était génial !", "C'est aura génial !", "Il a génial !", "Je suis génial !"), 0, "C'était + adjective = It was..."),
                        AssessmentQuestion("a1_u6_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "La semaine dernière, nous avons visité un musée et c'était passionnant.", listOf("Visited a museum last week and it was fascinating.", "Going to a museum tomorrow.", "They didn't like the museum.", "The museum was closed last month."), 0, "Avons visité + c'était passionnant."),
                        AssessmentQuestion("a1_u6_l4_q8", QuestionKind.MULTIPLE_CHOICE, "Which irregular past participle means 'took' (prendre)?", null, listOf("pris", "prendu", "prené", "prisa"), 0, "Prendre → j'ai pris.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a1_u6_rev_1", QuestionKind.FILL_BLANK, "Formal inversion bridge: « À quelle heure ___ à Paris ? » (arriver, il)", null, listOf("arrive-t-il", "arrive-il", "arrives-il", "arrivera-il"), 0, "Insert -t- between vowel-final verb and il/elle."),
                AssessmentQuestion("a1_u6_rev_2", QuestionKind.FILL_BLANK, "Body ache: « J'ai très mal ___ tête et ___ yeux. »", null, listOf("à la / aux", "au / à les", "de / des", "dans la / au"), 0, "Mal à la tête (f.) + mal aux yeux (pl.)."),
                AssessmentQuestion("a1_u6_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the ticket request:", "Bonjour, je voudrais un aller-retour pour Bordeaux avec une correspondance à Tours.", listOf("Wants a round-trip to Bordeaux connecting via Tours.", "Wants a one-way direct ticket to Tours.", "Needs a hotel near Bordeaux station.", "Wants a refund for yesterday's train."), 0, "Aller-retour = round-trip; correspondance = transfer."),
                AssessmentQuestion("a1_u6_rev_4", QuestionKind.FILL_BLANK, "Past tense with avoir: « Hier, tu ___ un excellent dîner ! » (préparer)", null, listOf("as préparé", "es préparé", "as prépares", "préparais"), 0, "Tu as préparé."),
                AssessmentQuestion("a1_u6_rev_5", QuestionKind.FILL_BLANK, "Question after preposition: « De ___ parlez-vous ? »", null, listOf("quoi", "que", "qu'est-ce", "quel"), 0, "Prepositions take quoi."),
                AssessmentQuestion("a1_u6_rev_6", QuestionKind.MULTIPLE_CHOICE, "Translate « Je prends le train de 18h à la voie 3 »:", null, listOf("I'm taking the 6 PM train on track 3.", "I missed the 8 AM train.", "I'm driving 3 hours to the station.", "Train 18 is delayed."), 0, "18h = 6 PM; voie 3 = track 3."),
                AssessmentQuestion("a1_u6_rev_7", QuestionKind.FILL_BLANK, "Feminine past agreement with être: « Ma sœur ___ à Lyon samedi dernier. » (aller)", null, listOf("est allée", "a allé", "est allé", "allait"), 0, "Aller uses être + feminine -e → est allée."),
                AssessmentQuestion("a1_u6_rev_8", QuestionKind.MULTIPLE_CHOICE, "Which phrase checks both meaning and grammar accurately?", null, listOf("Combien de jours restez-vous en France ?", "Combien des jours restez-vous ?", "Quel jours restez-vous ?", "Où jours restez-vous ?"), 0, "Combien de + plural noun.")
            )
        )
    )
}
