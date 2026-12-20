package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * CEFR A2 Units 7–8 (a2_u1 & a2_u2): Full Passé Composé Mastery (Avoir, Être, Reflexives, Negation),
 * Imparfait vs Passé Composé Narrative, Duration Markers, Comparisons & Superlatives, and Healthcare.
 */
object FrenchA2Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "a2_u1",
            cefr = CefrLevel.A2,
            orderInLevel = 1,
            title = "Unit 7 • Passé Composé Mastery (NCLC 3)",
            description = "Master irregular past participles with avoir, DR MRS VANDERTRAMP with être, reflexives, negatives & travel storytelling.",
            trophyTitle = "Arc de Triomphe Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u1_l1",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "Passé Composé with Avoir & Irregulars",
                    subtitle = "Regular -é/-i/-u plus fait, vu, pris, bu, écrit, ouvert",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("J'ai mangé, tu as fini, il a vendu sa voiture.", "I ate, you finished, he sold his car.", "/ʒɛ mɑ̃.ʒe ty a fi.ni/", "Regular past participles: -ER → -é; -IR → -i; -RE → -u."),
                        StudyCard("Nous avons fait un gâteau ; vous avez dit oui !", "We made a cake; you said yes!", "/nu.z‿a.vɔ̃ fɛ/", "Irregular group (-t): faire→fait, dire→dit, écrire→écrit, conduire→conduit."),
                        StudyCard("J'ai vu ce film ; elle a bu un thé ; ils ont lu le journal.", "I saw this movie; she drank tea; they read the paper.", "/ʒɛ vy ... ɛl a by/", "Irregular group (-u): voir→vu, boire→bu, lire→lu, vouloir→voulu, pouvoir→pu, savoir→su, devoir→dû!"),
                        StudyCard("Il a pris le métro ; tu as compris la règle ?", "He took the metro; did you understand the rule?", "/il a pʁi/", "Prendre→pris, comprendre→compris, apprendre→appris, mettre→mis, promettre→promis."),
                        StudyCard("J'ai ouvert la fenêtre et j'ai offert des fleurs.", "I opened the window and offered flowers.", "/ʒɛ u.vɛʁ/", "-vrir/-frir verbs take -ert: ouvrir→ouvert, couvrir→couvert, offrir→offert, souffrir→souffert."),
                        StudyCard("J'ai eu de la chance ; il a été très gentil.", "I got lucky; he was very kind.", "/ʒɛ y ... il a e.te/", "Avoir → eu (/y/!), Être → été (both take helper AVOIR!)."),
                        StudyCard("Nous n'avons pas pris l'avion l'été dernier.", "We didn't fly last summer.", "/nu na.vɔ̃ pa pʁi/", "Negation wraps only the auxiliary verb: n'avons pas + pris."),
                        StudyCard("As-tu déjà goûté les macarons de Paris ?", "Have you ever tasted Parisian macarons?", "/a ty de.ʒa ɡu.te/", "Adverbs like déjà, beaucoup, toujours, bien sit between helper & participle!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l1_q1", QuestionKind.FILL_BLANK, "Past participle of avoir: « Hier, nous ___ beaucoup de chance ! »", null, listOf("avons eu", "sommes eu", "avons avu", "avons été"), 0, "Avoir takes avoir → nous avons eu (/y/)."),
                        AssessmentQuestion("a2_u1_l1_q2", QuestionKind.FILL_BLANK, "Irregular participle of prendre: « Est-ce que vous ___ le train ? »", null, listOf("avez pris", "avez prendu", "êtes pris", "avez prené"), 0, "Prendre → pris (compris, appris)."),
                        AssessmentQuestion("a2_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Marc's evening:", "J'ai lu deux chapitres, j'ai écrit un e-mail puis j'ai bu une tisane.", listOf("Read two chapters, wrote an email, drank herbal tea.", "Watched a movie and cooked pasta.", "Opened the door and walked the dog.", "Finished homework before dinner."), 0, "Lire→lu, écrire→écrit, boire→bu."),
                        AssessmentQuestion("a2_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Identify the accurate past tense of 'être' ('I was very busy'):", null, listOf("J'ai été très occupé.", "Je suis été très occupé.", "J'ai suis très occupé.", "J'ai étu très occupé."), 0, "Être conjugates with AVOIR in passé composé: J'ai été!"),
                        AssessmentQuestion("a2_u1_l1_q5", QuestionKind.FILL_BLANK, "Irregular -ert group: « Paul ___ la porte aux invités. » (ouvrir)", null, listOf("a ouvert", "a ouvré", "a ouvri", "est ouvert"), 0, "Ouvrir → a ouvert."),
                        AssessmentQuestion("a2_u1_l1_q6", QuestionKind.FILL_BLANK, "Place the short adverb 'déjà': « Elle ___ ce film. » (has already seen)", null, listOf("a déjà vu", "déjà a vu", "a vu déjà", "est déjà vu"), 0, "Short adverbs (déjà, bien, trop, beaucoup) fit between auxiliary and participle."),
                        AssessmentQuestion("a2_u1_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to Sarah:", "Nous n'avons rien compris à son discours parce qu'il parlait trop vite.", listOf("Understood nothing of his speech because he spoke too fast.", "Understood everything clearly.", "Loved his short speech.", "Missed the beginning of the speech."), 0, "N'avons rien compris = understood nothing."),
                        AssessmentQuestion("a2_u1_l1_q8", QuestionKind.MULTIPLE_CHOICE, "What is the past participle of « devoir » (with circumflex)?", null, listOf("dû", "devu", "doit", "deva"), 0, "Devoir → dû (fem. due, no circumflex in fem./plural!).")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l2",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "DR MRS VANDERTRAMP (Être + Agreement)",
                    subtitle = "Movement/state verbs, agreement & transitive exceptions",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Elle est allée à Nice ; ils sont partis à huit heures.", "She went to Nice; they left at 8 AM.", "/ɛl ɛ.t‿a.le/", "With ÊTRE, the past participle agrees with the SUBJECT: +e (fem.), +s (pl.), +es (f.pl.)."),
                        StudyCard("Devenir, Revenir, Monter, Rester, Sortir, Venir, Aller, Naître.", "Part 1 of the Être house/ladder verbs.", "/də.və.niʁ ... nɛtʁ/", "Irregular Être participles: naître→né, mourir→mort, venir→venu."),
                        StudyCard("Descendre, Entrer, Rentrer, Tomber, Retourner, Arriver, Mourir, Partir.", "Part 2 of DR MRS VANDERTRAMP verbs.", "/de.sɑ̃dʁ ... mu.ʁiʁ/", "Passer also takes être when meaning 'to pass by'."),
                        StudyCard("Ma mère est née en 1972 et mes sœurs sont venues hier.", "My mother was born in 1972 and my sisters came yesterday.", "/ɛ ne ... sɔ̃ və.ny/", "Pronunciation tip: allée, allé, allés all sound identical—watch written spelling!"),
                        StudyCard("Marie et Claire sont sorties ensemble.", "Marie and Claire went out together.", "/sɔ̃ sɔʁ.ti/", "Two females = feminine plural → sorties!"),
                        StudyCard("Paul et Marie sont allés au cinéma.", "Paul and Marie went to the cinema.", "/sɔ̃.t‿a.le/", "Mixed group defaults grammatically to masculine plural → allés."),
                        StudyCard("PRO TRAP: J'ai sorti la poubelle / Elle a descendu les valises.", "Transitive direct-object uses switch back to AVOIR!", "/ʒɛ sɔʁ.ti la pu.bɛl/", "Monter, descendre, sortir, rentrer, passer take AVOIR whenever followed by a direct object!"),
                        StudyCard("Je suis monté dans le train vs J'ai monté les escaliers.", "I got on the train (être) vs I carried/climbed the stairs (avoir).", "/ʒə sɥi mɔ̃.te/", "Master this B1-ready distinction early to avoid exam traps.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l2_q1", QuestionKind.FILL_BLANK, "Feminine plural agreement: « Sophie et Léa ___ tôt ce matin. » (partir)", null, listOf("sont parties", "sont parti", "ont parties", "sont partis"), 0, "Partir uses être + feminine plural -es → sont parties."),
                        AssessmentQuestion("a2_u1_l2_q2", QuestionKind.FILL_BLANK, "Irregular être participle: « Mon grand-père ___ à Lyon en 1948. » (naître)", null, listOf("est né", "a naîtu", "est naît", "a né"), 0, "Naître → est né (fem. est née)."),
                        AssessmentQuestion("a2_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the family itinerary:", "Nous sommes arrivés à la gare à midi, mais nos cousins sont restés à l'hôtel.", listOf("Arrived at the station at noon; cousins stayed at the hotel.", "Went straight to the hotel with cousins.", "Missed the noon train.", "Left the hotel at midnight."), 0, "Arrivés + restés both take être."),
                        AssessmentQuestion("a2_u1_l2_q4", QuestionKind.FILL_BLANK, "Transitive direct-object switch: « Julien ___ la valise au troisième étage. » (monter)", null, listOf("a monté", "est monté", "est montée", "a montés"), 0, "Direct object 'la valise' forces AVOIR: a monté!"),
                        AssessmentQuestion("a2_u1_l2_q5", QuestionKind.FILL_BLANK, "Passive voice vs movement: « Mes parents ___ chez nous dimanche. » (venir)", null, listOf("sont venus", "ont venu", "sont veni", "ont venus"), 0, "Venir uses être + plural -s → sont venus."),
                        AssessmentQuestion("a2_u1_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Which verb ALWAYS uses AVOIR (not être) in passé composé?", null, listOf("courir / marcher", "rester", "tomber", "devenir"), 0, "Courir (j'ai couru) and marcher (j'ai marché) take AVOIR!"),
                        AssessmentQuestion("a2_u1_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Ma sœur est descendue à la boulangerie pendant que j'ai sorti les poubelles.", listOf("Sister went downstairs to the bakery while I took out the trash.", "Sister stayed upstairs.", "Both went to the market.", "Nobody went outside."), 0, "Est descendue (être, no DO) vs j'ai sorti les poubelles (avoir + DO)."),
                        AssessmentQuestion("a2_u1_l2_q8", QuestionKind.FILL_BLANK, "Irregular être participle: « Le héros ___ à la fin du roman. » (mourir)", null, listOf("est mort", "a mort", "est mouri", "a mouru"), 0, "Mourir → est mort.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l3",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Reflexive Verbs & Past Negation",
                    subtitle = "Je me suis levé(e), ne...jamais/rien/personne/plus",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Je me suis réveillé(e) à 7h ; nous nous sommes dépêchés.", "I woke up at 7; we hurried up.", "/ʒə mə sɥi ʁe.ve.je/", "ALL reflexive verbs take ÊTRE in compound past tenses!"),
                        StudyCard("Elle ne s'est pas couchée avant minuit.", "She didn't go to bed before midnight.", "/ɛl nə sɛ pa ku.ʃe/", "Word order: Subject + ne + reflexive pronoun + être + pas + participle."),
                        StudyCard("BODY PART TRAP: Elle s'est lavée vs Elle s'est lavé les mains.", "No agreement when a body-part direct object follows the verb!", "/ɛl sɛ la.ve le mɛ̃/", "Compare: Elle s'est lavée (washed herself) vs Elle s'est lavé les mains (washed her hands)!"),
                        StudyCard("Ils se sont téléphoné ; elles se sont écrit souvent.", "They called each other; they wrote to each other.", "/il sə sɔ̃ te.le.fɔ.ne/", "Reciprocal verbs taking 'à' (téléphoner à, parler à, écrire à) NEVER agree with the subject!"),
                        StudyCard("Je n'ai jamais visité Québec ; il n'a rien mangé.", "I have never visited Quebec; he ate nothing.", "/ʒə nɛ ʒa.mɛ ... ʁjɛ̃/", "ne...jamais, ne...rien, ne...plus wrap ONLY the helper verb (n'ai rien mangé)."),
                        StudyCard("Je n'ai vu personne dans la rue.", "I saw nobody on the street.", "/ʒə nɛ vy pɛʁ.sɔn/", "CRITICAL EXCEPTION: 'personne' and 'nulle part' go AFTER the past participle!"),
                        StudyCard("Rien n'est prêt ; Personne n'est venu à la réunion.", "Nothing is ready; Nobody came to the meeting.", "/ʁjɛ̃ nɛ pʁɛ/", "Rien and personne can also act as SUBJECTS before ne!"),
                        StudyCard("Tu t'es bien amusé(e) à la fête ? — Oui, je ne me suis pas ennuyé(e) !", "Did you have fun at the party? — Yes, I wasn't bored!", "/sɑ̃.nɥi.je/", "S'amuser = have fun; s'ennuyer = get bored.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l3_q1", QuestionKind.FILL_BLANK, "Negate reflexive in passé composé: « Claire ___ tôt ce matin. » (didn't wake up)", null, listOf("ne s'est pas réveillée", "s'est ne pas réveillée", "n'a pas réveillée", "ne s'est réveillée pas"), 0, "ne + reflexive pronoun + être + pas + agreed participle."),
                        AssessmentQuestion("a2_u1_l3_q2", QuestionKind.MULTIPLE_CHOICE, "Spot the body-part agreement trap:", null, listOf("Sophie s'est brossé les dents.", "Sophie s'est brossée les dents.", "Sophie s'a brossé les dents.", "Sophie est brossée ses dents."), 0, "Direct object 'les dents' sits AFTER the verb → 'brossé' stays invariable!"),
                        AssessmentQuestion("a2_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the negative report:", "Je n'ai vu personne au bureau et rien n'a changé depuis hier.", listOf("Saw nobody at the office and nothing changed since yesterday.", "Met everyone at noon.", "Everyone left early.", "Nothing was saved yesterday."), 0, "Personne follows participle; rien can lead as subject."),
                        AssessmentQuestion("a2_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "Which negative word MUST sit AFTER the past participle?", null, listOf("personne (Je n'ai rencontré personne.)", "jamais", "rien", "plus"), 0, "Jamais/rien/plus go before participle; personne/nulle part go AFTER."),
                        AssessmentQuestion("a2_u1_l3_q5", QuestionKind.FILL_BLANK, "Reciprocal verb taking indirect object 'à': « Marc et Julie ___ hier. » (se parler)", null, listOf("se sont parlé", "se sont parlés", "se sont parlées", "ont parlé se"), 0, "Parler À quelqu'un → COI → no agreement on parlé!"),
                        AssessmentQuestion("a2_u1_l3_q6", QuestionKind.FILL_BLANK, "Negative 'never': « Nous ___ allés à Nice. »", null, listOf("ne sommes jamais", "sommes ne jamais", "n'avons jamais", "ne sommes rien"), 0, "ne sommes jamais + allés."),
                        AssessmentQuestion("a2_u1_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Alice:", "Hier, je me suis promenée au parc et je ne me suis pas du tout ennuyée.", listOf("Walked in the park yesterday and wasn't bored at all.", "Stayed home tired and bored.", "Walked to work without lunch.", "Called a friend from the park."), 0, "Pas du tout = not at all; s'ennuyer = be bored."),
                        AssessmentQuestion("a2_u1_l3_q8", QuestionKind.FILL_BLANK, "Negative subject: « ___ n'est arrivé en retard ce matin. » (Nobody)", null, listOf("Personne", "Rien", "Jamais", "Aucun"), 0, "Personne ne = nobody.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l4",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 4,
                    title = "Travel Chronicles & Chronology",
                    subtitle = "D'abord, ensuite, soudain, finalement & raconter un voyage",
                    xpReward = 50,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Au début de notre voyage, tout s'est bien passé.", "At the start of our trip, everything went smoothly.", "/o de.by ... tu sɛ bjɛ̃ pa.se/", "Se passer = to happen / go (e.g., Comment s'est passé ton week-end ?)."),
                        StudyCard("D'abord nous avons pris le ferry, ensuite nous avons loué un vélo.", "First we took the ferry, then we rented a bike.", "/da.bɔʁ ... lwe/", "Louer = to rent (apartment, car, bike)."),
                        StudyCard("Soudain / Tout à coup, un orage a éclaté !", "Suddenly, a thunderstorm broke out!", "/su.dɛ̃ tu.t‿a ku/", "Soudain and tout à coup signal plot twists in stories and TEF Section A!"),
                        StudyCard("Heureusement, nous avons trouvé un abri juste à temps.", "Fortunately, we found shelter just in time.", "/ø.ʁøz.mɑ̃/", "Contrast: Heureusement (fortunately) vs Malheureusement (unfortunately)."),
                        StudyCard("Finalement, nous sommes rentrés enchantés malgré la pluie.", "In the end, we came home delighted despite the rain.", "/fi.nal.mɑ̃ mal.ɡʁe/", "Malgré + noun = despite (NEVER *malgré de*!)."),
                        StudyCard("J'ai pris beaucoup de photos et j'ai acheté des souvenirs.", "I took lots of photos and bought souvenirs.", "/pʁi bo.ku də fɔ.to/", "In French you 'take' a photo: prendre une photo."),
                        StudyCard("Le vol a été retardé à cause du brouillard.", "The flight was delayed because of fog.", "/a koz dy bʁu.jaʁ/", "Use à cause de for negative causes; grâce à for positive causes!"),
                        StudyCard("Ce séjour restera un souvenir inoubliable.", "This stay will remain an unforgettable memory.", "/i.nu.bli.jabl/", "Notice gender trap: un souvenir (a memory) vs une mémoire (memory faculty).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l4_q1", QuestionKind.FILL_BLANK, "Ask how someone's weekend went: « Comment ___ ton week-end ? »", null, listOf("s'est passé", "a passé", "est arrivé", "a fait"), 0, "Se passer = to take place / go."),
                        AssessmentQuestion("a2_u1_l4_q2", QuestionKind.FILL_BLANK, "Negative cause preposition: « Le match a été annulé ___ la tempête. »", null, listOf("à cause de", "grâce à", "malgré de", "pour que"), 0, "À cause de explains an unfortunate cause; grâce à is positive."),
                        AssessmentQuestion("a2_u1_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the travel incident:", "Tout allait bien, puis tout à coup ma valise s'est ouverte sur le quai !", listOf("Everything was fine until suddenly the suitcase popped open on the platform.", "The train left early.", "Lost the ticket at the hotel.", "Rented a car after the storm."), 0, "Tout à coup = suddenly."),
                        AssessmentQuestion("a2_u1_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase uses 'despite' grammatically accurately?", null, listOf("Malgré le froid, nous sommes sortis.", "Malgré du froid, nous sommes sortis.", "Malgré que le froid, nous sommes sortis.", "Malgré à froid, nous sommes sortis."), 0, "Malgré takes a direct noun phrase (no de, no que)."),
                        AssessmentQuestion("a2_u1_l4_q5", QuestionKind.FILL_BLANK, "Correct collocation for 'take a picture': « Tu ___ une photo devant la tour ? »", null, listOf("as pris", "as fait à", "es pris", "as donné"), 0, "Prendre une photo."),
                        AssessmentQuestion("a2_u1_l4_q6", QuestionKind.MULTIPLE_CHOICE, "What does « un souvenir » mean?", null, listOf("A memory / keepsake", "A suitcase", "A luggage tag", "A border passport"), 0, "Un souvenir = a memory; la mémoire = memory capacity."),
                        AssessmentQuestion("a2_u1_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Julien's recap:", "Heureusement, grâce à notre guide, nous avons évité la foule au musée.", listOf("Thankfully thanks to their guide, they avoided museum crowds.", "Unfortunately they waited two hours in rain.", "The museum closed early.", "They forgot their cameras."), 0, "Heureusement + grâce à (positive cause)."),
                        AssessmentQuestion("a2_u1_l4_q8", QuestionKind.FILL_BLANK, "Choose 'to rent' a bike: « Nous avons ___ deux vélos électriques. »", null, listOf("loué", "vendu", "rendu", "emprunté à"), 0, "Louer = to rent (or rent out).")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u1_l5",
                    unitId = "a2_u1",
                    cefr = CefrLevel.A2,
                    orderInUnit = 5,
                    title = "Preceding Direct Object Agreement",
                    subtitle = "Les lettres que j'ai écrites, Je l'ai vue (COD before Avoir)",
                    xpReward = 50,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("J'ai lu cette lettre (DO AFTER → no agreement).", "I read this letter.", "/ʒɛ ly sɛt lɛtʁ/", "With avoir, if the direct object sits AFTER the verb, the participle stays invariable."),
                        StudyCard("La lettre que j'ai lue est touchante (DO BEFORE → +e!).", "The letter that I read is touching.", "/la lɛtʁ kə ʒɛ ly/", "When the direct object (COD) precedes avoir—via que, le/la/les, or quel(le)—agree!"),
                        StudyCard("Tu as vu mes clés ? — Oui, je les ai posées sur la table.", "Did you see my keys? — Yes, I put them on the table.", "/ʒə le.z‿ɛ po.ze/", "'Les' stands for 'mes clés' (f.pl.) BEFORE 'ai posées' → -ées!"),
                        StudyCard("Quelle belle chanson tu as choisie !", "What a beautiful song you chose!", "/ty a ʃwa.zi/", "Exclamative 'Quelle chanson' precedes avoir → choisie!"),
                        StudyCard("Audible clue: La porte que j'ai ouverte ; les phrases qu'il a écrites.", "Hear feminine -t- aloud in ouverte, écrite, mise, prise, dite!", "/kə ʒɛ u.vɛʁt/", "In participles ending in -t/-s (ouvert/ouverte, pris/prise), agreement changes spoken sound!"),
                        StudyCard("Combien de photos avez-vous prises ?", "How many photos did you take?", "/kɔ̃.bjɛ̃ də fɔ.to/", "Combien de + feminine plural noun precedes avoir → prises!"),
                        StudyCard("TRAP 1: Les pommes, j'en ai mangé beaucoup (EN never agrees!).", "Never add agreement after the pronoun EN!", "/ʒɑ̃.n‿ɛ mɑ̃.ʒe/", "Strict rule: with EN, the past participle stays masculine singular."),
                        StudyCard("TRAP 2: Je leur ai parlé (COI lui/leur NEVER agrees!).", "Indirect objects (lui/leur) NEVER trigger agreement!", "/ʒə lœʁ ɛ paʁ.le/", "Only DIRECT objects (le/la/les/que) trigger avoir agreement.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u1_l5_q1", QuestionKind.FILL_BLANK, "Preceding 'que' agreement: « Voici les photos que j'ai ___ à Annecy. » (prendre)", null, listOf("prises", "pris", "prise", "prendues"), 0, "'Les photos' (f.pl.) comes BEFORE 'ai' via 'que' → prises!"),
                        AssessmentQuestion("a2_u1_l5_q2", QuestionKind.FILL_BLANK, "Preceding pronoun 'la': « Ta veste ? Je l'ai ___ dans l'entrée. » (mettre)", null, listOf("mise", "mis", "mises", "mettu"), 0, "'l'' replaces feminine 'ta veste' → mise!"),
                        AssessmentQuestion("a2_u1_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen closely to the audible feminine agreement:", "La fenêtre ? Oui, c'est moi qui l'ai ouverte tout à l'heure.", listOf("Confirming she opened the window earlier (audible -t in ouverte).", "Confirming she closed the door.", "Asking someone else to open it.", "Saying the window is broken."), 0, "Ouverte sounds the /t/ because feminine l' (la fenêtre) precedes ai."),
                        AssessmentQuestion("a2_u1_l5_q4", QuestionKind.MULTIPLE_CHOICE, "Spot the EN trap — choose the ONLY correct sentence:", null, listOf("Des croissants, j'en ai acheté trois.", "Des croissants, j'en ai achetés trois.", "Des cerises, j'en ai mangées.", "Les cerises, j'en ai cueillies."), 0, "Pronoun EN never triggers past participle agreement!"),
                        AssessmentQuestion("a2_u1_l5_q5", QuestionKind.FILL_BLANK, "Indirect pronoun 'leur' trap: « Les clientes ? Je ___ déjà répondu. »", null, listOf("leur ai", "les ai", "leur suis", "les suis"), 0, "Répondre À quelqu'un → leur (COI) + invariable répondu!"),
                        AssessmentQuestion("a2_u1_l5_q6", QuestionKind.FILL_BLANK, "Normal order (DO after verb): « Nous avons ___ nos valises. » (préparer)", null, listOf("préparé", "préparées", "préparés", "préparée"), 0, "Valises sits AFTER the verb → no agreement on préparé!"),
                        AssessmentQuestion("a2_u1_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Quelle merveilleuse idée vous avez eue !", listOf("What a wonderful idea you had!", "How many tickets did you buy?", "Where did you leave the keys?", "When did you arrive?"), 0, "Quelle idée (f.s.) precedes avez → eue!"),
                        AssessmentQuestion("a2_u1_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Why does « Les chansons qu'elle a écrites » end in -es?", null, listOf("'Les chansons' (f.pl.) is the direct object placed BEFORE avoir", "Because 'elle' is feminine", "Because écrire takes être", "Because all plurals add -es"), 0, "Avoir agrees only with a PRECEDING direct object, never the subject.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u1_rev_1", QuestionKind.FILL_BLANK, "Avoir irregular: « Hier, nous ___ un problème avec le chauffage. » (avoir)", null, listOf("avons eu", "sommes eu", "avons été", "avons avu"), 0, "Avoir → avons eu."),
                AssessmentQuestion("a2_u1_rev_2", QuestionKind.FILL_BLANK, "Être feminine plural: « Mes cousines ___ de Montréal hier soir. » (revenir)", null, listOf("sont revenues", "ont revenu", "sont revenu", "sont revenus"), 0, "Revenir uses être + f.pl. → sont revenues."),
                AssessmentQuestion("a2_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Je n'ai rencontré personne au musée, mais la visite guidée que j'ai suivie était géniale.", listOf("Met nobody at the museum, though the guided tour was awesome.", "Met friends before the tour.", "Missed the tour because of crowds.", "Nothing happened at the museum."), 0, "N'ai rencontré personne + que j'ai suivie."),
                AssessmentQuestion("a2_u1_rev_4", QuestionKind.FILL_BLANK, "Transitive direct object: « J'___ les chaises dans le jardin. » (sortir)", null, listOf("ai sorti", "suis sorti", "suis sortie", "ai sortis"), 0, "Direct object 'les chaises' after verb → ai sorti."),
                AssessmentQuestion("a2_u1_rev_5", QuestionKind.FILL_BLANK, "Body part reflexive: « Paul et Marc se sont ___ les mains. » (laver)", null, listOf("lavé", "lavés", "lavées", "laver"), 0, "Body part DO 'les mains' follows verb → invariable lavé!"),
                AssessmentQuestion("a2_u1_rev_6", QuestionKind.FILL_BLANK, "Preceding COD: « Où sont mes lunettes ? — Je les ai ___ sur le bureau. » (voir)", null, listOf("vues", "vu", "vus", "vue"), 0, "Lunettes is always feminine plural → les ai vues."),
                AssessmentQuestion("a2_u1_rev_7", QuestionKind.MULTIPLE_CHOICE, "Pick the error-free negative placement:", null, listOf("Elle n'a rien dit pendant le dîner.", "Elle n'a dit rien pendant le dîner.", "Elle n'a personne vu.", "Elle ne s'est levée jamais tôt."), 0, "Rien goes before the participle; personne goes after."),
                AssessmentQuestion("a2_u1_rev_8", QuestionKind.FILL_BLANK, "Cause connector: « Le vol a été retardé ___ la neige. »", null, listOf("à cause de", "grâce à", "malgré de", "selon à"), 0, "Negative reason → à cause de.")
            )
        ),

        CurriculumUnit(
            id = "a2_u2",
            cefr = CefrLevel.A2,
            orderInLevel = 2,
            title = "Unit 8 • Imparfait, Comparisons & Health (NCLC 3–4)",
            description = "Form the imparfait, contrast background vs action with PC, use depuis/pendant/il y a, compare accurately & talk health.",
            trophyTitle = "Montmartre Heritage Laurel",
            lessons = listOf(
                CurriculumLesson(
                    id = "a2_u2_l1",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 1,
                    title = "L'Imparfait: Childhood & Ongoing Habits",
                    subtitle = "Nous-stem + -ais/-ais/-ait/-ions/-iez/-aient & être (ét-)",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Quand j'étais petit(e), j'habitais à la campagne.", "When I was little, I used to live in the countryside.", "/kɑ̃ ʒe.tɛ pə.ti/", "Take the 'nous' present stem (habit-ons → habit-) and add -ais, -ais, -ait, -ions, -iez, -aient!"),
                        StudyCard("ÊTRE is the ONLY irregular imparfait stem: j'étais, tu étais, il était, nous étions.", "All other French verbs use their nous present stem!", "/ʒe.tɛ nu.z‿e.tjɔ̃/", "Even avoir (av-ons → j'avais), faire (fais-ons → je faisais), aller (j'allais) follow the rule!"),
                        StudyCard("Pronunciation golden trick: je faisais (/fə.zɛ/)!", "Spelling 'ai' in faisais sounds like /ə/ (just like nous faisons)!", "/ʒə fə.zɛ/", "Notice -ais, -ait, and -aient ALL sound identical (/ɛ/)."),
                        StudyCard("Nous finissions tôt ; vous preniez le bus tous les matins.", "We used to finish early; you used to take the bus every morning.", "/nu fi.ni.sjɔ̃/", "-IR verbs keep -iss- from finissons → finissions."),
                        StudyCard("Nous mangions souvent dehors ; nous commencions à 8h.", "We often ate outside; we started at 8.", "/nu mɑ̃.ʒjɔ̃/", "Only add extra -e-/-ç- before 'a' (je mangeais, tu commençais), NOT before 'i' (nous mangions)!"),
                        StudyCard("À l'époque, il n'y avait pas de smartphones.", "Back then, there weren't any smartphones.", "/il nja.vɛ pa/", "Il y avait = there was / there were (background state)."),
                        StudyCard("Avant, je lisais beaucoup ; aujourd'hui je préfère les podcasts.", "Before, I used to read a lot; today I prefer podcasts.", "/a.vɑ̃ ʒə li.zɛ/", "Time cues for imparfait: autrefois, avant, à l'époque, tous les étés, d'habitude."),
                        StudyCard("Il faisait doux et le ciel était tout bleu.", "The weather was mild and the sky was completely blue.", "/il fə.zɛ du/", "Descriptions, weather, age, feelings, and scenery in the past use IMPARFAIT.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l1_q1", QuestionKind.FILL_BLANK, "Build imparfait from 'nous prenons': « Autrefois, je ___ le tramway. »", null, listOf("prenais", "prendais", "prenais-t", "ai pris"), 0, "Drop -ons from prenons → pren- + -ais = prenais."),
                        AssessmentQuestion("a2_u2_l1_q2", QuestionKind.FILL_BLANK, "Soft g spelling rule in imparfait: « Quand elle était jeune, elle ___ beaucoup de fruits. » (manger)", null, listOf("mangeait", "mangait", "mangeaient", "mangions"), 0, "Keep 'e' before -ait to keep soft /ʒ/: mangeait."),
                        AssessmentQuestion("a2_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to Granddad's memory:", "À l'époque, il n'y avait pas d'autoroute et nous voyagions en train à vapeur.", listOf("Back then there were no highways and they traveled by steam train.", "They drove fast cars on weekends.", "Trains were already electric back then.", "He hated traveling as a child."), 0, "Il n'y avait pas = there were no; voyagions = used to travel."),
                        AssessmentQuestion("a2_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which verb is the SOLE irregular stem in the entire imparfait tense?", null, listOf("être (ét-)", "avoir (av-)", "aller (all-)", "faire (fais-)"), 0, "Être is the single exception (j'étais, nous étions)."),
                        AssessmentQuestion("a2_u2_l1_q5", QuestionKind.FILL_BLANK, "Complete 'we used to study': « Au lycée, nous ___ ensemble. » (étudier)", null, listOf("étudiions", "étudions", "étudiaions", "étudiiez"), 0, "Stem étudi- + -ions = double i (étudiions)!"),
                        AssessmentQuestion("a2_u2_l1_q6", QuestionKind.FILL_BLANK, "Conjugate vouloir in imparfait: « Petit, il ___ devenir pilote. »", null, listOf("voulait", "veulait", "voulut", "voudrait"), 0, "Nous voulons → voul- → voulait."),
                        AssessmentQuestion("a2_u2_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the weather scene:", "Ce jour-là, il faisait froid et la rue était déserte.", listOf("That day it was cold and the street was empty.", "It was sunny and crowded.", "She put on sunglasses.", "A parade started at noon."), 0, "Faisait + était describe past scenery/weather."),
                        AssessmentQuestion("a2_u2_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Which time clue typically triggers the imparfait?", null, listOf("Autrefois / Tous les samedis", "Soudain", "À 14h15 précises hier", "Tout à coup"), 0, "Habitual/repeated markers signal imparfait.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u2_l2",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 2,
                    title = "Passé Composé vs Imparfait Together",
                    subtitle = "Background scene + sudden interruption, meaning shifts",
                    xpReward = 50,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Je dormais paisiblement quand le téléphone a sonné.", "I was sleeping peacefully when the phone rang.", "/ʒə dɔʁ.mɛ ... a sɔ.ne/", "Ongoing background action (imparfait) interrupted by a sudden event (passé composé)!"),
                        StudyCard("Il pleuvait fort, alors j'ai pris un taxi.", "It was raining hard, so I took a taxi.", "/il plø.vɛ fɔʁ/", "Condition/reason in background = imparfait; resulting action = passé composé."),
                        StudyCard("Pendant que je cuisinais, Pierre a mis la table.", "While I was cooking, Pierre set the table.", "/pɑ̃.dɑ̃ kə/", "Pendant que often pairs simultaneous ongoing scenes OR an ongoing backdrop + action."),
                        StudyCard("Hier, j'ai travaillé de 9h à 17h (completed block!).", "Yesterday, I worked from 9 to 5.", "/ʒɛ tʁa.va.je/", "Even a long past action takes PASSÉ COMPOSÉ if it has clear start/end boundaries!"),
                        StudyCard("Savoir shift: Je le savais (I knew it) vs J'ai su la vérité (I found out).", "State vs moment of realization.", "/ʒə lə sa.vɛ vs ʒɛ sy/", "Connaître: Je la connaissais (knew her) vs Je l'ai connue en 2020 (met her)."),
                        StudyCard("Vouloir shift: Je voulais partir (wanted) vs J'ai voulu essayer (tried).", "Ongoing desire vs decisive attempt / refusal (n'a pas voulu).", "/ʒə vu.lɛ vs ʒɛ vu.ly/", "Il n'a pas voulu = he refused!"),
                        StudyCard("Pouvoir shift: Je pouvais venir (was able) vs J'ai pu finir (managed to).", "General ability vs specific accomplishment.", "/ʒə pu.vɛ vs ʒɛ py/", "Elle n'a pas pu ouvrir = she failed to open it."),
                        StudyCard("D'habitude je prenais le bus, mais ce matin-là j'ai marché.", "Usually I took the bus, but that morning I walked.", "/mə sɛ ma.tɛ̃ la/", "Habit (imparfait) vs one-time exception (passé composé).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l2_q1", QuestionKind.FILL_BLANK, "Background + interruption: « Nous ___ dans le jardin quand la pluie ___. »", null, listOf("dînions / a commencé", "avons dîné / commençait", "dînions / commençait", "avons dîné / a commencé"), 0, "Ongoing dinner (imparfait) interrupted by rain starting (PC)."),
                        AssessmentQuestion("a2_u2_l2_q2", QuestionKind.FILL_BLANK, "Bounded time block: « L'année dernière, je ___ en Belgique pendant trois mois. » (vivre)", null, listOf("ai vécu", "vivais", "suis vécu", "vis"), 0, "Bounded duration (pendant 3 mois, completed) takes passé composé: j'ai vécu."),
                        AssessmentQuestion("a2_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the detective's note:", "Comme la porte était ouverte, le gardien a appelé la police tout de suite.", listOf("Since the door was open, the guard immediately called police.", "The guard forgot to lock the door.", "Police arrived while he was opening the door.", "The door couldn't be opened."), 0, "Description (était ouverte) + sudden action (a appelé)."),
                        AssessmentQuestion("a2_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Meaning shift: « J'ai connu Claire à Montréal en 2019 » means:", null, listOf("I met Claire for the first time in Montreal in 2019.", "I already knew Claire well.", "I lived with Claire.", "I recognized Claire from afar."), 0, "Passé composé of connaître means 'met for the first time'."),
                        AssessmentQuestion("a2_u2_l2_q5", QuestionKind.FILL_BLANK, "Meaning shift: « Mon collègue ___ signer ce contrat risqué. » (refused)", null, listOf("n'a pas voulu", "ne voulait pas toujours", "n'a pas su", "pouvait"), 0, "Ne pas vouloir in PC means to refuse at a specific moment."),
                        AssessmentQuestion("a2_u2_l2_q6", QuestionKind.FILL_BLANK, "Habit vs exception: « En général je ___ à 7h, mais hier je ___ à 9h. »", null, listOf("me levais / me suis réveillé", "me suis levé / me réveillais", "me lève / me réveillais", "me levais / me réveille"), 0, "General past habit (imparfait) vs one-time exception (PC)."),
                        AssessmentQuestion("a2_u2_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to Leo:", "Au moment où je sortais de l'immeuble, j'ai su que j'avais gagné le prix.", listOf("Just as he was stepping out, he learned he won the prize.", "He knew about the prize all week.", "He lost his keys inside.", "He left before hearing the news."), 0, "J'ai su = I found out / learned."),
                        AssessmentQuestion("a2_u2_l2_q8", QuestionKind.MULTIPLE_CHOICE, "When you say « Finalement j'ai pu réserver la dernière place », you mean:", null, listOf("I succeeded in / managed to book the last seat.", "I always could book easily.", "I wanted to cancel.", "Seats were sold out."), 0, "Pouvoir in PC = succeeded in / managed to.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u2_l3",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 3,
                    title = "Time Prepositions: Depuis, Pendant, Pour, Il y a",
                    subtitle = "Still ongoing vs completed duration vs future intention",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("J'apprends le français depuis deux ans (still learning now!).", "I have been learning French for two years.", "/də.pɥi dø.z‿ɑ̃/", "CRITICAL RULE: Ongoing action up to NOW uses PRESENT tense + depuis (NOT passé composé)!"),
                        StudyCard("Depuis quand habitez-vous à Ottawa ? — Depuis janvier 2024.", "How long have you lived in Ottawa? — Since Jan 2024.", "/də.pɥi kɑ̃/", "Depuis works with both durations (deux ans) and starting points (lundi, 2020)."),
                        StudyCard("Ça fait trois heures qu'on attend le bus !", "We've been waiting for the bus for three hours!", "/sa fɛ tʁwa.z‿œʁ/", "Spoken equivalent of depuis: Ça fait + duration + que + present."),
                        StudyCard("J'ai étudié à Lyon pendant six mois (finished period!).", "I studied in Lyon for six months.", "/pɑ̃.dɑ̃ si mwa/", "Use PENDANT for completed past (or future) durations—never for actions continuing into now!"),
                        StudyCard("Je pars à Québec pour trois semaines (intended future duration!).", "I am going to Quebec for three weeks.", "/puʁ tʁwa sə.mɛn/", "Use POUR after movement/stay verbs (partir, venir, prêter) for planned duration ahead."),
                        StudyCard("Le train arrive dans dix minutes (in X time from now).", "The train arrives in 10 minutes.", "/dɑ̃ di mi.nyt/", "DANS + duration = future countdown; EN + duration = speed to complete something."),
                        StudyCard("Il a lu ce roman en deux jours (took 2 days to finish!).", "He read this novel in two days.", "/ɑ̃ dø ʒuʁ/", "Compare: Je pars dans 2 jours (2 days from now) vs J'ai fini en 2 jours (speed)!"),
                        StudyCard("Nous sommes arrivés à Paris il y a trois jours (3 days ago).", "We arrived in Paris 3 days ago.", "/il j‿a tʁwa ʒuʁ/", "IL Y A + duration + past tense = ago.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l3_q1", QuestionKind.FILL_BLANK, "Ongoing into the present: « Nous ___ dans cet immeuble depuis cinq ans. » (habiter)", null, listOf("habitons", "avons habité", "habiterons", "habitions"), 0, "Action started in the past and continuing now takes PRESENT tense + depuis!"),
                        AssessmentQuestion("a2_u2_l3_q2", QuestionKind.FILL_BLANK, "Speed to finish a task: « Bravo, tu as préparé ce dossier ___ une heure ! »", null, listOf("en", "dans", "depuis", "il y a"), 0, "En + duration expresses how fast something was completed."),
                        AssessmentQuestion("a2_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to Nadia's itinerary:", "Je suis arrivée à Lyon il y a deux jours et je reste ici pour une semaine.", listOf("Arrived two days ago; staying for one week.", "Has lived in Lyon for two years.", "Leaves in two days for a month.", "Stayed a year ago."), 0, "Il y a 2 jours = 2 days ago; pour 1 semaine = intended stay."),
                        AssessmentQuestion("a2_u2_l3_q4", QuestionKind.FILL_BLANK, "Completed past duration: « Il a neigé sans arrêt ___ trois heures hier. »", null, listOf("pendant", "depuis", "dans", "en"), 0, "Completed past block → pendant."),
                        AssessmentQuestion("a2_u2_l3_q5", QuestionKind.FILL_BLANK, "Future countdown: « Le vol atterrit ___ vingt minutes ! »", null, listOf("dans", "en", "il y a", "depuis"), 0, "Dans + time = in X minutes from now."),
                        AssessmentQuestion("a2_u2_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Spoken French equivalent of « J'attends depuis vingt minutes »:", null, listOf("Ça fait vingt minutes que j'attends.", "Il y a vingt minutes que j'ai attendu.", "Pendant vingt minutes j'attends.", "Pour vingt minutes j'attends."), 0, "Ça fait + duration + que + present!"),
                        AssessmentQuestion("a2_u2_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to Tom:", "Ça fait quatre mois que je suis un cours intensif de français.", listOf("Has been taking an intensive French course for 4 months.", "Finished a 4-month course last year.", "Starts a course in 4 months.", "Takes 4 hours to commute."), 0, "Ça fait...que + present = ongoing duration."),
                        AssessmentQuestion("a2_u2_l3_q8", QuestionKind.FILL_BLANK, "Planned future stay: « Mon frère part au Sénégal ___ un an. »", null, listOf("pour", "depuis", "il y a", "en"), 0, "Partir pour + planned duration.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u2_l4",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 4,
                    title = "Comparatives & Superlatives Mastery",
                    subtitle = "Plus/moins/aussi...que, meilleur vs mieux & le plus de",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Le TGV est plus rapide que le bus, mais aussi cher que l'avion.", "The TGV is faster than the bus, yet as pricey as flying.", "/ply ʁa.pid kə/", "Adjectives/adverbs: plus / moins / aussi + adj + QUE."),
                        StudyCard("Cette rue est moins bruyante que le boulevard.", "This street is less noisy than the boulevard.", "/mwɛ̃ bʁɥi.jɑ̃t/", "Keep agreement on the adjective with the subject (rue → bruyante)."),
                        StudyCard("Adjective trap: Ce restaurant est MEILLEUR que l'autre (NOT *plus bon*!).", "Better (adjective) = meilleur(e)(s)!", "/me.jœʁ/", "Bon → meilleur (never *plus bon*); Mauvais → pire / plus mauvais."),
                        StudyCard("Adverb trap: Tu parles MIEUX français maintenant (NOT *plus bien*!).", "Better (adverb) = mieux!", "/mjø/", "Bien → mieux (adverb modifying a verb); Bon → meilleur (adj modifying a noun)."),
                        StudyCard("Compare nouns: Il a plus DE patience, autant DE temps, moins D'erreurs.", "More, as much, fewer + DE + noun.", "/o.tɑ̃ də/", "CRITICAL: Nouns use AUTANT DE (not *aussi*!) and always add DE!"),
                        StudyCard("Compare verbs: Elle travaille autant que moi ; il lit plus que toi.", "More than / as much as / less than after verbs.", "/tʁa.vaj o.tɑ̃ kə/", "With verbs, use plus que, moins que, autant que."),
                        StudyCard("Superlative: C'est le meilleur film de l'année / la ville la plus animée.", "The best movie of the year / the liveliest city.", "/la ply.z‿a.ni.me/", "Superlative puts le/la/les before plus/moins—and always uses DE ('in/of' the world)!"),
                        StudyCard("Mon quartier est de plus en plus populaire.", "My neighborhood is more and more popular.", "/də ply.z‿ɑ̃ ply/", "De plus en plus = increasingly; de moins en moins = less and less.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l4_q1", QuestionKind.FILL_BLANK, "Adjective vs adverb: « Ce café est ___ que l'autre, et le serveur travaille ___. »", null, listOf("meilleur / mieux", "mieux / meilleur", "plus bon / plus bien", "meilleur / plus bon"), 0, "Café (noun) takes meilleur; travaille (verb) takes mieux!"),
                        AssessmentQuestion("a2_u2_l4_q2", QuestionKind.FILL_BLANK, "Compare two nouns equally: « Tu as ___ travail que moi cette semaine. »", null, listOf("autant de", "aussi de", "autant", "aussi"), 0, "Equality with nouns requires autant de (never aussi!)."),
                        AssessmentQuestion("a2_u2_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the city comparison:", "Montréal est la ville la plus abordable du pays, même si les hivers sont plus froids.", listOf("Montreal is the most affordable city in the country, though winters are colder.", "Montreal is the most expensive city.", "Winters are warmer than anywhere.", "He dislikes living in Canada."), 0, "La plus abordable + du pays."),
                        AssessmentQuestion("a2_u2_l4_q4", QuestionKind.FILL_BLANK, "Superlative 'in the world': « C'est le plus grand musée ___ monde ! »", null, listOf("du", "dans le", "au", "sur le"), 0, "Superlative 'in/of' ALWAYS takes de (+ le = du)!"),
                        AssessmentQuestion("a2_u2_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free feminine superlative:", null, listOf("Voici l'actrice la plus connue de France.", "Voici l'actrice plus connue en France.", "Voici la plus connue actrice dans France.", "Voici l'actrice le plus connue."), 0, "Repeat the article 'la' before 'plus connue' when it follows the noun!"),
                        AssessmentQuestion("a2_u2_l4_q6", QuestionKind.FILL_BLANK, "Progressive change: « Les loyers deviennent ___ élevés. » (more and more)", null, listOf("de plus en plus", "plus que plus", "autant en autant", "toujours plus de"), 0, "De plus en plus = more and more."),
                        AssessmentQuestion("a2_u2_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Sara's progress:", "Grâce à la pratique quotidienne, je comprends beaucoup mieux les infos qu'avant.", listOf("Understands the news much better than before thanks to daily practice.", "Reads more books than friends.", "Works fewer hours now.", "Prefers morning radio."), 0, "Comprends mieux = understand better."),
                        AssessmentQuestion("a2_u2_l4_q8", QuestionKind.MULTIPLE_CHOICE, "Plural feminine form of 'better' (les meilleures):", null, listOf("Ces pommes sont meilleures que celles du marché.", "Ces pommes sont meilleurs.", "Ces pommes sont mieux.", "Ces pommes sont plus bonnes."), 0, "Pommes is f.pl. → meilleures.")
                    )
                ),
                CurriculumLesson(
                    id = "a2_u2_l5",
                    unitId = "a2_u2",
                    cefr = CefrLevel.A2,
                    orderInUnit = 5,
                    title = "Doctor, Health Care & Lifestyle",
                    subtitle = "Symptômes, carte Vitale, mutuelle & habitudes saines",
                    xpReward = 45,
                    plumeReward = 18,
                    studyCards = listOf(
                        StudyCard("Je me sens faible, j'ai des vertiges et je n'arrive pas à dormir.", "I feel weak, I feel dizzy, and I can't sleep.", "/ʒə mə sɑ̃ fɛbl/", "Se sentir + adj = to feel physically/emotionally."),
                        StudyCard("Le médecin m'a examiné et m'a prescrit des analyses de sang.", "The doctor examined me and prescribed blood tests.", "/pʁɛs.kʁi/", "Prescrire → j'ai prescrit; analyser → des analyses."),
                        StudyCard("Avez-vous votre carte Vitale et votre carte de mutuelle ?", "Do you have your health card and supplemental insurance?", "/kaʁt vi.tal/", "In France, Sécurité sociale (carte Vitale) + mutuelle cover healthcare costs."),
                        StudyCard("Prenez un rendez-vous chez le kiné ou l'ophtalmologue.", "Book an appointment with the physical therapist or eye doctor.", "/lɔf.tal.mɔ.lɔɡ/", "Short everyday names: le généraliste (GP), le kiné, l'ophtalmo, le dentiste."),
                        StudyCard("Il est tombé en faisant du vélo et s'est cassé le poignet.", "He fell while biking and broke his wrist.", "/sɛ ka.se lə pwa.ɲɛ/", "Se casser le bras/la jambe = break one's arm/leg."),
                        StudyCard("Pour rester en bonne santé, il faut manger équilibré.", "To stay healthy, one must eat balanced meals.", "/ɑ̃ bɔn sɑ̃.te/", "Être en forme / en bonne santé = to be fit/healthy."),
                        StudyCard("J'ai arrêté de fumer et je réduis le stress grâce au sport.", "I quit smoking and I'm cutting stress thanks to exercise.", "/ʒɛ a.ʁɛ.te də fy.me/", "Arrêter DE + infinitive = stop doing something."),
                        StudyCard("En cas d'urgence en France ou Europe, appelez le 15 (SAMU) ou le 112.", "In a medical emergency in France/Europe, call 15 or 112.", "/ɑ̃ ka dyʁ.ʒɑ̃s/", "Practical civic knowledge tested in residency & DELF exams!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("a2_u2_l5_q1", QuestionKind.MULTIPLE_CHOICE, "In France, what is « la carte Vitale »?", null, listOf("The national public health insurance card", "A gym membership card", "A driver's license", "A transit pass"), 0, "Carte Vitale identifies you to French health insurance."),
                        AssessmentQuestion("a2_u2_l5_q2", QuestionKind.FILL_BLANK, "Express breaking a bone: « Julie ___ la cheville au ski. » (se casser)", null, listOf("s'est cassé", "s'est cassée", "a cassée", "est cassé"), 0, "Body part 'la cheville' comes AFTER verb → s'est cassé (invariable)!"),
                        AssessmentQuestion("a2_u2_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the clinic reception:", "Le docteur Bernard vous recevra dans dix minutes ; préparez votre ordonnance et votre carte Vitale.", listOf("Dr. Bernard will see you in 10 minutes; prepare prescription and health card.", "Clinic is closed until Monday.", "Blood tests cost 50 euros cash.", "Call 112 for an ambulance."), 0, "Vous recevra = will see/receive you."),
                        AssessmentQuestion("a2_u2_l5_q4", QuestionKind.FILL_BLANK, "Preposition after arrêter: « Il a arrêté ___ boire du soda. »", null, listOf("de", "à", "pour", "en"), 0, "Arrêter DE + infinitive = stop doing something."),
                        AssessmentQuestion("a2_u2_l5_q5", QuestionKind.MULTIPLE_CHOICE, "What is « un médecin généraliste »?", null, listOf("A primary care / general practitioner", "A hospital surgeon", "A pharmacist", "A dentist"), 0, "Le généraliste is your primary family doctor."),
                        AssessmentQuestion("a2_u2_l5_q6", QuestionKind.FILL_BLANK, "Feelings verb: « Depuis ce matin, je ___ beaucoup mieux. » (se sentir)", null, listOf("me sens", "sens moi", "me suis", "ressens à"), 0, "Se sentir bien/mieux = to feel well/better."),
                        AssessmentQuestion("a2_u2_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the wellness coach:", "Dormir huit heures par nuit et marcher trente minutes améliorent vraiment la santé.", listOf("Sleeping 8 hours and walking 30 min really improve health.", "Skip breakfast to save time.", "Only gym weightlifting helps health.", "Coffee replaces sleep."), 0, "Améliorer = to improve."),
                        AssessmentQuestion("a2_u2_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Which French emergency number directly connects to SAMU medical dispatch?", null, listOf("15 (or EU 112)", "911", "999", "000"), 0, "15 = SAMU medical, 17 = Police, 18 = Fire, 112 = EU emergency.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("a2_u2_rev_1", QuestionKind.FILL_BLANK, "Imparfait of être/faire: « Quand j'___ enfant, il ___ toujours chaud en juillet. »", null, listOf("étais / faisait", "ai été / a fait", "étais / a fait", "suis / fait"), 0, "Ongoing past age & weather use imparfait."),
                AssessmentQuestion("a2_u2_rev_2", QuestionKind.FILL_BLANK, "Scene + interruption: « Elle ___ sa valise quand le taxi ___. »", null, listOf("fermait / est arrivé", "a fermé / arrivait", "ferme / est arrivé", "fermait / arrivait"), 0, "Background imparfait + sudden PC."),
                AssessmentQuestion("a2_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to Nadia:", "Ça fait cinq ans que j'habite à Bordeaux et cette ville est bien meilleure pour mon travail.", listOf("Has lived in Bordeaux 5 years; it's much better for work.", "Lived there 5 years ago.", "Moves away in 5 months.", "Prefers Paris over Bordeaux."), 0, "Ça fait...que + present; meilleure = better (f.)."),
                AssessmentQuestion("a2_u2_rev_4", QuestionKind.FILL_BLANK, "Ongoing duration tense: « Ils ___ le piano depuis trois ans. » (apprendre)", null, listOf("apprennent", "ont appris", "apprendront", "apprenaient"), 0, "Action continuing into present uses present + depuis."),
                AssessmentQuestion("a2_u2_rev_5", QuestionKind.FILL_BLANK, "Comparative trap: « Ce roman est ___ que le film, et l'auteur écrit ___. »", null, listOf("meilleur / mieux", "mieux / meilleur", "plus bon / plus bien", "bon / bien"), 0, "Adj meilleur vs adv mieux."),
                AssessmentQuestion("a2_u2_rev_6", QuestionKind.FILL_BLANK, "Noun equality: « Aujourd'hui, j'ai ___ réunions que toi. »", null, listOf("autant de", "aussi de", "autant", "aussi"), 0, "Autant de + noun."),
                AssessmentQuestion("a2_u2_rev_7", QuestionKind.FILL_BLANK, "Completed duration vs future: « Il a neigé ___ deux heures, mais le soleil revient ___ dix minutes. »", null, listOf("pendant / dans", "depuis / en", "pour / il y a", "en / pendant"), 0, "Completed block = pendant; future countdown = dans."),
                AssessmentQuestion("a2_u2_rev_8", QuestionKind.MULTIPLE_CHOICE, "Which sentence shows an accurate meaning shift in Passé Composé?", null, listOf("J'ai su la nouvelle ce matin = I found out the news this morning.", "Je savais la nouvelle = I found out suddenly.", "J'ai connu Claire = I knew her for years.", "Il n'a pas voulu = He was sleeping."), 0, "J'ai su = realized/learned at a specific moment.")
            )
        )
    )
}
