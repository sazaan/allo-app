package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchC2ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c2_u3",
            cefr = CefrLevel.C2,
            orderInLevel = 3,
            title = "Unit 25 • La Francophonie Mondiale & Living Rhythm (NCLC 12)",
            description = "Navigate Québec, Swiss, Belgian, Maghrebi & African Francophone varieties plus rapid spoken ellipsis.",
            trophyTitle = "Francophonie Sans Frontières Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "c2_u3_l1",
                    unitId = "c2_u3",
                    cefr = CefrLevel.C2,
                    orderInUnit = 1,
                    title = "Québécois & Canadian French Mastery",
                    subtitle = "Courriel, cégep, magasiner, fin de semaine, -tu question",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("As-tu reçu mon courriel pour la fin de semaine ?", "Did you receive my email for the weekend?", "/a.ty ʁə.sy/", "TEF Canada & Québec: courriel (= email), fin de semaine (= weekend), magasiner (= shop)!"),
                        StudyCard("Elle étudie au cégep avant d'entrer à l'université.", "She studies at cégep (pre-university college) before university.", "/se.ʒɛp/", "Cégep = unique Québec post-secondary college; baccalauréat = bachelor's degree (NOT high school exam!)."),
                        StudyCard("C'est-tu loin de la station de métro ?", "Is it far from the metro station? (Spoken QC '-tu' yes/no particle)", "/sɛ.ty lwɛ̃/", "Note: '-tu' after verb is NOT 'you'—it marks a warm informal yes/no question ('Ça va-tu?')."),
                        StudyCard("Il fait frette dehors, mets ta tuque et tes mitaines !", "It's freezing outside, put on your beanie and mittens!", "/il fɛ fʁɛt/", "Québec seasonal words: tuque (knit hat), poudrerie (blowing snow), dépanneur (corner store)."),
                        StudyCard("Les repas Québec : déjeuner (morning), dîner (lunch), souper (dinner)!", "Meals in Québec (and Belgium/Switzerland!): breakfast/lunch/dinner.", "/de.ʒœ.ne... su.pe/", "Crucial TCF/TEF Listening trap: 'On dîne à midi' = We're having lunch at noon!"),
                        StudyCard("Le stationnement incitatif facilite le navettage.", "Park-and-ride lots ease commuting.", "/sta.sjɔn.mɑ̃/", "OQLF terminology favors French coinages over English loans: balado (podcast), égoportrait (selfie)!"),
                        StudyCard("La mairesse a salué la mobilisation citoyenne.", "The (female) mayor praised citizen mobilization.", "/la mɛ.ʁɛs/", "Canadian & Belgian French pioneered natural feminine job titles early (mairesse, professeure, écrivaine)."),
                        StudyCard("Bienvenue ! (= You're welcome!) after Merci.", "In Québec, 'Bienvenue !' commonly replies to 'Merci !'", "/bjɛ̃.və.ny/", "Metropolitan France says 'De rien / Je vous en prie'; Québec warmly adds 'Bienvenue !'.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u3_l1_q1", QuestionKind.MULTIPLE_CHOICE, "In a Canadian/Québec radio clip, when someone says « Nous dînerons vers midi et souperons à 19 h », what are the meals?", null, listOf("Lunch around noon and dinner at 7 PM", "Dinner at noon and midnight snack", "Breakfast at noon", "Two dinners"), 0, "Déjeuner / dîner / souper in Québec, Belgium & Switzerland align with breakfast/lunch/dinner!"),
                        AssessmentQuestion("c2_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "What is « un dépanneur » in Montreal?", null, listOf("A neighborhood convenience store", "A car mechanic only", "A post office", "A subway pass"), 0, "Classic everyday Québec noun."),
                        AssessmentQuestion("c2_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the Québec colleague:", "Je vais enregistrer un balado sur le télétravail dès cette fin de semaine.", listOf("I'll record a podcast on remote work this very weekend.", "I'll go for a walk on Monday.", "I'm buying shoes at the mall.", "I'm quitting remote work."), 0, "Balado = podcast; fin de semaine = weekend."),
                        AssessmentQuestion("c2_u3_l1_q4", QuestionKind.MULTIPLE_CHOICE, "In spoken Québec French, what does « Tu viens-tu demain ? » mean?", null, listOf("Are you coming tomorrow? (-tu is a yes/no question particle)", "You are killing tomorrow", "Come alone tomorrow", "Why didn't you come?"), 0, "Verbal particle '-tu' turns statements into yes/no questions."),
                        AssessmentQuestion("c2_u3_l1_q5", QuestionKind.FILL_BLANK, "OQLF standard French in Canada for 'to go shopping': « J'aime ___ au centre-ville. »", null, listOf("magasiner", "stationner", "souper", "clavarder"), 0, "Magasiner = go shopping (clavarder = chat online)."),
                        AssessmentQuestion("c2_u3_l1_q6", QuestionKind.MULTIPLE_CHOICE, "If a Québécois clerk replies « Bienvenue ! » right after you say « Merci beaucoup ! », they mean:", null, listOf("You're welcome!", "Come inside again!", "Goodbye forever!", "Please pay twice."), 0, "Calqued politely on 'You're welcome' as standard Québec usage."),
                        AssessmentQuestion("c2_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the education announcement:", "Après son cégep en sciences humaines, Maya entame son baccalauréat à l'Université Laval.", listOf("After her pre-university cégep, Maya is starting her bachelor's degree at Laval.", "Maya is failing high school.", "Maya is taking the French lycée bac exam.", "Laval closed its humanities faculty."), 0, "Baccalauréat in Québec = 3–4 year university bachelor's degree!"),
                        AssessmentQuestion("c2_u3_l1_q8", QuestionKind.FILL_BLANK, "Complete with Québec winter attire: « N'oublie pas ta ___ pour couvrir tes oreilles ! »", null, listOf("tuque", "soupe", "balado", "mitaine"), 0, "La tuque = warm knit winter hat.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u3_l2",
                    unitId = "c2_u3",
                    cefr = CefrLevel.C2,
                    orderInUnit = 2,
                    title = "Belgian & Swiss Francophone Varieties",
                    subtitle = "Septante, nonante, savoir vs pouvoir, natel, guindaille",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Septante (70) • Huitante / Octante (80 in Switzerland) • Nonante (90).", "Logical base-10 numbers used across Belgium & Switzerland!", "/sɛp.tɑ̃t/ • /nɔ.nɑ̃t/", "Belgium uses septante (70), quatre-vingts (80), nonante (90); Western Switzerland adds huitante (80)!"),
                        StudyCard("Tu sais me passer le dossier ? (BE = Tu peux / Are you able right now?)", "In Belgian French, 'savoir' frequently substitutes for 'pouvoir' (physical ability)!", "/ty sɛ mə pa.se/", "Listening insight: 'Je ne sais pas venir ce soir' = I can't make it tonight!"),
                        StudyCard("Envoie-moi un message sur mon natel (CH) / GSM (BE).", "Swiss 'natel' & Belgian 'GSM' = mobile phone (France: portable / QC: cellulaire).", "/na.tɛl/", "Essential Francophone vocabulary parity!"),
                        StudyCard("La farde (BE: folder) • Le classeur (FR) • Le pistolet (BE: crispy round bread roll).", "Belgian daily words: farde, aubette (bus shelter), minerval (university tuition).", "/la faʁd/", "Don't be startled if someone orders a 'pistolet au fromage' in Brussels!"),
                        StudyCard("En Suisse romande : action (special discount) • bancomat (ATM) • panosse (mop).", "Swiss French terms: en action (on sale), service des automobiles.", "/ɑ̃.n‿ak.sjɔ̃/", "Also notice Swiss 'déjeuner/dîner/souper' matches Québec and Belgium!"),
                        StudyCard("Oufti ! (Liège expression of surprise) • Une fois ! (Belgian intensifying tag).", "Regional flavor: 'Viens voir une fois' = Come have a look!", "/yn fwa/", "Belgian 'une fois' softens an imperative cleanly (never confuse with literal 'one time')."),
                        StudyCard("Le bourgmestre (BE) / Le syndic (CH) = le maire (FR).", "Mayor titles vary across Europe's Francophonie: bourgmestre / syndic / maire.", "/buʁɡ.mɛstʁ/", "High-value civic awareness for DALF C2 press readings."),
                        StudyCard("Santé & administration : la mutuelle (BE), la caisse-maladie (CH), la sécu (FR).", "Healthcare coverage names across French-speaking Europe.", "/kɛs ma.la.di/", "Recognizing institutional terms unlocks real press audio.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "In a Swiss radio news report, « Huitante-quatre pour cent des votants » equals:", null, listOf("84% (quatre-vingt-quatre)", "74%", "94%", "48%"), 0, "Septante = 70, huitante = 80, nonante = 90."),
                        AssessmentQuestion("c2_u3_l2_q2", QuestionKind.MULTIPLE_CHOICE, "If a Belgian colleague says « Désolé, je ne sais pas ouvrir cette fenêtre, elle est bloquée », they mean:", null, listOf("I cannot physically open it (BE uses savoir for pouvoir)", "I don't know what a window is", "I refuse to open it", "I opened it earlier"), 0, "Classic Belgian usage substituting savoir for pouvoir."),
                        AssessmentQuestion("c2_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the Geneva announcement:", "Les abonnés peuvent désormais renouveler leur carte directement depuis leur natel.", listOf("Subscribers can now renew their pass directly from their mobile phone.", "Subscribers must mail paper forms.", "The Swiss office closed its website.", "Only landlines are accepted."), 0, "Natel = Swiss French for smartphone/cell phone."),
                        AssessmentQuestion("c2_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "In Brussels press articles, who is « le bourgmestre »?", null, listOf("The mayor of the municipality", "The head baker", "The federal prime minister", "The transit union leader"), 0, "Bourgmestre = Belgian mayor."),
                        AssessmentQuestion("c2_u3_l2_q5", QuestionKind.FILL_BLANK, "Calculate in Belgian French: « Vingt-cinq plus septante égale ___ . »", null, listOf("nonante-cinq", "quatre-vingts", "soixante-cinq", "cent cinq"), 0, "25 + 70 = 95 = nonante-cinq!"),
                        AssessmentQuestion("c2_u3_l2_q6", QuestionKind.MULTIPLE_CHOICE, "What is « un produit en action » in a Swiss supermarket?", null, listOf("An item on promotional sale", "A theatrical play", "A recalled product", "A handmade item"), 0, "En action = en promotion / en solde."),
                        AssessmentQuestion("c2_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the Brussels office note:", "Déposez les justificatifs dans la farde bleue avant dix-sept heures, s'il vous plaît.", listOf("Please place the receipts in the blue folder before 5 PM.", "Throw away the blue envelope.", "Leave receipts at the bus stop.", "Bring bread rolls at 5 PM."), 0, "Une farde = a folder/binder in Belgium."),
                        AssessmentQuestion("c2_u3_l2_q8", QuestionKind.FILL_BLANK, "Complete the Belgian friendly imperative softener: « Regarde ___ ce graphique ! »", null, listOf("une fois", "trois fois", "zéro fois", "maintenant fois"), 0, "'Regarde une fois' = Just take a look.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u3_l3",
                    unitId = "c2_u3",
                    cefr = CefrLevel.C2,
                    orderInUnit = 3,
                    title = "Maghrebi & West African Francophonie",
                    subtitle = "Vivacity, proverbs, creative coinages & global voices",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("La Francophonie dépasse 320 millions de locuteurs sur cinq continents.", "Francophonie spans 320M+ speakers across five continents, led demographically by Africa.", "/la fʁɑ̃.kɔ.fɔ.ni/", "Cultural reality: over 60% of daily French speakers live outside Europe!"),
                        StudyCard("En Afrique francophone : 'ambianceur', 'griot', 'maquis' (open-air eatery), 'tontine'.", "Expressive West/Central African French enriches standard vocabulary.", "/tɔ̃.tin/", "Une tontine = community savings circle; un maquis (Côte d'Ivoire) = lively local restaurant."),
                        StudyCard("Le français d'Afrique invente avec verve : 'essencerie' (gas station), 'taximan', 'cadencer'.", "Creative derivation (-erie, -er) follows pure French morphology cleanly!", "/e.sɑ̃s.ʁi/", "Just like boulangerie, essencerie is transparently French and expressive!"),
                        StudyCard("Au Maghreb : code-switching fluide, lexique méditerranéen & plume littéraire majeure.", "Maghrebi authors (Ben Jelloun, Kateb Yacine, Djebar) reshaped modern French prose.", "/ma.ɡʁɛb/", "Key concepts: l'entre-deux culturel, l'exil, la transmission orale."),
                        StudyCard("« Petit à petit, l'oiseau fait son nid » côtoie les proverbes d'oralité africaine.", "Proverbs anchor persuasion in Francophone radio, diplomacy & novels.", "/lɔ.ʁa.li.te/", "Citing cultural wisdom elevates C2 oral fluency effortlessly."),
                        StudyCard("On dit souvent 'En tout cas' ou 'Il n'y a pas de match' (= incomparable) à Dakar ou Abidjan.", "Distinctive rhythmic discourse markers appear across RFI / TV5Monde broadcasts!", "/ʁy.tme/", "Listening to TV5Monde & RFI accents sharpens your C2 CO score hugely!"),
                        StudyCard("Le plurilinguisme est une richesse cognitive, non une simple juxtaposition.", "Multilingualism is a cognitive asset, not mere parallel coexistence.", "/ply.ʁi.lɛ̃.ɡɥism/", "Essential C2 theme: linguistic diversity vs global standardization."),
                        StudyCard("Léopold Sédar Senghor et Aimé Césaire ont forgé la négritude en langue française.", "Senghor and Césaire forged Négritude, transforming French poetry forever.", "/ne.ɡʁi.tyd/", "Foundational Francophone literary history for DALF C2 humanities!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "What is « une tontine » in West/Central African Francophone economies?", null, listOf("A collective rotating community savings/credit circle", "A municipal bus ticket", "A rainy-season storm", "An ancient drum"), 0, "Major grassroots financial & social solidarity institution."),
                        AssessmentQuestion("c2_u3_l3_q2", QuestionKind.MULTIPLE_CHOICE, "If a Dakar podcast uses « essencerie », it logically refers to:", null, listOf("A gas / petrol station", "A perfume museum", "A grocery warehouse", "A library"), 0, "Essence + -erie = logical transparent coinage for gas station."),
                        AssessmentQuestion("c2_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the cultural radio commentary:", "Les écrivains francophones du Maghreb et d'Afrique subsaharienne insufflent à la langue une oralité vibrante.", listOf("Francophone writers from the Maghreb and sub-Saharan Africa infuse French with vibrant orality.", "Only Paris authors publish in French.", "Oral traditions disappeared from novels.", "African French avoids metaphors."), 0, "Insuffler = breathe life into; oralité = oral storytelling rhythm."),
                        AssessmentQuestion("c2_u3_l3_q4", QuestionKind.MULTIPLE_CHOICE, "In Côte d'Ivoire, « aller au maquis » means:", null, listOf("Going to a convivial open-air restaurant/hangout", "Hiding in mountain forests", "Taking a final exam", "Repairing a bicycle"), 0, "Popular Ivorian French culinary/social term."),
                        AssessmentQuestion("c2_u3_l3_q5", QuestionKind.FILL_BLANK, "Global demographic reality: « La langue française connaît aujourd'hui sa plus forte croissance démographique sur le continent ___ . »", null, listOf("africain", "antarctique", "océanien", "polaire"), 0, "Africa drives global growth of French speakers toward 700M+ by mid-century."),
                        AssessmentQuestion("c2_u3_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Which literary movement did Aimé Césaire and Léopold Sédar Senghor co-found?", null, listOf("La Négritude", "Le Classicisme du XVIIe", "Le Nouveau Roman", "L'Oulipo"), 0, "Foundational 20th-century Francophone literary & cultural movement."),
                        AssessmentQuestion("c2_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the RFI education segment:", "Loin d'appauvrir la langue, le dialogue entre langues locales et français enrichit l'imaginaire scolaire.", listOf("Far from impoverishing the language, dialogue between local languages and French enriches learning.", "Local languages must be banned at school.", "Bilingualism weakens grammar.", "No dialogue exists."), 0, "Multilingual synergy theme."),
                        AssessmentQuestion("c2_u3_l3_q8", QuestionKind.FILL_BLANK, "Complete the C2 concept: « Le ___ désigne la maîtrise harmonieuse de plusieurs langues au quotidien. »", null, listOf("plurilinguisme", "monopole", "péril", "calcul"), 0, "Le plurilinguisme = multilingualism.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u3_l4",
                    unitId = "c2_u3",
                    cefr = CefrLevel.C2,
                    orderInUnit = 4,
                    title = "Authentic Spoken Ellipsis & Rhythm",
                    subtitle = "Chute du ne, je→ch', il y a→y'a, verlan decoding",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("« J'sais pas / Chais pas » (= Je ne sais pas) • « Y'a pas de souci » (= Il n'y a pas).", "Fast native speech drops 'ne' and compresses 'je + s' to /ʃ/!", "/ʃɛ pa/", "Rule: Decode effortlessly in C2 film/radio listening, while keeping 'ne' in formal writing!"),
                        StudyCard("« T'as vu c'qu'il a dit ? » (= Tu as vu ce qu'il a dit ?)", "Tu → T' before vowels ONLY in casual rapid speech.", "/ta vy skil a di/", "Never write 't'as' in TEF/TCF essays—reserve it strictly for decoding spoken French!"),
                        StudyCard("« Faut qu'j'y aille ! » (= Il faut que j'y aille).", "Casual speech frequently drops impersonal 'Il' before faut/y a/paraît.", "/fo kʒi aj/", "Recognize clipped 'Faut voir', 'Paraît qu'il vient' immediately!"),
                        StudyCard("Verlan (reversed syllables): ouf (fou), chelou (louche), relou (lourd), meuf (femme), trom (métro).", "Decode common verlan words smoothly when listening to youth/cinema!", "/uf/ • /ʃə.lu/", "C'est un truc de ouf = That's crazy; C'est chelou = That's shady/weird."),
                        StudyCard("« C'est pas grave, du coup on décale à mardi. »", "Notice omnipresent spoken 'du coup' (= so/as a result) & 'en fait' & 'genre'.", "/dy ku/", "Natives use 'du coup' constantly in speech; swap to 'de ce fait / par conséquent' in exams!"),
                        StudyCard("Dislocation droite/gauche : « Elle est géniale, cette idée ! » / « Mon frère, lui, préfère Lyon. »", "Spoken French puts topics at edges with echoing pronouns ('elle', 'lui').", "/ɛl ɛ ʒe.njal/", "Mastering dislocation makes your casual Section B speaking sound wonderfully natural!"),
                        StudyCard("« Quoi qu'il arrive, on gère ! » (Colloquial 'gérer' = handle/nail it).", "Spoken semantic shifts: gérer (handle), assurer (deliver/rock), kiffer (love).", "/ɔ̃ ʒɛʁ/", "Recognize informal slang meanings without misinterpreting literal roots."),
                        StudyCard("Code-switching discipline: Oral authentique ≠ Écrit académique.", "The C2 hallmark is total agility between natural speech and crisp academic prose.", "/a.ʒi.li.te/", "Know BOTH sides deeply—never confuse them under exam stress!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u3_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Decode rapid spoken French « Chais pas s'il vient, du coup j'attends »:", null, listOf("Je ne sais pas s'il vient, donc j'attends.", "Je sais qu'il vient tout de suite.", "Chacun vient sans attendre.", "Personne n'est venu."), 0, "'Chais pas' = Je ne sais pas; 'du coup' = so/consequently."),
                        AssessmentQuestion("c2_u3_l4_q2", QuestionKind.MULTIPLE_CHOICE, "In authentic street/cinema French, what does the verlan word « chelou » mean?", null, listOf("Shady / suspicious / weird (from 'louche')", "Expensive (from 'cher')", "Sweet (from 'chouchou')", "Exhausted"), 0, "Verlan inversion of 'louche' → chelou."),
                        AssessmentQuestion("c2_u3_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the casual dialogue (spontaneous cadence):", "T'inquiète, y'a pas d'souci, on gère le dossier dès demain matin !", listOf("Don't worry, no problem, we'll handle the file first thing tomorrow morning!", "We're cancelling tomorrow's file.", "There is a serious lawsuit.", "Forget the whole folder."), 0, "T'inquiète = ne t'inquiète pas; y'a pas de souci = no problem."),
                        AssessmentQuestion("c2_u3_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Why should you avoid writing « du coup » repeatedly in a TEF Section B formal letter?", null, listOf("'Du coup' is casual spoken filler; formal writing prefers 'dès lors / par conséquent'", "It means 'suddenly angry'", "It is grammatically feminine only", "Natives never say it"), 0, "Keep register clean: oral 'du coup' → written 'par conséquent'."),
                        AssessmentQuestion("c2_u3_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What is the verlan « ouf » derived from?", null, listOf("Fou (crazy / extraordinary)", "Œuf (egg)", "Ouvrir (open)", "Où (where)"), 0, "Fou reversed → ouf ('un truc de ouf')."),
                        AssessmentQuestion("c2_u3_l4_q6", QuestionKind.FILL_BLANK, "Identify the natural spoken dislocation pattern: « ___ est vraiment passionnant, ce roman ! »", null, listOf("Il", "Lui", "Ce", "On"), 0, "Right-dislocation echoes masculine 'ce roman' with 'Il'."),
                        AssessmentQuestion("c2_u3_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the dropped impersonal subject:", "Paraît que la ligne sera rouverte dès midi, mais faut vérifier sur l'appli.", listOf("Apparently the line will reopen at noon, though we should check the app.", "Nobody uses transit apps anymore.", "The line stays closed all year.", "Trains left before noon."), 0, "Paraît que = Il paraît que; faut = il faut; appli = application."),
                        AssessmentQuestion("c2_u3_l4_q8", QuestionKind.MULTIPLE_CHOICE, "What does « assurer » mean informally in « Tu as assuré lors de ta présentation ! »?", null, listOf("You nailed it / did an awesome job!", "You bought insurance", "You forgot your slides", "You spoke too quietly"), 0, "Colloquial 'assurer' = perform brilliantly / deliver.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c2_u3_rev_1", QuestionKind.MULTIPLE_CHOICE, "In Québec/Belgium/Switzerland, « dîner » normally corresponds to which meal?", null, listOf("Lunch (midday meal)", "Breakfast", "Late-night supper", "Afternoon snack"), 0, "Déjeuner (AM) → dîner (noon) → souper (evening)."),
                AssessmentQuestion("c2_u3_rev_2", QuestionKind.FILL_BLANK, "Swiss number math: « Quarante plus quarante-deux font ___ . » (Swiss standard)", null, listOf("huitante-deux", "septante-deux", "nonante-deux", "soixante-douze"), 0, "82 = huitante-deux in Western Switzerland."),
                AssessmentQuestion("c2_u3_rev_3", QuestionKind.MULTIPLE_CHOICE, "Decode spoken « Faut qu'on s'bouge, y'a du monde »:", null, listOf("Il faut que nous nous dépêchions, il y a du monde", "Il faut rester assis", "Personne n'est venu", "Le train est vide"), 0, "Casual omission of il + elision of se."),
                AssessmentQuestion("c2_u3_rev_4", QuestionKind.MULTIPLE_CHOICE, "Meaning of Belgian French « Je ne sais pas venir demain »:", null, listOf("I am unable to come tomorrow (savoir = pouvoir)", "I forgot the way", "I don't know anyone", "I will come early"), 0, "Savoir for ability."),
                AssessmentQuestion("c2_u3_rev_5", QuestionKind.LISTENING_CHOICE, "Listen to the Francophone cultural clip:", "Au Québec, on emploie couramment 'magasiner' pour faire des achats et 'courriel' pour les messages électroniques.", listOf("Explains everyday Québec French words 'magasiner' (shop) and 'courriel' (email).", "Warns against Québec idioms.", "Claims nobody shops in Montreal.", "Bans emails at work."), 0, "Natural Canadian French lexis."),
                AssessmentQuestion("c2_u3_rev_6", QuestionKind.MULTIPLE_CHOICE, "Pair the verlan slang with its standard root:", null, listOf("relou ← lourd (annoying/heavy)", "meuf ← monsieur", "chelou ← blanc", "trom ← train"), 0, "Lourd → relou; femme → meuf; louche → chelou; métro → trom."),
                AssessmentQuestion("c2_u3_rev_7", QuestionKind.FILL_BLANK, "West African French institution: « Grâce à la ___ du quartier, elles ont financé l'atelier. »", null, listOf("tontine", "farde", "tuque", "périphrase"), 0, "Tontine = rotating mutual savings group."),
                AssessmentQuestion("c2_u3_rev_8", QuestionKind.MULTIPLE_CHOICE, "In a formal essay, replace spoken « Du coup, on n'a pas pu voter » with:", null, listOf("De ce fait, nous n'avons pas pu prendre part au scrutin.", "Du coup, chais pas pourquoi on n'a pas voté.", "Faut voir si on vote.", "C'est relou qu'on vote pas."), 0, "Academic register parity.")
            )
        ),
        CurriculumUnit(
            id = "c2_u4",
            cefr = CefrLevel.C2,
            orderInLevel = 4,
            title = "Unit 26 • DALF C2 Perfection & Bilingual Mastery (NCLC 12)",
            description = "Conquer rapid polyphonic debates, dialectical thesis structuring, spontaneous oral defense & the C2 finish.",
            trophyTitle = "Sovereign C2 Grandmaster Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "c2_u4_l1",
                    unitId = "c2_u4",
                    cefr = CefrLevel.C2,
                    orderInUnit = 1,
                    title = "Rapid Polyphonic Debate Listening",
                    subtitle = "Tracking overlapping speakers, interruptions & implicit alignment",
                    xpReward = 100,
                    plumeReward = 40,
                    studyCards = listOf(
                        StudyCard("DALF C2 Épreuve 1 : écouter un document de 15 min 2 fois, puis débattre en rôle !", "C2 Listening tests rapid note-taking of implicit disagreement, irony & synthesis.", "/e.pʁœv/", "Focus on WHO claims WHAT, their hidden presuppositions, and shifts in tone."),
                        StudyCard("« Je vous arrête tout de suite ! » / « Permettez-moi de nuancer... »", "Speakers interrupt sharply—track whether they reject the premise or only the degree.", "/nɥɑ̃.se/", "Distinguish total refutation ('C'est faux !') from partial concession ('Certes, mais...')."),
                        StudyCard("Présupposé vs Sous-entendu : « Il a cessé de fumer » présuppose qu'il fumait avant !", "Presupposition (baked into words) vs Implicature (inferred from context).", "/pʁe.sy.po.ze/", "Questions on implicit assumptions separate 580 from 650+ on TCF/TEF!"),
                        StudyCard("Modalisateurs affectifs : « Hélas », « Dieu merci », « Soit disant », « Prétendument ».", "Track tiny attitude words signaling authorial skepticism or relief!", "/pʁe.tɑ̃.dy.mɑ̃/", "Prétendument / soi-disant signals clear doubt about validity."),
                        StudyCard("Évitez les faux-sens temporels : « Il n'est pas encore parti » ≠ « Il ne part plus ».", "Tiny adverbs flip timeline completely: pas encore (not yet) vs ne... plus (no longer).", "/pa.z‿ɑ̃.kɔʁ/", "Listen tightly to negation particles amid fast spoken pauses."),
                        StudyCard("Repérez l'ironie froide : débit calme + compliment excessif sur une situation absurde.", "Cold French irony uses flat calm delivery over absurd facts.", "/de.bi kalm/", "Never take hyper-polished compliments literally without checking evidence!"),
                        StudyCard("Synthèse orale : reformulez les 2 camps en 3 minutes sans lire vos notes mot à mot.", "In C2 oral report, synthesize both panelists dynamically in ~3–4 min.", "/sɛ̃.tɛz/", "Group ideas logically rather than repeating chronological tape timestamps!"),
                        StudyCard("Connectez l'implicite : « L'orateur s'emploie à relativiser la portée du rapport. »", "Meta-verbs describe speaker intent: relativiser, botter en touche, éluder, abonder dans son sens.", "/a.bɔ̃.de dɑ̃/", "Abonder dans le sens de = agree enthusiastically with; éluder = dodge a question!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u4_l1_q1", QuestionKind.MULTIPLE_CHOICE, "If a French speaker says « Il s'est enfin résolu à accepter », what presupposition is embedded in « enfin » + « se résoudre à »?", null, listOf("He hesitated reluctantly for a long time before giving in", "He leaped at the offer eagerly on day one", "He rejected the offer politely", "Nobody asked him"), 0, "Se résoudre à = bring oneself reluctantly to; enfin = after delay."),
                        AssessmentQuestion("c2_u4_l1_q2", QuestionKind.LISTENING_CHOICE, "Listen to the panel clash:", "Je ne dis pas que votre modèle est erroné, je dis simplement qu'il fait l'impasse sur le facteur humain.", listOf("Not calling the model wrong outright, but faulting it for ignoring the human factor.", "Declaring the model 100% useless.", "Agreeing the human factor is irrelevant.", "Praising the model's human sensitivity."), 0, "Faire l'impasse sur = overlook/skip entirely."),
                        AssessmentQuestion("c2_u4_l1_q3", QuestionKind.MULTIPLE_CHOICE, "What does « éluder une question » mean in a political interview?", null, listOf("To dodge / sidestep a question artfully", "To answer bluntly with statistics", "To translate a question", "To apologize repeatedly"), 0, "Éluder = evade cleanly."),
                        AssessmentQuestion("c2_u4_l1_q4", QuestionKind.FILL_BLANK, "Speaker alignment: « L'économiste ___ dans le sens de la ministre sur l'urgence budgétaire. » (agreed fully)", null, listOf("a abondé", "a éludé", "a récusé", "a relativisé"), 0, "Abonder dans le sens de quelqu'un = strongly concur with someone."),
                        AssessmentQuestion("c2_u4_l1_q5", QuestionKind.MULTIPLE_CHOICE, "What attitude does « prétendument écologique » convey?", null, listOf("Skepticism—the speaker doubts it is truly eco-friendly", "Unconditional endorsement", "Historical neutrality", "Legal certainty"), 0, "Prétendument = supposedly/allegedly (with doubt)."),
                        AssessmentQuestion("c2_u4_l1_q6", QuestionKind.LISTENING_CHOICE, "Listen to the moderator's summary:", "Le débatteur botte en touche dès qu'on évoque le financement des mesures proposées.", listOf("The debater dodges the topic whenever funding is raised.", "The debater provides an exact budget table.", "Funding was settled first.", "Rugby rules changed today."), 0, "Botter en touche (rugby idiom) = deflect/evade a tough question."),
                        AssessmentQuestion("c2_u4_l1_q7", QuestionKind.MULTIPLE_CHOICE, "Distinguish « Il n'est pas encore arrivé » vs « Il n'arrive plus »:", null, listOf("Not arrived yet (expected) vs No longer coming (habit ended / cancelled)", "Both mean he arrived early", "Ne... plus means he'll arrive tomorrow", "Identical meaning"), 0, "Temporal negation precision."),
                        AssessmentQuestion("c2_u4_l1_q8", QuestionKind.FILL_BLANK, "Meta-analysis verb: « Le journaliste ___ l'ampleur de la crise en la comparant aux années 1990. » (puts in perspective / plays down)", null, listOf("relativise", "corrobore", "exacerbe", "dément"), 0, "Relativiser = put into perspective / downplay absolute severity.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u4_l2",
                    unitId = "c2_u4",
                    cefr = CefrLevel.C2,
                    orderInUnit = 2,
                    title = "Dialectical Essay & Philosophical Framing",
                    subtitle = "Thèse → Antithèse → Dépassement (Synthèse) in Cartesian prose",
                    xpReward = 100,
                    plumeReward = 40,
                    studyCards = listOf(
                        StudyCard("Le plan dialectique français ne dit pas 'oui et non' : il dépasse la contradiction !", "Cartesian Thèse → Antithèse → Synthèse transcends the dilemma in Part 3!", "/djɑ.lɛk.tik/", "Part 3 isn't a wishy-washy compromise—it reframes conditions for higher reconciliation."),
                        StudyCard("La problématique pose un paradoxe fécond dès l'introduction.", "Your central research question (problématique) exposes a real tension, not a flat yes/no.", "/pʁɔ.ble.ma.tik/", "Frame: Constat d'actualité → Paradoxe → Problématique → Annonce du plan."),
                        StudyCard("« Certes, on pourrait croire que... Toutefois, une analyse plus fine révèle... »", "Slide gracefully from Section I (obvious thesis) into Section II (deeper critique).", "/a.na.liz/", "Never leave abrupt gaps between paragraphs—every transition builds logic!"),
                        StudyCard("« Dès lors, comment dépasser cette aporie apparente ? »", "Bridge Section II to Section III: How to move beyond this apparent impasse?", "/a.pɔ.ʁi/", "Aporie = logical impasse; dépasser = transcend/resolve at a higher level."),
                        StudyCard("Distinctions conceptuelles : légalité vs légitimité ; liberté vs licence ; fin vs moyen.", "Defining conceptual pairs sharpens philosophical & C2 policy essays.", "/le.ʒi.ti.mi.te/", "Shows rigorous mastery of French intellectual tradition."),
                        StudyCard("Évitez « De nos jours, depuis la nuit des temps... » : ouvrez par un fait précis ou paradoxe.", "Banish cliché openings ('From the dawn of time')—open crisply with insight!", "/pʁɛ.si/", "Immediate specificity impresses DALF C2 & academic graders."),
                        StudyCard("Conclusion = Bilan rigoureux + Réponse nette à la problématique + Ouverture fertile.", "Close with synthesis, clear answer, and thought-provoking final horizon.", "/u.vɛʁ.tyʁ/", "Avoid introducing brand-new unsupported arguments in the final paragraph!"),
                        StudyCard("Équilibre rhétorique : concision, variété syntaxique et sobriété élégante.", "Precision beats purple prose—every word carries intellectual weight.", "/sɔ.bʁi.e.te/", "Clarity is supreme French elegance ('Ce qui n'est pas clair n'est pas français').")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u4_l2_q1", QuestionKind.MULTIPLE_CHOICE, "What is the role of Part 3 (« Synthèse / Dépassement ») in a classic French dialectical essay?", null, listOf("To reframe and resolve the tension of Parts 1 & 2 on a higher condition/plane", "To repeat Part 1 word for word", "To declare both Parts 1 & 2 useless", "To introduce three unrelated stories"), 0, "Dépassement reconciles or transcends the initial opposition constructively."),
                        AssessmentQuestion("c2_u4_l2_q2", QuestionKind.MULTIPLE_CHOICE, "Which essay opening is strong C2 style rather than a tired cliché?", null, listOf("À l'heure où l'automatisation redéfinit le travail, une tension surgit entre gain de productivité et sens du métier.", "Depuis la nuit des temps, l'homme travaille beaucoup.", "Dans ce devoir, je vais dire oui et non.", "Aujourd'hui de nos jours tout change vite."), 0, "Specific contemporary tension + clear conceptual stakes."),
                        AssessmentQuestion("c2_u4_l2_q3", QuestionKind.FILL_BLANK, "Conceptual precision pair: « Une mesure peut être techniquement ___ tout en manquant de ___ morale. »", null, listOf("légale / légitimité", "légitime / loi", "ouverte / aporie", "claire / négritude"), 0, "Légalité (strictly lawful) vs légitimité (morally/democratically justified)."),
                        AssessmentQuestion("c2_u4_l2_q4", QuestionKind.LISTENING_CHOICE, "Listen to the conceptual transition:", "Pour dépasser cette opposition stérile entre liberté individuelle et sécurité collective, il importe de repenser la notion même de confiance.", listOf("Moving past a sterile individual-liberty vs safety binary by rethinking trust.", "Choosing security while abandoning all liberty.", "Refusing any discussion of trust.", "Claiming both concepts are identical."), 0, "Part 3 dialectical pivot."),
                        AssessmentQuestion("c2_u4_l2_q5", QuestionKind.MULTIPLE_CHOICE, "What does « une aporie » mean in an essay?", null, listOf("A logical impasse or contradiction hard to resolve on current terms", "A joyful celebration", "A minor spelling slip", "A musical cadence"), 0, "Philosophical/rhetorical term for a seeming deadlock."),
                        AssessmentQuestion("c2_u4_l2_q6", QuestionKind.FILL_BLANK, "Introduction step 2: « De ce constat surgit une ___ centrale : comment innover sans fragiliser le lien social ? »", null, listOf("problématique", "farde", "litote", "entorse"), 0, "La problématique = the central guiding analytical question."),
                        AssessmentQuestion("c2_u4_l2_q7", QuestionKind.MULTIPLE_CHOICE, "Which mistake ruins a French essay conclusion?", null, listOf("Inserting a major brand-new argument unexamined in the body", "Answering the introduction's problématique clearly", "Offering a concise opening (ouverture)", "Synthesizing key findings"), 0, "New body arguments do not belong in conclusions."),
                        AssessmentQuestion("c2_u4_l2_q8", QuestionKind.LISTENING_CHOICE, "Listen to Rivarol's famous maxim on French style:", "Ce qui n'est pas clair n'est pas français ; la justesse d'expression reflète la rigueur de la pensée.", listOf("What isn't clear isn't French: precise expression mirrors rigorous thought.", "Obscurity proves intelligence.", "Grammar doesn't influence clarity.", "Shorter essays lack rigor."), 0, "Clarity & precision define top French prose.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u4_l3",
                    unitId = "c2_u4",
                    cefr = CefrLevel.C2,
                    orderInUnit = 3,
                    title = "Spontaneous Oral Defense & Rebuttal",
                    subtitle = "Handling skeptical jury questions smoothly under pressure",
                    xpReward = 100,
                    plumeReward = 40,
                    studyCards = listOf(
                        StudyCard("« Votre objection est tout à fait légitime ; permettez-moi toutefois de préciser... »", "Buy 2 seconds calmly while validating the jury's sharp challenge!", "/lɛ.ʒi.tim/", "Never panic or go silent—reframe the objection into evidence for your point!"),
                        StudyCard("« Si j'ai bien saisi votre remarque, vous craignez que... »", "Verify you understood a rapid jury question before countering it cleanly.", "/sjɛ̃ bjɛ̃ sɛ.zi/", "Reformulating the examiner's point shows high C2 listening poise."),
                        StudyCard("« Je vous l'accorde volontiers sur le court terme ; à plus longue échéance... »", "Concede the short-term point warmly, then win on the long-term horizon!", "/a ply lɔ̃ɡ e.ʃe.ɑ̃s/", "Concession + horizon shift = unstoppable oral debate strategy."),
                        StudyCard("« L'exemple historique que vous citez est parlant, mais le contexte a muté. »", "Accept an examiner's counter-example while showing why conditions differ today.", "/ɛ paʁ.lɑ̃/", "Parlant = telling/striking; muter = evolve fundamentally."),
                        StudyCard("« Je ne pousserais pas le raisonnement jusqu'à affirmer que... »", "Prevent the jury from pinning an extreme caricature onto your stance!", "/ʒə nə pu.sʁɛ pa/", "Defends nuance against 'strawman' follow-up questions cleanly."),
                        StudyCard("« C'est précisément là que réside tout le paradoxe de la question. »", "Pivot a tough trap directly into the intellectual core of your talk.", "/la kə ʁe.zid/", "Turns an ambush into your finest moment!"),
                        StudyCard("« À défaut de solution miracle, privilégions des garde-fous mesurés. »", "Stay pragmatic and nuanced rather than claiming naive perfection.", "/ɡaʁd fu/", "Des garde-fous = guardrails/safeguards."),
                        StudyCard("« En somme, tout l'enjeu consiste à ne sacrifier ni l'un ni l'autre. »", "Deliver an incisive spoken closing line on cue.", "/ni lœ̃ ni lotʁ/", "Balanced 'ni... ni...' closes jury exchanges with authority.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u4_l3_q1", QuestionKind.MULTIPLE_CHOICE, "When a DALF C2 jury challenges your talk with a tough counter-example, what is the strongest first move?", null, listOf("Acknowledge its relevance briefly, then clarify why the broader nuance still holds", "Say 'You are wrong' abruptly", "Freeze silently until they move on", "Switch away from your thesis entirely"), 0, "Concede & contextualize with poise."),
                        AssessmentQuestion("c2_u4_l3_q2", QuestionKind.FILL_BLANK, "Defend against exaggeration: « Attention, je ne ___ pas le propos jusqu'à prétendre que tout est parfait. »", null, listOf("pousserais", "prendrais", "botterais", "fais"), 0, "Je ne pousserais pas le raisonnement jusqu'à... = I wouldn't go so far as to claim..."),
                        AssessmentQuestion("c2_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the candidate handling pressure:", "Je vous l'accorde sur le plan immédiat ; toutefois, à moyen terme, l'investissement devient rentable.", listOf("Conceding short-term cost while proving medium-term payoff.", "Refusing to discuss costs entirely.", "Giving up on the proposal.", "Arguing only about yesterday."), 0, "Horizon shift rebuttal."),
                        AssessmentQuestion("c2_u4_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What does « un garde-fou » mean in policy or ethics debates?", null, listOf("A safeguard / guardrail against abuses", "A prison guard", "A careless mistake", "A rapid elevator"), 0, "Des garde-fous = institutional safeguards."),
                        AssessmentQuestion("c2_u4_l3_q5", QuestionKind.FILL_BLANK, "Turn tension into insight: « C'est précisément là que ___ toute la difficulté du sujet. »", null, listOf("réside", "coule", "chute", "finit"), 0, "C'est là que réside = therein lies."),
                        AssessmentQuestion("c2_u4_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Best phrase to confirm you understood a fast, multi-part jury question:", null, listOf("Si j'ai bien saisi le cœur de votre interrogation, vous demandez si...", "Répétez lentement s'il vous plaît merci.", "Je sais pas trop ce que vous voulez dire.", "Passez à la question suivante."), 0, "Demonstrates poised C2 comprehension."),
                        AssessmentQuestion("c2_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the pragmatic closing:", "Faute de solution miracle, c'est par l'expérimentation locale que nous trouverons un juste équilibre.", listOf("Absent a silver bullet, local experimentation will help strike the right balance.", "A miracle solution already works everywhere.", "Local pilots should be banned.", "No balance is possible."), 0, "Faute de solution miracle = absent a magic bullet."),
                        AssessmentQuestion("c2_u4_l3_q8", QuestionKind.FILL_BLANK, "Time horizon phrase: « À ___ échéance, cette réforme réduira les disparités. » (longer term)", null, listOf("plus longue", "plus étroite", "plus ancienne", "plus proche"), 0, "À plus longue échéance = over a longer timeframe.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u4_l4",
                    unitId = "c2_u4",
                    cefr = CefrLevel.C2,
                    orderInUnit = 4,
                    title = "Grand Chef-d'Œuvre C2 Certification",
                    subtitle = "600–699 TEF/TCF • NCLC 11–12 • Complete Bilingual Autonomy",
                    xpReward = 120,
                    plumeReward = 50,
                    studyCards = listOf(
                        StudyCard("Félicitations ! Vous avez traversé l'intégralité du parcours français A1 → C2.", "Congratulations! You have traversed the complete A1→C2 French curriculum.", "/fe.li.si.ta.sjɔ̃/", "From 'Bonjour' & Inspire 1 basics to Voltaire orthography, rhetoric, and global Francophonie!"),
                        StudyCard("Au TEF/TCF, viser 600–699 / 699 atteste une aisance quasi native (C2 / NCLC 11–12).", "Scoring 600–699 / 699 certifies near-native C2 agility.", "/e.zɑ̃s ka.zi na.tiv/", "Combine speed in CE/CO with idiomatic variety and zero calques in EE/EO."),
                        StudyCard("Votre boîte à outils : concordance parfaite, subjonctif fin, registres maîtrisés.", "Your toolkit: flawless sequence of tenses, nuanced subjunctive, deliberate registers.", "/bwat a u.ti/", "Review older items via Pip's Spaced-Repetition Deck to lock C2 retention permanently."),
                        StudyCard("Cultivez votre oreille : France Culture, RFI, Radio-Canada, Le Monde, podcasts littéraires.", "Feed your C2 ear with France Culture, RFI, Radio-Canada & press.", "/kyl.ti.ve/", "Passive immersion keeps lexical precision sharp effortlessly."),
                        StudyCard("Écrivez régulièrement des synthèses courtes de 250 mots en chronomètre.", "Keep writing timed 250-word syntheses in the Writing Dojo.", "/kʁɔ.nɔ.mɛtʁ/", "Timed practice builds calm pacing for official exam centers."),
                        StudyCard("Pratiquez l'argumentation orale spontanée avec Pip en mode Conversation Libre.", "Practice unscripted debate with Pip in Live Conversation Mode.", "/spɔ̃.ta.ne/", "Defend counter-intuitive topics to stretch your spontaneous vocabulary!"),
                        StudyCard("« La culture, c'est ce qui reste quand on a tout oublié. » — Édouard Herriot.", "'Culture is what remains when one has forgotten everything.'", "/la kyl.tyʁ/", "True language mastery lives inside cultural intuition, humor, and empathy."),
                        StudyCard("Cap sur la certification officielle : passez maintenant le Grand Examen Blanc C2 !", "Next stop official certification: take the Full Timed C2 Mock Exam!", "/kap syʁ/", "Head to the Exams tab, pick C2, and put your NCLC 11–12 mastery to the ultimate test!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u4_l4_q1", QuestionKind.FILL_BLANK, "Final concordance synthesis: « Quoi qu'elle ___ dit à l'époque, elle s'est ___ convaincre par nos arguments. »", null, listOf("ait / laissé", "a / laissée", "soit / laissé", "eût / laissés"), 0, "Quoi que + subjunctive past (ait dit) + 'se laisser + inf' invariable (s'est laissé convaincre)!"),
                        AssessmentQuestion("c2_u4_l4_q2", QuestionKind.MULTIPLE_CHOICE, "Spot the single sentence across 4 choices with ZERO C2 errors:", null, listOf("Eu égard aux contraintes, il semble que la mesure soit caduque, ne fût-ce que partiellement.", "Eu égard des contraintes, il semble que la mesure est caduque, même si faute de quoi.", "Il me semble que cette solution soit meilleure malgré qu'elle coûte cher.", "Les pièces que j'ai faites imprimer restent tout contentes."), 0, "Eu égard à + Il semble que (subj) + caduque + ne fût-ce que!"),
                        AssessmentQuestion("c2_u4_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the closing C2 lecture:", "Maîtriser une langue au niveau C2, ce n'est pas accumuler des mots rares : c'est choisir à chaque instant la justesse du ton.", listOf("True C2 mastery isn't hoarding rare words; it's choosing the exact right tone every time.", "C2 means using only archaic words daily.", "Register doesn't matter at C2.", "Grammar disappears completely at C2."), 0, "La justesse du ton = precision of tone/register."),
                        AssessmentQuestion("c2_u4_l4_q4", QuestionKind.FILL_BLANK, "Precision verb & preposition: « Cette étude permet de ___ les lacunes tout en ___ notre thèse. »", null, listOf("pallier / étayant", "pallier à / étoffant", "relativiser / abondant", "récuser / subissant"), 0, "Pallier (direct!) + étayer une thèse."),
                        AssessmentQuestion("c2_u4_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Which TEF / TCF score range corresponds to CEFR C2 Mastery?", null, listOf("600–699 / 699", "400–499 / 699", "300–399 / 699", "200–299 / 699"), 0, "600–699 crowns the official TEF/TCF scale at C2."),
                        AssessmentQuestion("c2_u4_l4_q6", QuestionKind.FILL_BLANK, "Agreement check: « Elles étaient ___ surprises mais ___ décidées à poursuivre. »", null, listOf("toutes / toutes", "tout / tout", "toute / toutes", "tous / toutes"), 0, "Both 'surprises' and 'décidées' are feminine adjectives starting with consonants → toutes!"),
                        AssessmentQuestion("c2_u4_l4_q7", QuestionKind.MULTIPLE_CHOICE, "Identify the authentic Francophone distinction:", null, listOf("Québec 'courriel/magasiner', Belgium 'septante/farde', Switzerland 'natel/huitante'", "Belgium uses 'quatre-vingt-dix' only", "Québec never uses 'fin de semaine'", "Switzerland uses 'courriel' exclusively for phones"), 0, "Captures global Francophone lexical precision."),
                        AssessmentQuestion("c2_u4_l4_q8", QuestionKind.LISTENING_CHOICE, "Listen to Pip's final C2 toast:", "Bravo ! Vous voici prêt à lire, argumenter, convaincre et nuancer en français avec une maîtrise digne des plus hautes certifications.", listOf("Ready to read, argue, persuade, and nuance in French at the highest certification tier.", "Ready only for basic café greetings.", "Still needing A1 vocabulary.", "Preparing to restart from Lesson 1."), 0, "Bravo—off to the Full C2 Mock Exam!")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c2_u4_rev_1", QuestionKind.MULTIPLE_CHOICE, "In C2 oral listening, « éluder une question » vs « botter en touche » share which core meaning?", null, listOf("Dodging / sidestepping a delicate question", "Answering thoroughly with charts", "Interrupting rudely", "Changing microphones"), 0, "Both denote deft evasion of a tough inquiry."),
                AssessmentQuestion("c2_u4_rev_2", QuestionKind.FILL_BLANK, "Essay concept: « La partie finale réalise le ___ dialectique de l'opposition initiale. »", null, listOf("dépassement", "calque", "courroux", "pléonasme"), 0, "Dépassement (synthetic transcendence) completes the Cartesian triad."),
                AssessmentQuestion("c2_u4_rev_3", QuestionKind.MULTIPLE_CHOICE, "Rebut a jury exaggeration gracefully:", null, listOf("Je ne pousserais pas mon raisonnement jusqu'à prétendre cela ; je souligne plutôt...", "Vous n'avez rien compris à mon exposé.", "C'est impossible, arrêtez de parler.", "Chais pas trop, du coup voilà."), 0, "Respectful C2 precision boundary."),
                AssessmentQuestion("c2_u4_rev_4", QuestionKind.FILL_BLANK, "Master grammar check: « Les décisions qu'il a ___ prendre resteront exemplaires. » (falloir)", null, listOf("fallu", "fallues", "fallus", "fallut"), 0, "Impersonal 'il a fallu' never agrees."),
                AssessmentQuestion("c2_u4_rev_5", QuestionKind.LISTENING_CHOICE, "Listen to the C2 synthesis statement:", "Loin de se réduire à un simple exercice de style, la maîtrise rhétorique sert la clarté démocratique du débat.", listOf("Far from mere stylistic show, rhetorical mastery serves democratic clarity.", "Rhetoric hides empty thoughts.", "Democracy rejects clear debates.", "Style is purely decorative."), 0, "Loin de se réduire à = far from being reduced to."),
                AssessmentQuestion("c2_u4_rev_6", QuestionKind.FILL_BLANK, "Legal & C2 mastery: « ___ les réticences initiales, le programme ___ déjà des résultats tangibles. »", null, listOf("Nonobstant / suscite", "Malgré que / pallie à", "Faute de / s'esquive", "Eu égard / obère"), 0, "Nonobstant + suscite."),
                AssessmentQuestion("c2_u4_rev_7", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free sentence across all C2 traps:", null, listOf("Quelles que soient nos hésitations, nous avons fait construire des garde-fous fiables.", "Quelque soient nos hésitations, nous avons faits construire...", "Elles se sont succédées tout contentes.", "De sorte que tout le monde ait compris hier soir."), 0, "Quelles que soient + fait construire invariable!"),
                AssessmentQuestion("c2_u4_rev_8", QuestionKind.MULTIPLE_CHOICE, "TEF/TCF score range certifying CEFR C2 / NCLC 11–12:", null, listOf("600–699 / 699", "450–499 / 699", "320–399 / 699", "150–250 / 699"), 0, "600–699 crowns the official scale.")
            )
        )
    )
}
