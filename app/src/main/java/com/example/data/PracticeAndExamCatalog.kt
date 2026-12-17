package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CertificationBenchmark
import com.example.model.CertificationSectionReport
import com.example.model.LearnerProfile
import com.example.model.PronunciationGuide
import com.example.model.QuestionKind
import com.example.model.SpeakingPromptTask
import com.example.model.StudyCard
import com.example.model.WritingPromptTask

object PracticeAndExamCatalog {

    val officialBenchmarks: List<CertificationBenchmark> = listOf(
        CertificationBenchmark(
            id = "fr_citizenship",
            title = "France Naturalization & Carte de Résident",
            subtitle = "Requires B1–B2 across Reading, Listening, Writing & Speaking",
            requiredNclc = 5,
            requiredCefr = "B1"
        ),
        CertificationBenchmark(
            id = "ircc_express_entry",
            title = "Canada Express Entry (IRCC) / Québec PEQ",
            subtitle = "Requires NCLC 7+ (CEFR B2) in all 4 sections for full bonus",
            requiredNclc = 7,
            requiredCefr = "B2"
        ),
        CertificationBenchmark(
            id = "tcf_dap_univ",
            title = "University Admission (TCF DAP / TEF Études)",
            subtitle = "Requires B2–C1 comprehension + strong EE essay score",
            requiredNclc = 8,
            requiredCefr = "B2–C1"
        ),
        CertificationBenchmark(
            id = "c1_bilingual_max",
            title = "C1 Bilingual Mastery Certification",
            subtitle = "500–599+ / 699 on TEF & TCF (NCLC 9–12 top tier)",
            requiredNclc = 9,
            requiredCefr = "C1"
        )
    )

    fun scorePercentToSectionReport(sectionCode: String, label: String, scorePercent: Int): CertificationSectionReport {
        val clamped = scorePercent.coerceIn(0, 100)
        val nclc = when {
            clamped >= 94 -> 10
            clamped >= 86 -> 9
            clamped >= 78 -> 8
            clamped >= 70 -> 7
            clamped >= 60 -> 6
            clamped >= 50 -> 5
            clamped >= 38 -> 4
            clamped >= 25 -> 3
            clamped >= 12 -> 2
            else -> 1
        }
        val cefr = when {
            nclc >= 9 -> "C1"
            nclc >= 7 -> "B2"
            nclc >= 5 -> "B1"
            nclc >= 3 -> "A2"
            else -> "A1"
        }
        val tef699 = (100 + (clamped * 5.65)).toInt().coerceIn(0, 699)
        val tcfDisplay = if (sectionCode == "EE" || sectionCode == "EO") {
            val outOf20 = (clamped / 5.0).toInt().coerceIn(0, 20)
            "$outOf20 / 20"
        } else {
            val tcf699 = (100 + (clamped * 5.75)).toInt().coerceIn(100, 699)
            "$tcf699 / 699"
        }
        return CertificationSectionReport(
            sectionCode = sectionCode,
            label = label,
            scorePercent = clamped,
            cefr = cefr,
            nclc = nclc,
            tefScoreOutOf699 = tef699,
            tcfScoreText = tcfDisplay
        )
    }

    fun computeCertificationReports(profile: LearnerProfile): List<CertificationSectionReport> = listOf(
        scorePercentToSectionReport("CE", "Reading (CE)", profile.readingScore.toInt()),
        scorePercentToSectionReport("CO", "Listening (CO)", profile.listeningScore.toInt()),
        scorePercentToSectionReport("EE", "Writing (EE)", profile.writingScore.toInt()),
        scorePercentToSectionReport("EO", "Speaking (EO)", profile.speakingScore.toInt())
    )

