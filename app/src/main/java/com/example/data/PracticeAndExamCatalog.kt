package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.PronunciationGuide
import com.example.model.QuestionKind
import com.example.model.SpeakingPromptTask
import com.example.model.StudyCard
import com.example.model.WritingPromptTask

object PracticeAndExamCatalog {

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
            AssessmentQuestion("qz_g2", QuestionKind.MULTIPLE_CHOICE, "Pick the correct sentence:", null, listOf("C'est la ville où je suis né.", "C'est la ville que je suis né.", "C'est la ville qui je suis né.", "C'est la ville dont je suis né."), 0, "Où is the relative pronoun for places and time."),
            AssessmentQuestion("qz_g3", QuestionKind.FILL_BLANK, "« J'ai besoin ___ ce document. » (Wait—replace with pronoun: « J'___ ai besoin. »)", null, listOf("en", "y", "le", "lui"), 0, "Avoir besoin DE quelque chose → en."),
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
            AssessmentQuestion("qz_e4", QuestionKind.MULTIPLE_CHOICE, "Which word means 'actually / currently' (false friend alert!)?", null, listOf("actuellement = currently", "actuellement = actually", "éventuellement = eventually", "librairie = library"), 0, "Actuellement means 'currently'; 'actually' is 'en fait'.")
        )
    }

    // TEF & TCF Reading & Grammar (CE & Lexique)
    fun readingQuestions(exam: String, cefr: String): List<AssessmentQuestion> = listOf(
        AssessmentQuestion(
            id = "ce_1",
            prompt = "[$exam • $cefr CE] Read the notice:\n« En raison de travaux sur la ligne 4, un service de bus de remplacement est assuré toutes les 8 minutes entre Châtelet et Montparnasse jusqu'au 18 novembre. »\nWhat should travelers expect?",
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
            id = "ce_2",
            prompt = "[$exam • $cefr Lexique] Choose the word that best completes the sentence:\n« La municipalité encourage les habitants à ___ les transports en commun afin de désengorger le centre-ville. »",
            options = listOf("privilégier", "empêcher", "négliger", "subir"),
            correctIndex = 0,
            explanation = "Privilégier means to favor/prioritize; désengorger means to relieve congestion."
        ),
        AssessmentQuestion(
            id = "ce_3",
            prompt = "[$exam • $cefr Structure] Identify the grammatically accurate sentence:",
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
            id = "ce_4",
            prompt = "[$exam • $cefr CE] Read the editorial excerpt:\n« Loin de signer la fin des librairies indépendantes, l'essor du livre numérique semble avoir ravivé le goût du conseil personnalisé et des rencontres littéraires de proximité. »\nWhat is the author's main point?",
            options = listOf(
                "E-books have actually renewed appreciation for personalized independent bookstores",
                "Independent bookstores are disappearing rapidly",
                "Readers no longer attend literary events",
                "Digital books are more expensive than print"
            ),
            correctIndex = 0,
            explanation = "Loin de signer la fin... ravivé le goût du conseil personnalisé."
        ),
        AssessmentQuestion(
            id = "ce_5",
            prompt = "[$exam • $cefr Lexique] Complete the formal correspondence:\n« Je vous prie d'___, Madame, mes salutations distinguées. »",
            options = listOf("agréer", "donner", "prendre", "faire"),
            correctIndex = 0,
            explanation = "Je vous prie d'agréer... is the standard formal sign-off formula in TEF/TCF."
        )
    )

    // TEF & TCF Listening Comprehension (CO)
    fun listeningQuestions(exam: String, cefr: String): List<AssessmentQuestion> = listOf(
        AssessmentQuestion(
            id = "co_1",
            kind = QuestionKind.LISTENING_CHOICE,
            prompt = "[$exam • $cefr CO] Listen to the radio announcement. Why is the museum opening late?",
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
            id = "co_2",
            kind = QuestionKind.LISTENING_CHOICE,
            prompt = "[$exam • $cefr CO] Listen to Claire's voicemail. What does she ask Marc to do?",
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
            id = "co_3",
            kind = QuestionKind.LISTENING_CHOICE,
            prompt = "[$exam • $cefr CO] Listen to the debate excerpt. What is the speaker's stance on the 4-day workweek?",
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
            id = "co_4",
            kind = QuestionKind.LISTENING_CHOICE,
            prompt = "[$exam • $cefr CO] Listen to the customer service call. What solution is offered?",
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

    val writingPrompts: List<WritingPromptTask> = listOf(
        WritingPromptTask(
            id = "ee_tef_a",
            exam = "TEF",
            sectionLabel = "Section A • Fait divers (Suite d'article)",
            cefrTarget = "B2 / NCLC 7+",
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
            instructions = "Write a structured letter to the editor (min 140 words) taking a clear position on banning private cars downtown. Support your view with 3 developed arguments, connectors, and formal salutation.",
            minWords = 140,
            suggestedMinutes = 35
        ),
        WritingPromptTask(
            id = "ee_tcf_t3",
            exam = "TCF",
            sectionLabel = "Tâche 3 • Synthèse & Prise de position",
            cefrTarget = "B2–C1",
            title = "L'intelligence artificielle à l'école",
            instructions = "Compare the two common viewpoints (personalized tutoring vs risk of over-reliance) and state your own balanced opinion in clear, nuanced French (min 120 words).",
            minWords = 120,
            suggestedMinutes = 30
        )
    )

    val speakingPrompts: List<SpeakingPromptTask> = listOf(
        SpeakingPromptTask(
            id = "eo_tef_a",
            exam = "TEF",
            sectionLabel = "Section A • Prise d'informations",
            cefrTarget = "B1–B2",
            title = "Renseignements sur un cours de cuisine",
            scenario = "You are calling an artisan cooking school in Montreal/Paris about an advertisement. Ask 6–8 clear, polite questions about schedule, price, ingredients, skill level, and refund policy.",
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
            cefrTarget = "B2–C1",
            title = "Convaincre un ami d'adopter le covoiturage",
            scenario = "Your friend insists on driving alone 45 minutes every day. Persuade them to join your carpool by highlighting cost savings, ecology, and flexibility—and address possible objections.",
            bulletHints = listOf(
                "Present financial & environmental benefits clearly",
                "Reassure them about flexible return hours",
                "Use connectors like 'certes', 'cependant', 'en plus'"
            ),
            suggestedMinutes = 10
        ),
        SpeakingPromptTask(
            id = "eo_tcf_t3",
            exam = "TCF",
            sectionLabel = "Tâche 3 • Exposé d'opinion",
            cefrTarget = "B2–C1",
            title = "Faut-il encourager le télétravail permanent ?",
            scenario = "Deliver a structured 2–4 minute spoken argument weighing productivity, urban housing costs, team cohesion, and mental well-being.",
            bulletHints = listOf(
                "Introduce the societal debate smoothly",
                "Give 2 advantages and 1 limitation with examples",
                "Conclude with a nuanced recommendation"
            ),
            suggestedMinutes = 5
        )
    )
}