    val pronunciationGuides: List<PronunciationGuide> = listOf(
        PronunciationGuide(
            id = "guide_nasal_vowels",
            title = "Nasal Vowels (an, on, in, un)",
            phonemeLabel = "/ɑ̃/ • /ɔ̃/ • /ɛ̃/",
            cefr = "A1–B2",
            mouthTip = "Lower your soft palate so air flows gently through both nose and mouth—never pronounce the final 'n' or 'm' consonant!",
            contrastHint = "bon (/bɔ̃/) vs bonne (/bɔn/): once a vowel or second 'n' follows, the vowel stops being nasal.",
            examples = listOf(
                StudyCard("Bonjour, mon croissant est bon !", "Hello, my croissant is good!", "/bɔ̃.ʒuʁ mɔ̃ kʁwa.sɑ̃ ɛ bɔ̃/", "Keep the 'n' silent in bon, mon, and croissant."),
                StudyCard("Un matin tranquille à Lyon", "A quiet morning in Lyon", "/œ̃ ma.tɛ̃ tʁɑ̃.kil a ljɔ̃/", "Notice 'in' in matin (/ɛ̃/) sounds like a crisp nasal 'eh'."),
                StudyCard("C'est vraiment intéressant !", "That is really interesting!", "/sɛ vʁɛ.mɑ̃ ɛ̃.te.ʁɛ.sɑ̃/", "Contrast 'en/an' (/ɑ̃/) with 'in' (/ɛ̃/).")
            )
        ),
        PronunciationGuide(
            id = "guide_french_r",
            title = "The Parisian Uvular R",
            phonemeLabel = "/ʁ/",
            cefr = "A1–C1",
            mouthTip = "Keep the tip of your tongue resting behind your lower teeth and gently vibrate the back of your tongue near the uvula, like a soft gargle.",
            contrastHint = "Unlike Spanish or English R, the tongue tip never curls up or taps the roof of the mouth.",
            examples = listOf(
                StudyCard("Merci, très heureux de vous rencontrer.", "Thank you, very happy to meet you.", "/mɛʁ.si tʁɛ.z‿ø.ʁø/", "Light, breathy /ʁ/ in merci and rencontrer."),
                StudyCard("Paris, rue de Rivoli, trois heures", "Paris, Rivoli Street, three o'clock", "/pa.ʁi ʁy də ʁi.vɔ.li tʁwa.z‿œʁ/", "Practice 'tr-' clusters softly without forcing."),
                StudyCard("Je voudrais réserver pour mercredi.", "I would like to book for Wednesday.", "/ʒə vu.dʁɛ ʁe.zɛʁ.ve/", "Final -er in réserver is /e/, not /ʁ/!")
            )
        ),
        PronunciationGuide(
            id = "guide_u_vs_ou",
            title = "French U vs OU Distinction",
            phonemeLabel = "/y/ vs /u/",
            cefr = "A1–B2",
            mouthTip = "For 'ou' (/u/), round your lips like whistling 'oo'. To make 'u' (/y/), keep those tight rounded lips while trying to say 'ee'!",
            contrastHint = "tu (/ty/ = you) vs tout (/tu/ = all); dessus (/də.sy/ = above) vs dessous (/də.su/ = below).",
            examples = listOf(
                StudyCard("Tu as vu la rue du Louvre ?", "Did you see Louvre street?", "/ty a vy la ʁy dy luvʁ/", "Tight high tongue for tu, vu, rue, du; relaxed back vowel for Louvre."),
                StudyCard("Tout le monde écoute la musique.", "Everyone listens to the music.", "/tu lə mɔ̃d e.kut la my.zik/", "Contrast tout (/u/) and écoute (/u/) with musique (/y/)."),
                StudyCard("J'ai bu du jus d'orange.", "I drank orange juice.", "/ʒɛ by dy ʒy/", "Keep lips rounded forward for all three: bu, du, jus.")
            )
        ),
        PronunciationGuide(
            id = "guide_liaisons",
            title = "Mandatory Liaisons & Enchaînement",
            phonemeLabel = "/z/ • /n/ • /t/",
            cefr = "A2–C1",
            mouthTip = "Carry an otherwise silent final consonant onto the start of the next word when it begins with a vowel or silent h: les_amis → /le.za.mi/.",
            contrastHint = "Plural 's'/'x' links as /z/; 'd' links as /t/ (un grand_homme); never make a liaison after 'et' (and)!",
            examples = listOf(
                StudyCard("Les amis ont deux ans.", "The friends are two years old.", "/le.z‿a.mi ɔ̃ dø.z‿ɑ̃/", "Liaise les_amis (/z/) and deux_ans (/z/)."),
                StudyCard("Vous avez un petit appartement.", "You have a small apartment.", "/vu.z‿a.ve œ̃ pə.ti.t‿a.paʁ.tə.mɑ̃/", "Vous_avez (/z/) and petit_appartement (/t/)."),
                StudyCard("En effet, c'est un très bon exemple.", "Indeed, it is a very good example.", "/ɑ̃.n‿e.fɛ sɛ.t‿œ̃/", "Liaise en_effet (/n/) and c'est_un (/t/).")
            )
        ),
        PronunciationGuide(
            id = "guide_silent_endings",
            title = "Silent Final Consonants & Verbs",
            phonemeLabel = "CaReFuL Rule",
            cefr = "A1–B1",
            mouthTip = "Most final consonants (s, t, d, x, z, p) are silent—EXCEPT C, R, F, L (think CaReFuL) which are often pronounced!",
            contrastHint = "Verb endings -e, -es, -ent are completely silent: ils parlent sounds identical to il parle!",
            examples = listOf(
                StudyCard("Ils mangent beaucoup de fruits frais.", "They eat lots of fresh fruit.", "/il mɑ̃ʒ bo.ku də fʁɥi fʁɛ/", "Silent -ent in mangent, silent -p in beaucoup, silent -s in frais."),
                StudyCard("Le chef est avec un client.", "The chef is with a client.", "/lə ʃɛf ɛ.t‿a.vɛk œ̃ kli.jɑ̃/", "C in avec and F in chef are pronounced (CaReFuL!)."),
                StudyCard("Il fait trop froid ce soir.", "It is too cold tonight.", "/il fɛ tʁo fʁwa sə swaʁ/", "Silent t/p/d in fait/trop/froid; pronounced R in soir.")
            )
        )
    )

    val quizTopics: List<String> = listOf(
        "Everyday Vocabulary",
        "Verb Conjugations",
        "Grammar & Pronouns",
        "Listening Comprehension",
        "French Idioms & Nuance"
    )

    fun starterQuizFor(topic: String, cefr: String): List<AssessmentQuestion> = when (topic) {
        "Verb Conjugations" -> listOf(
            AssessmentQuestion("qz_v1", QuestionKind.FILL_BLANK, "Complete ($cefr): « Hier soir, nous ___ au restaurant. » (aller)", null, listOf("sommes allés", "avons allé", "allions", "allons"), 0, "Aller uses être in the passé composé."),
            AssessmentQuestion("qz_v2", QuestionKind.FILL_BLANK, "« Il faut que tu ___ ton passeport. » (prendre)", null, listOf("prennes", "prends", "prendras", "prenais"), 0, "Il faut que requires the subjunctive: que tu prennes."),
            AssessmentQuestion("qz_v3", QuestionKind.LISTENING_CHOICE, "Listen and identify the tense:", "L'année prochaine, je voyagerai au Québec.", listOf("Future (I will travel)", "Past (I traveled)", "Present (I travel)", "Conditional (I would travel)"), 0, "Voyagerai is futur simple."),
            AssessmentQuestion("qz_v4", QuestionKind.MULTIPLE_CHOICE, "Choose the right imparfait for 'nous' with finir:", null, listOf("nous finissions", "nous finissons", "nous finirons", "nous finîmes"), 0, "Nous finiss- stem + -ions = finissions.")
        )
        "Grammar & Pronouns" -> listOf(
            AssessmentQuestion("qz_g1", QuestionKind.FILL_BLANK, "Replace 'à Marie': « Je ___ offre des fleurs. »", null, listOf("lui", "la", "elle", "y"), 0, "Offrir À quelqu'un → lui."),
            AssessmentQuestion("qz_g2", QuestionKind.MULTIPLE_CHOICE, "Pick the accurate sentence:", null, listOf("C'est la ville où je suis né.", "C'est la ville que je suis né.", "C'est la ville qui je suis né.", "C'est la ville dont je suis né."), 0, "Où is the relative pronoun for places and time."),
            AssessmentQuestion("qz_g3", QuestionKind.FILL_BLANK, "Replace 'de ce document': « J'___ ai besoin. »", null, listOf("en", "y", "le", "lui"), 0, "Avoir besoin DE quelque chose → en."),
            AssessmentQuestion("qz_g4", QuestionKind.MULTIPLE_CHOICE, "Which takes a feminine agreement?", null, listOf("Les pommes que j'ai achetées", "Les pommes que j'ai acheté", "J'ai achetées les pommes", "Je leur ai achetées"), 0, "Direct object 'les pommes' precedes avoir → achetées.")
        )
        "Listening Comprehension" -> listOf(
            AssessmentQuestion("qz_l1", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Le train à destination de Bordeaux partira voie quatre.", listOf("The train to Bordeaux will depart from track 4.", "The train from Bordeaux arrived 4 minutes late.", "Track 4 is closed today.", "Please buy a ticket for Bordeaux."), 0, "Voie quatre = platform/track 4."),
            AssessmentQuestion("qz_l2", QuestionKind.LISTENING_CHOICE, "Listen to the voicemail:", "Bonjour, c'est Camille. Je suis coincée dans les embouteillages, j'aurai dix minutes de retard.", listOf("Camille is stuck in traffic and will be 10 minutes late.", "Camille cancelled the meeting.", "Camille arrived 10 minutes early.", "Camille took the metro."), 0, "Embouteillages = traffic jam."),
            AssessmentQuestion("qz_l3", QuestionKind.LISTENING_CHOICE, "Listen to the announcement:", "N'oubliez pas de valider votre titre de transport avant de monter.", listOf("Remember to validate your transit ticket before boarding.", "Wait until the driver asks for your ticket.", "You cannot board with luggage.", "Transfers are free on weekends."), 0, "Titre de transport = transit ticket/pass."),
            AssessmentQuestion("qz_l4", QuestionKind.LISTENING_CHOICE, "Listen to the café order:", "Je prendrai une formule déjeuner avec la soupe du jour.", listOf("I'll take a lunch combo with the soup of the day.", "I'll take only the dessert.", "Please bring the check now.", "Do you serve breakfast?"), 0, "Formule déjeuner = lunch set menu.")
        )
        "French Idioms & Nuance" -> listOf(
            AssessmentQuestion("qz_i1", QuestionKind.MULTIPLE_CHOICE, "What does « avoir un coup de foudre » mean?", null, listOf("Love at first sight", "To catch a cold", "To get angry quickly", "To lose power"), 0, "Literally 'a lightning bolt' — instant love at first sight."),
            AssessmentQuestion("qz_i2", QuestionKind.MULTIPLE_CHOICE, "If someone says « Ce n'est pas la mer à boire », they mean:", null, listOf("It's not that difficult / no big deal", "Don't drink tap water", "The ocean is polluted", "It's impossible"), 0, "Used to reassure someone that a task is manageable."),
            AssessmentQuestion("qz_i3", QuestionKind.LISTENING_CHOICE, "Listen to the expression:", "Finalement, on a coupé la poire en deux.", listOf("In the end, we met halfway / compromised.", "We shared a pear for dessert.", "We argued all evening.", "We arrived at two o'clock."), 0, "Couper la poire en deux = split the difference."),
            AssessmentQuestion("qz_i4", QuestionKind.MULTIPLE_CHOICE, "What does « poser un lapin à quelqu'un » mean?", null, listOf("To stand someone up", "To adopt a pet", "To tell a joke", "To cook dinner"), 0, "Classic conversational idiom meaning not showing up to a date/meeting.")
        )
        else -> listOf(
            AssessmentQuestion("qz_e1", QuestionKind.MULTIPLE_CHOICE, "What is « un logement »?", null, listOf("Housing / accommodation", "A suitcase", "A meeting", "A bakery"), 0, "Frequently appears in TEF/TCF housing ads."),
            AssessmentQuestion("qz_e2", QuestionKind.FILL_BLANK, "« Je cherche un appartement lumineux et ___ de la gare. »", null, listOf("proche", "loin", "entre", "sous"), 0, "Proche de = close to."),
            AssessmentQuestion("qz_e3", QuestionKind.LISTENING_CHOICE, "Listen and choose the meaning:", "Pourriez-vous me confirmer la date de l'entretien ?", listOf("Could you confirm the interview date for me?", "Can we cancel the appointment?", "Where is the post office?", "I already sent the invoice."), 0, "Entretien = interview."),
            AssessmentQuestion("qz_e4", QuestionKind.MULTIPLE_CHOICE, "Which word means 'currently' (false friend alert!)?", null, listOf("actuellement = currently", "actuellement = actually", "éventuellement = eventually", "librairie = library"), 0, "Actuellement means 'currently'; 'actually' is 'en fait'.")
        )
    }

    // Level- and Exam-Specific CE (Reading & Lexique)
    fun readingQuestions(exam: String, cefr: String): List<AssessmentQuestion> = when (cefr) {
        "B1" -> listOf(
            AssessmentQuestion(
                id = "ce_b1_1",
                prompt = "[$exam • B1 CE] Read the notice:\n« En raison de travaux sur la ligne 4, un service de bus de remplacement est assuré toutes les 8 minutes entre Châtelet et Montparnasse jusqu'au 18 novembre. »\nWhat should travelers expect?",
                options = listOf(
                    "Replacement buses every 8 minutes between Châtelet and Montparnasse",
                    "Line 4 is permanently closed after November 18",
                    "Tickets cost 8 euros more during construction",
                    "Only night buses are running"
                ),
                correctIndex = 0,
                explanation = "Un service de bus de remplacement est assuré toutes les 8 minutes."
            ),
            AssessmentQuestion(
                id = "ce_b1_2",
                prompt = "[$exam • B1 Lexique] Complete the job message:\n« Je me permets de vous envoyer ma ___ pour le poste de conseiller. »",
                options = listOf("candidature", "facture", "pénurie", "grève"),
                correctIndex = 0,
                explanation = "Envoyer sa candidature = submit one's application."
            ),
            AssessmentQuestion(
                id = "ce_b1_3",
                prompt = "[$exam • B1 Structure] Choose the accurate B1 connector sentence:",
                options = listOf(
                    "Grâce à vos conseils, j'ai réussi mon entretien.",
                    "À cause de vos conseils, j'ai réussi brillamment.",
                    "Malgré que j'ai révisé, j'ai réussi.",
                    "Parce que vos conseils, j'ai réussi."
                ),
                correctIndex = 0,
                explanation = "Grâce à (+ noun) expresses positive cause."
            ),
            AssessmentQuestion(
                id = "ce_b1_4",
                prompt = "[$exam • B1 CE] Read the community announcement:\n« La médiathèque restera ouverte jusqu'à 20h les mardis et jeudis afin de permettre aux salariés et aux étudiants d'emprunter des ouvrages après leurs activités. »\nWhy were evening hours extended?",
                options = listOf(
                    "So workers and students can borrow books after work or classes",
                    "To host weekend concerts",
                    "Because mornings are closed permanently",
                    "To charge extra late fees"
                ),
                correctIndex = 0,
                explanation = "Afin de permettre aux salariés et aux étudiants d'emprunter après leurs activités."
            ),
            AssessmentQuestion(
                id = "ce_b1_5",
                prompt = "[$exam • B1 Structure] Complete with the right relative pronoun:\n« Voici le quartier ___ j'ai vécu pendant trois ans. »",
                options = listOf("où", "dont", "que", "qui"),
                correctIndex = 0,
                explanation = "Où replaces a location ('dans ce quartier')."
            )
        )
        "C1" -> listOf(
            AssessmentQuestion(
                id = "ce_c1_1",
                prompt = "[$exam • C1 CE] Read the editorial:\n« Loin de signer la fin des librairies indépendantes, l'essor du livre numérique semble avoir ravivé le goût du conseil personnalisé et des rencontres littéraires de proximité. »\nWhat is the author's nuanced thesis?",
                options = listOf(
                    "Digital reading unexpectedly rekindled interest in tailored independent bookshops",
                    "Independent bookstores are collapsing due to e-books",
                    "Literary events have moved strictly online",
                    "Booksellers are raising prices to survive"
                ),
                correctIndex = 0,
                explanation = "Loin de signer la fin... ravivé le goût du conseil personnalisé."
            ),
            AssessmentQuestion(
                id = "ce_c1_2",
                prompt = "[$exam • C1 Structure] Select the sentence free of prepositional or mood errors:",
                options = listOf(
                    "Il convient de pallier ces lacunes avant qu'il ne soit trop tard.",
                    "Il convient de pallier à ces lacunes avant qu'il est trop tard.",
                    "Bien qu'il a pris du recul, il pallie aux retards.",
                    "Quoi que cette mesure soit stricte, elle pallie contre les abus."
                ),
                correctIndex = 0,
                explanation = "Pallier is directly transitive (no à!), and avant que takes the subjunctive (ne soit)."
            ),
            AssessmentQuestion(
                id = "ce_c1_3",
                prompt = "[$exam • C1 Lexique] Complete the policy critique:\n« Une subvention mal ciblée risque de produire des effets ___ contraires à l'objectif initial. »",
                options = listOf("pervers", "pérennes", "bénéfiques", "anodins"),
                correctIndex = 0,
                explanation = "Effets pervers = unintended counterproductive consequences."
            ),
            AssessmentQuestion(
                id = "ce_c1_4",
                prompt = "[$exam • C1 CE] Interpret the author's tone:\n« Quant à prétendre que l'automatisation résoudra seule la pénurie de main-d'œuvre, c'est faire preuve d'un angélisme désarmant. »\nWhat is the writer's stance?",
                options = listOf(
                    "Critically skeptical of naive over-optimism toward automation",
                    "Enthusiastically in favor of full automation",
                    "Neutral and uncommitted",
                    "Optimistic that labor shortages will vanish immediately"
                ),
                correctIndex = 0,
                explanation = "Faire preuve d'un angélisme désarmant criticizes naive idealism."
            ),
            AssessmentQuestion(
                id = "ce_c1_5",
                prompt = "[$exam • C1 Lexique] Choose the exact match for « quoi qu'il en soit »:",
                options = listOf(
                    "Be that as it may / in any event",
                    "Although it is obvious",
                    "Because nothing changed",
                    "Provided that it lasts"
                ),
                correctIndex = 0,
                explanation = "Quoi qu'il en soit pivots gracefully regardless of prior objections."
            )
        )
        else -> listOf(
            AssessmentQuestion(
                id = "ce_b2_1",
                prompt = "[$exam • B2 Lexique] Choose the precise verb:\n« La municipalité encourage les habitants à ___ les transports en commun afin de désengorger le centre-ville. »",
                options = listOf("privilégier", "empêcher", "négliger", "subir"),
                correctIndex = 0,
                explanation = "Privilégier = favor/prioritize; désengorger = relieve congestion."
            ),
            AssessmentQuestion(
                id = "ce_b2_2",
                prompt = "[$exam • B2 Structure] Identify the grammatically sound sentence:",
                options = listOf(
                    "Bien que le loyer ait augmenté, le quartier reste très prisé.",
                    "Bien que le loyer a augmenté, le quartier reste très prisé.",
                    "Malgré que le loyer augmentera, le quartier reste prisé.",
                    "Grâce à la hausse du loyer, personne ne peut payer."
                ),
                correctIndex = 0,
                explanation = "Bien que requires the subjunctive (ait augmenté), and prisé means sought-after."
            ),
            AssessmentQuestion(
                id = "ce_b2_3",
                prompt = "[$exam • B2 CE] Read the press excerpt:\n« Si les ventes de vélos électriques connaissent un essor remarquable, les collectivités soulignent toutefois l'urgence d'aménager des pistes sécurisées pour éviter les accidents. »\nWhat challenge does the article highlight?",
                options = listOf(
                    "Safe dedicated bike lanes are urgently needed alongside rising e-bike sales",
                    "E-bike sales have dropped sharply this year",
                    "Cities plan to ban bicycles downtown",
                    "Helmets are no longer required"
                ),
                correctIndex = 0,
                explanation = "Soulignent l'urgence d'aménager des pistes sécurisées."
            ),
            AssessmentQuestion(
                id = "ce_b2_4",
                prompt = "[$exam • B2 Lexique] Complete the formal closing:\n« Je vous prie d'___, Madame la Directrice, mes salutations distinguées. »",
                options = listOf("agréer", "donner", "prendre", "faire"),
                correctIndex = 0,
                explanation = "Je vous prie d'agréer... is the essential TEF/TCF formal letter closing."
            ),
            AssessmentQuestion(
                id = "ce_b2_5",
                prompt = "[$exam • B2 Structure] Third conditional accuracy:\n« Si nous avions réservé plus tôt, nous ___ payé moins cher. »",
                options = listOf("aurions", "serions", "avons", "avions"),
                correctIndex = 0,
                explanation = "Payer takes avoir → conditionnel passé nous aurions payé."
            )
        )
    }

    // Level- and Exam-Specific CO (Listening Comprehension)
    fun listeningQuestions(exam: String, cefr: String): List<AssessmentQuestion> = when (cefr) {
        "B1" -> listOf(
            AssessmentQuestion(
                id = "co_b1_1",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B1 CO] Listen to Claire's voicemail. What does she ask Marc to do?",
                frenchAudioPrompt = "Salut Marc, c'est Claire. Mon train vient d'être retardé d'une demi-heure. Pourrais-tu prévenir le client que nous commencerons la réunion à dix heures et demie au lieu de dix heures ?",
                options = listOf(
                    "Notify the client that the meeting will start at 10:30 instead of 10:00",
                    "Cancel the meeting and book a hotel",
                    "Pick her up at the airport at 10:00",
                    "Send the final contract right away"
                ),
                correctIndex = 0,
                explanation = "Prévenir le client + dix heures et demie au lieu de dix heures."
            ),
            AssessmentQuestion(
                id = "co_b1_2",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B1 CO] Listen to the pharmacy announcement:",
                frenchAudioPrompt = "Votre commande de médicaments est arrivée. Vous pouvez venir la retirer à la caisse numéro deux avant dix-neuf heures avec votre ordonnance.",
                options = listOf(
                    "Pick up the order at counter 2 before 7 PM with the prescription",
                    "Call the doctor tomorrow morning",
                    "Pay online before noon",
                    "Wait until next week for delivery"
                ),
                correctIndex = 0,
                explanation = "Caisse numéro deux, avant 19h, avec votre ordonnance."
            ),
            AssessmentQuestion(
                id = "co_b1_3",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B1 CO] Listen to the weather & travel update:",
                frenchAudioPrompt = "En raison de vents violents sur la côte, les traversées en ferry prévues cet après-midi sont reportées à demain matin.",
                options = listOf(
                    "Afternoon ferry crossings are postponed until tomorrow morning due to high winds",
                    "Ferries are departing every 15 minutes",
                    "High winds have completely subsided",
                    "Trains replaced the morning ferry"
                ),
                correctIndex = 0,
                explanation = "Reportées à demain matin = postponed until tomorrow morning."
            ),
            AssessmentQuestion(
                id = "co_b1_4",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B1 CO] Listen to the customer service call. What solution is offered?",
                frenchAudioPrompt = "Nous sommes sincèrement désolés pour ce colis endommagé. Je vous propose soit un remboursement intégral sous quarante-huit heures, soit l'envoi immédiat d'un nouvel article sans frais.",
                options = listOf(
                    "A full refund within 48 hours or a free immediate replacement",
                    "A 20% discount voucher only",
                    "In-store repair in two weeks",
                    "Returning the package at the buyer's expense"
                ),
                correctIndex = 0,
                explanation = "Remboursement intégral sous 48h ou envoi immédiat sans frais."
            )
        )
        "C1" -> listOf(
            AssessmentQuestion(
                id = "co_c1_1",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • C1 CO] Listen to the cultural economist's analysis:",
                frenchAudioPrompt = "Sous couvert de démocratiser la culture, les plateformes algorithmiques tendent paradoxalement à uniformiser les goûts, reléguant les œuvres singulières aux marges de la visibilité.",
                options = listOf(
                    "While claiming to broaden access, algorithms often homogenize taste and marginalize niche works",
                    "Algorithms consistently promote independent avant-garde art above all else",
                    "Cultural platforms are losing subscribers rapidly",
                    "Subscribers refuse any algorithm recommendations"
                ),
                correctIndex = 0,
                explanation = "Sous couvert de... uniformiser les goûts, reléguant aux marges."
            ),
            AssessmentQuestion(
                id = "co_c1_2",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • C1 CO] Listen to the urban planner's critique:",
                frenchAudioPrompt = "Autant la végétalisation des façades améliore l'esthétique urbaine, autant son impact thermique demeure anecdotique faute d'une refonte globale des matériaux de voirie.",
                options = listOf(
                    "Green facades boost aesthetics, but thermal benefits remain minor without wider street material reform",
                    "Green facades solve urban heat islands on their own",
                    "Street paving materials don't affect temperature",
                    "Residents opposed greener buildings visually"
                ),
                correctIndex = 0,
                explanation = "Autant... autant... + anecdotique faute d'une refonte globale."
            ),
            AssessmentQuestion(
                id = "co_c1_3",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • C1 CO] Listen to the historian's nuance:",
                frenchAudioPrompt = "Gardons-nous d'analyser le XIXe siècle à l'aune de nos catégories contemporaines ; chaque époque obéit à des arbitrages qui lui sont propres.",
                options = listOf(
                    "Avoid judging the 19th century strictly through modern frameworks, as each era has its own context",
                    "Modern standards apply identically to every century",
                    "Nineteenth-century history is largely irrelevant today",
                    "Historians agree on a single moral lens"
                ),
                correctIndex = 0,
                explanation = "À l'aune de = by the yardstick/measure of; gardons-nous de = let us beware of."
            ),
            AssessmentQuestion(
                id = "co_c1_4",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • C1 CO] Listen to the policy debate excerpt:",
                frenchAudioPrompt = "Quoi qu'on pense des modalités fiscales envisagées, personne ne conteste plus l'impératif d'une souveraineté énergétique accrue à l'horizon 2035.",
                options = listOf(
                    "Despite disagreements over tax details, virtually everyone agrees greater energy independence by 2035 is essential",
                    "Tax policy is completely uncontroversial",
                    "Nobody views energy independence as urgent",
                    "The 2035 target was cancelled"
                ),
                correctIndex = 0,
                explanation = "Quoi qu'on pense de... personne ne conteste plus l'impératif de..."
            )
        )
        else -> listOf(
            AssessmentQuestion(
                id = "co_b2_1",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B2 CO] Listen to the radio announcement. Why is the museum opening late?",
                frenchAudioPrompt = "Chers auditeurs, en raison du vernissage de l'exposition consacrée à l'architecture durable, le Musée des Beaux-Arts ouvrira exceptionnellement ses portes à midi ce jeudi.",
                options = listOf(
                    "Because of an exhibition opening (vernissage) on sustainable architecture",
                    "Because of a power outage",
                    "Because Thursday is a national holiday",
                    "Because ticket prices are changing"
                ),
                correctIndex = 0,
                explanation = "En raison du vernissage... ouvrira exceptionnellement à midi."
            ),
            AssessmentQuestion(
                id = "co_b2_2",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B2 CO] Listen to the debate excerpt. What is the speaker's stance on the 4-day workweek?",
                frenchAudioPrompt = "Si la semaine de quatre jours séduit par la promesse d'un meilleur équilibre de vie, elle ne saurait toutefois s'appliquer uniformément à tous les secteurs sans repenser l'organisation des équipes.",
                options = listOf(
                    "Cautiously nuanced: appealing for balance, yet requires tailoring by sector",
                    "Completely opposed in every industry",
                    "Unconditionally in favor starting next week",
                    "Only useful for remote freelancers"
                ),
                correctIndex = 0,
                explanation = "Toutefois + ne saurait s'appliquer uniformément signals a nuanced conditional stance."
            ),
            AssessmentQuestion(
                id = "co_b2_3",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B2 CO] Listen to the commuter interview:",
                frenchAudioPrompt = "Avant, je perdais deux heures par jour dans les bouchons ; depuis que j'ai adopté le train combiné au vélo pliant, j'arrive détendu au bureau.",
                options = listOf(
                    "Combining train and folding bike replaced a stressful 2-hour traffic commute",
                    "Traffic jams got two hours shorter",
                    "The speaker misses driving daily",
                    "Trains don't allow folding bikes"
                ),
                correctIndex = 0,
                explanation = "Bouchons = traffic jams; détendu = relaxed."
            ),
            AssessmentQuestion(
                id = "co_b2_4",
                kind = QuestionKind.LISTENING_CHOICE,
                prompt = "[$exam • B2 CO] Listen to the housing report:",
                frenchAudioPrompt = "Bien que les taux d'intérêt se soient légèrement stabilisés, l'offre de logements familiaux reste nettement inférieure à la demande dans la métropole.",
                options = listOf(
                    "Even with steadier interest rates, family housing supply still lags far behind demand",
                    "There are too many empty family apartments",
                    "Interest rates doubled overnight",
                    "Prices dropped below demand"
                ),
                correctIndex = 0,
                explanation = "Offre nettement inférieure à la demande."
            )
        )
    }

    fun fullMockExamQuestions(exam: String, cefr: String): List<AssessmentQuestion> {
        val ce = readingQuestions(exam, cefr)
        val co = listeningQuestions(exam, cefr)
        return ce + co
    }

    val writingPrompts: List<WritingPromptTask> = listOf(
        WritingPromptTask(
            id = "ee_tef_a",
            exam = "TEF",
            sectionLabel = "Section A • Fait divers (Suite d'article)",
            cefrTarget = "B1–B2 / NCLC 6–7+",
            title = "Un chat sauve une bibliothèque de quartier",
            instructions = "Continue this news story in at least 80 words using past tenses (passé composé & imparfait):\n« Hier matin, les habitants du quartier Saint-Denis ont eu une surprise de taille en découvrant que... »",
            minWords = 80,
            suggestedMinutes = 25
        ),
        WritingPromptTask(
            id = "ee_tef_b",
            exam = "TEF",
            sectionLabel = "Section B • Lettre d'argumentation",
            cefrTarget = "B2–C1 / NCLC 7–9",
            title = "Interdire les voitures dans le centre historique ?",
            instructions = "Write a structured formal letter to the editor (min 160 words) taking a clear stance on banning private cars downtown. Include formal greeting, 3 developed arguments with connectors, and closing formula.",
            minWords = 160,
            suggestedMinutes = 35
        ),
        WritingPromptTask(
            id = "ee_tcf_t1",
            exam = "TCF",
            sectionLabel = "Tâche 1 • Message personnel / professionnel",
            cefrTarget = "A2–B1 / NCLC 4–5",
            title = "Inviter un collègue francophone à un événement",
            instructions = "Write a clear, warm 60–100 word email inviting a new colleague to a Friday cultural festival: give date, place, transport tip, and ask if they have dietary preferences.",
            minWords = 60,
            suggestedMinutes = 15
        ),
        WritingPromptTask(
            id = "ee_tcf_t2",
            exam = "TCF",
            sectionLabel = "Tâche 2 • Récit & opinion (Blog / Courrier)",
            cefrTarget = "B1–B2 / NCLC 6–7",
            title = "Raconter une expérience de bénévolat marquante",
            instructions = "Describe a memorable volunteer or community project (120+ words). Mix narrative past tenses with personal reflections on what it taught you.",
            minWords = 120,
            suggestedMinutes = 20
        ),
        WritingPromptTask(
            id = "ee_tcf_t3",
            exam = "TCF",
            sectionLabel = "Tâche 3 • Synthèse & Prise de position",
            cefrTarget = "B2–C1 / NCLC 7–10",
            title = "L'intelligence artificielle à l'école",
            instructions = "Compare the two viewpoints in your own words (personalized tutoring vs risk of cognitive over-reliance), then defend your balanced stance (min 140 words).",
            minWords = 140,
            suggestedMinutes = 25
        )
    )

    val speakingPrompts: List<SpeakingPromptTask> = listOf(
        SpeakingPromptTask(
            id = "eo_tef_a",
            exam = "TEF",
            sectionLabel = "Section A • Prise d'informations",
            cefrTarget = "B1–B2 / NCLC 6–7",
            title = "Renseignements sur un cours de cuisine",
            scenario = "You are calling an artisan cooking school in Montreal/Paris about an advertisement. Ask 6–8 clear, polite (vous) questions about schedule, price, ingredients, skill level, and refund policy.",
            bulletHints = listOf(
                "Greet formally & mention the ad you saw",
                "Ask about schedules, group size, and pricing",
                "Ask whether vegetarian options or certificates are included"
            ),
            suggestedMinutes = 5
        ),
        SpeakingPromptTask(
            id = "eo_tef_b",
            exam = "TEF",
            sectionLabel = "Section B • Persuasion d'un ami",
            cefrTarget = "B2–C1 / NCLC 7–9",
            title = "Convaincre un ami d'adopter le covoiturage",
            scenario = "Your friend insists on driving alone 45 minutes every day. Persuade them (tu) to join your carpool by highlighting cost savings, ecology, and flexibility—and preempt possible objections.",
            bulletHints = listOf(
                "Present financial & environmental benefits clearly",
                "Reassure them about flexible return hours",
                "Use connectors like 'certes', 'cependant', 'en plus'"
            ),
            suggestedMinutes = 10
        ),
        SpeakingPromptTask(
            id = "eo_tcf_t1",
            exam = "TCF",
            sectionLabel = "Tâche 1 • Entretien dirigé",
            cefrTarget = "A2–B1 / NCLC 4–6",
            title = "Présenter votre parcours, ville & objectifs",
            scenario = "Speak naturally for ~2 minutes introducing your background, daily routine, favorite hobbies in your city, and why you are learning French.",
            bulletHints = listOf(
                "Cover past experience (passé composé) and current work (présent)",
                "Mention concrete future plans (futur simple / proche)"
            ),
            suggestedMinutes = 2
        ),
        SpeakingPromptTask(
            id = "eo_tcf_t2",
            exam = "TCF",
            sectionLabel = "Tâche 2 • Exercice en interaction",
            cefrTarget = "B1–B2 / NCLC 5–7",
            title = "Organiser un week-end à la montagne",
            scenario = "Ask a friend questions to plan a shared cabin weekend: dates, train vs car transport, budget per person, food, and hiking gear.",
            bulletHints = listOf(
                "Prepare 6–8 varied open & closed questions",
                "React naturally and propose compromises"
            ),
            suggestedMinutes = 5
        ),
        SpeakingPromptTask(
            id = "eo_tcf_t3",
            exam = "TCF",
            sectionLabel = "Tâche 3 • Exposé d'opinion",
            cefrTarget = "B2–C1 / NCLC 7–10",
            title = "Faut-il encourager le télétravail permanent ?",
            scenario = "Deliver a structured 3–4 minute spoken argument weighing productivity, urban housing costs, team cohesion, and mental well-being.",
            bulletHints = listOf(
                "Introduce the societal debate smoothly",
                "Give 2 advantages and 1 limitation with examples",
                "Conclude with a nuanced recommendation"
            ),
            suggestedMinutes = 5
        )
    )
}
