package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchIntermediateCurriculum {

    val b1Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b1_u1",
            cefr = CefrLevel.B1,
            orderInLevel = 1,
            title = "Unit 7 • Pronouns, Future & Workplace (NCLC 5)",
            description = "Master COD/COI/Y/EN pronouns, simple future, and formal workplace French.",
            trophyTitle = "B1 Professional Fluency Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u1_l1",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Object Pronouns (COD, COI, Y, EN)",
                    subtitle = "Je lui parle, j'y vais, j'en veux",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard(
                            "Je lui ai envoyé le dossier ce matin.",
                            "I sent him/her the file this morning.",
                            "/ʒə lɥi ɛ ɑ̃.vwa.je lə do.sje/",
                            "COI: lui replaces 'à + singular person'; leur replaces 'à + plural people'."
                        ),
                        StudyCard(
                            "Tu vas à Paris ? Oui, j'y vais demain.",
                            "Going to Paris? Yes, I'm going there tomorrow.",
                            "/ʒi vɛ də.mɛ̃/",
                            "Y replaces locations (à, dans, sur, chez) or 'à + thing' (Je m'y intéresse)."
                        ),
                        StudyCard(
                            "Du café ? Oui, j'en prends volontiers.",
                            "Coffee? Yes, I'll gladly have some.",
                            "/ʒɑ̃ pʁɑ̃ vɔ.lɔ̃.tje/",
                            "En replaces 'de + noun', partitives (du/de la/des), or numbers with omitted nouns."
                        ),
                        StudyCard(
                            "Cette lettre ? Je l'ai déjà écrite.",
                            "This letter? I have already written it.",
                            "/ʒə le de.ʒa e.kʁit/",
                            "With avoir, when a Direct Object (l' = la lettre) precedes the verb, agree the participle!"
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u1_l1_q1",
                            QuestionKind.FILL_BLANK,
                            "Replace 'à mon collègue': « Je ___ téléphone tout de suite. »",
                            null,
                            listOf("lui", "le", "y", "en"),
                            0,
                            "Téléphoner À quelqu'un → indirect object pronoun lui."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l1_q2",
                            QuestionKind.FILL_BLANK,
                            "Replace 'à Lyon': « Tu habites à Lyon ? Oui, j'___ habite depuis 3 ans. »",
                            null,
                            listOf("y", "en", "lui", "le"),
                            0,
                            "Y replaces a location introduced by à."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l1_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen and choose the meaning:",
                            "Des croissants ? J'en ai acheté quatre.",
                            listOf(
                                "Croissants? I bought four of them.",
                                "I gave them to four friends.",
                                "I'm going there at four.",
                                "I forgot the croissants."
                            ),
                            0,
                            "En replaces 'of them' when a quantity is specified."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l1_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which sentence has accurate COD agreement?",
                            null,
                            listOf(
                                "La lettre ? Je l'ai écrite hier.",
                                "La lettre ? Je l'ai écrit hier.",
                                "La lettre ? Je lui ai écrite.",
                                "La lettre ? J'en ai écrite."
                            ),
                            0,
                            "l' refers to la lettre (fem. sing.) before avoir → écrite."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l1_q5",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which pronoun replaces 'de ce projet' in 'Nous parlons de ce projet'?",
                            null,
                            listOf(
                                "en (Nous en parlons)",
                                "y (Nous y parlons)",
                                "lui (Nous lui parlons)",
                                "le (Nous le parlons)"
                            ),
                            0,
                            "Parler DE quelque chose → en."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l2",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Simple Future & Hypotheses",
                    subtitle = "Si + présent → futur simple",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard(
                            "Si tu viens à Montréal, nous irons au Vieux-Port.",
                            "If you come to Montreal, we will go to the Old Port.",
                            "/nu.z‿i.ʁɔ̃/",
                            "Real conditions: Si + présent → futur simple. Never put futur simple right after 'si'!"
                        ),
                        StudyCard(
                            "L'année prochaine, je parlerai couramment.",
                            "Next year, I will speak fluently.",
                            "/ʒə paʁ.lə.ʁe ku.ʁa.mɑ̃/",
                            "Regular future = infinitive (drop -e for -RE) + -ai, -as, -a, -ons, -ez, -ont."
                        ),
                        StudyCard(
                            "Ce sera prêt dès lundi matin.",
                            "It will be ready as early as Monday morning.",
                            "/sə sə.ʁa pʁɛ/",
                            "Key irregular stems: être → ser-, avoir → aur-, aller → ir-, faire → fer-, savoir → saur-."
                        ),
                        StudyCard(
                            "Lorsque vous aurez le certificat, contactez-nous.",
                            "When you have the certificate, contact us.",
                            "/vu.z‿o.ʁe/",
                            "After quand, lorsque, dès que, French uses future tense when referring to future events!"
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u1_l2_q1",
                            QuestionKind.FILL_BLANK,
                            "Complete the hypothesis: « S'il fait beau, nous ___ une randonnée. »",
                            null,
                            listOf("ferons", "faisons", "ferions", "avons fait"),
                            0,
                            "Si + present → futur simple (nous ferons)."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l2_q2",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which future sentence is grammatically accurate?",
                            null,
                            listOf(
                                "Si j'ai le temps, je t'appellerai.",
                                "Si j'aurai le temps, je t'appellerai.",
                                "Si j'ai le temps, je t'appelais.",
                                "Si j'avais le temps, je t'appellerai."
                            ),
                            0,
                            "Use present after Si when the result is in futur simple."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l2_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the forecast:",
                            "Il pleuvra demain matin, mais le soleil reviendra.",
                            listOf(
                                "It will rain tomorrow morning, but the sun will return.",
                                "It rained yesterday morning.",
                                "It would rain if we stayed.",
                                "It is snowing right now."
                            ),
                            0,
                            "Pleuvra (pleuvoir) and reviendra (revenir) are in the future."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l2_q4",
                            QuestionKind.FILL_BLANK,
                            "Irregular future of savoir: « Bientôt, vous ___ tout. »",
                            null,
                            listOf("saurez", "saverez", "serez", "ferez"),
                            0,
                            "Savoir → saur- → vous saurez."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l3",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Workplace & Interview French",
                    subtitle = "Entretien, compétences & politesse pro",
                    xpReward = 60,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard(
                            "Je souhaiterais postuler à ce poste.",
                            "I would like to apply for this position.",
                            "/ʒə swɛ.tə.ʁɛ pɔs.ty.le/",
                            "Je souhaiterais + infinitive elevates cover letters and TEF Section A/B."
                        ),
                        StudyCard(
                            "J'ai acquis cinq ans d'expérience en gestion.",
                            "I gained five years of experience in management.",
                            "/ʒɛ a.ki/",
                            "Acquérir → acquis; pair with 'au sein d'une équipe' (within a team)."
                        ),
                        StudyCard(
                            "Pourriez-vous me préciser les horaires ?",
                            "Could you clarify the schedule for me?",
                            "/pu.ʁje vu mə pʁe.si.ze/",
                            "Conditional Pourriez-vous sounds courteous and professional."
                        ),
                        StudyCard(
                            "Je reste à votre disposition pour un entretien.",
                            "I remain at your disposal for an interview.",
                            "/ʒə ʁɛst a vɔtʁ dis.po.zi.sjɔ̃/",
                            "Standard closing formula for professional French emails."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u1_l3_q1",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which opening is best for a formal job application?",
                            null,
                            listOf(
                                "Je souhaiterais vous proposer ma candidature.",
                                "Salut, je veux le job !",
                                "Donnez-moi un entretien.",
                                "C'est combien le salaire ?"
                            ),
                            0,
                            "Souhaiterais + proposer ma candidature is polished B1+ French."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l3_q2",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the interview response:",
                            "J'ai travaillé en équipe pendant quatre ans.",
                            listOf(
                                "I worked in a team for four years.",
                                "I prefer working alone.",
                                "I will start next Monday.",
                                "I don't have any experience."
                            ),
                            0,
                            "Travailler en équipe = teamwork."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l3_q3",
                            QuestionKind.FILL_BLANK,
                            "Polite request: « ___ -vous me rappeler demain ? »",
                            null,
                            listOf("Pourriez", "Pouvez", "Peux", "Pourra"),
                            0,
                            "Pourriez-vous is the polite conditional form."
                        ),
                        AssessmentQuestion(
                            "b1_u1_l3_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "What does « mettre en valeur » mean on a CV?",
                            null,
                            listOf("To highlight / showcase", "To cancel", "To postpone", "To pay back"),
                            0,
                            "Mettre en valeur = to showcase skills or achievements."
                        )
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion(
                    "b1_u1_rev_1",
                    QuestionKind.FILL_BLANK,
                    "Complete with pronouns: « Mes parents ? Je ___ écris souvent et je ___ rends visite. »",
                    null,
                    listOf("leur / leur", "les / les", "lui / y", "en / leur"),
                    0,
                    "Écrire À quelqu'un and rendre visite À quelqu'un both take leur."
                ),
                AssessmentQuestion(
                    "b1_u1_rev_2",
                    QuestionKind.MULTIPLE_CHOICE,
                    "Choose the accurate conditional chain:",
                    null,
                    listOf(
                        "Si nous partons tôt, nous arriverons à l'heure.",
                        "Si nous partirons tôt, nous arriverons à l'heure.",
                        "Si nous partions tôt, nous arriverons.",
                        "Si nous partons tôt, nous arrivions."
                    ),
                    0,
                    "Si + présent → futur simple."
                ),
                AssessmentQuestion(
                    "b1_u1_rev_3",
                    QuestionKind.LISTENING_CHOICE,
                    "Listen carefully:",
                    "Tu as du thé ? Oui, j'en ai rapporté du Japon.",
                    listOf(
                        "Do you have tea? Yes, I brought some back from Japan.",
                        "Are you going to Japan? Yes, tomorrow.",
                        "Did you call him? Yes, yesterday.",
                        "I wrote the report."
                    ),
                    0,
                    "En replaces 'du thé'."
                ),
                AssessmentQuestion(
                    "b1_u1_rev_4",
                    QuestionKind.FILL_BLANK,
                    "Complete: « Les clés ? Oui, je ___ ai posées sur la table. »",
                    null,
                    listOf("les", "leur", "en", "y"),
                    0,
                    "Poser quelque chose → direct object les (with fem. plural agreement posées)."
                ),
                AssessmentQuestion(
                    "b1_u1_rev_5",
                    QuestionKind.MULTIPLE_CHOICE,
                    "Best polite question in a TEF speaking role-play:",
                    null,
                    listOf(
                        "Pourriez-vous m'indiquer les conditions d'inscription ?",
                        "Dis-moi les conditions.",
                        "Tu me donnes les papiers ?",
                        "Je sais pas."
                    ),
                    0,
                    "Pourriez-vous m'indiquer is ideal for TEF Section A/B."
                )
            )
        ),
        CurriculumUnit(
            id = "b1_u2",
            cefr = CefrLevel.B1,
            orderInLevel = 2,
            title = "Unit 8 • Connectors, Subjunctive & Relatives (NCLC 5–6)",
            description = "Link complex clauses with qui/que/où/dont and master subjunctive triggers.",
            trophyTitle = "B1 Salon Debater Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u2_l1",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Discourse Connectors",
                    subtitle = "Cependant, en revanche, grâce à, malgré",
                    xpReward = 60,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard(
                            "Le télétravail fait gagner du temps ; cependant, il peut isoler.",
                            "Remote work saves time; however, it can isolate.",
                            "/sə.pɑ̃.dɑ̃/",
                            "Cependant / toutefois = however (ideal for TEF/TCF writing cohesion)."
                        ),
                        StudyCard(
                            "Grâce à cette initiative, la ville respire mieux.",
                            "Thanks to this initiative, the city breathes better.",
                            "/ɡʁɑs a/",
                            "Grâce à = positive cause; à cause de = negative cause."
                        ),
                        StudyCard(
                            "D'une part... d'autre part...",
                            "On one hand... on the other hand...",
                            "/dyn paʁ... dotʁ paʁ/",
                            "Essential structure for balanced opinion essays."
                        ),
                        StudyCard(
                            "Malgré la pluie, nous avons poursuivi la visite.",
                            "Despite the rain, we continued the visit.",
                            "/mal.ɡʁe la plɥi/",
                            "Malgré is followed directly by a noun (never say 'malgré que' in standard exams)."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u2_l1_q1",
                            QuestionKind.FILL_BLANK,
                            "Positive cause: « ___ votre aide, nous avons réussi ! »",
                            null,
                            listOf("Grâce à", "À cause de", "Malgré", "Cependant"),
                            0,
                            "Use grâce à for positive outcomes."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l1_q2",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which connector introduces contrast similar to 'however'?",
                            null,
                            listOf("Cependant", "Donc", "Puisque", "C'est pourquoi"),
                            0,
                            "Cependant / toutefois / en revanche introduce contrast."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l1_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the argument:",
                            "Malgré la pluie, l'événement a attiré beaucoup de monde.",
                            listOf(
                                "Despite the rain, the event drew many people.",
                                "Because of the rain, it was cancelled.",
                                "Thanks to the sun, everyone came.",
                                "Therefore we stayed inside."
                            ),
                            0,
                            "Malgré + noun = despite."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l1_q4",
                            QuestionKind.FILL_BLANK,
                            "Negative cause: « Le vol a été retardé ___ brouillard. »",
                            null,
                            listOf("à cause du", "grâce au", "en revanche du", "pour"),
                            0,
                            "À cause de + le = à cause du."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l2",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Essential Subjunctive",
                    subtitle = "Il faut que, bien que & key irregulars",
                    xpReward = 65,
                    plumeReward = 24,
                    studyCards = listOf(
                        StudyCard(
                            "Il faut que tu fasses attention.",
                            "You must be careful.",
                            "/il fo kə ty fas/",
                            "Subjunctive expresses necessity, emotion, doubt, or wish (ils-present stem + -e, -es, -e, -ions, -iez, -ent)."
                        ),
                        StudyCard(
                            "Je suis ravi(e) que vous soyez là.",
                            "I am delighted that you are here.",
                            "/kə vu swa.je la/",
                            "Être: que je sois, que tu sois, qu'il soit, que nous soyons, que vous soyez, qu'ils soient."
                        ),
                        StudyCard(
                            "Bien qu'il ait peu de temps, il nous aide.",
                            "Although he has little time, he helps us.",
                            "/bjɛ̃ kil ɛ/",
                            "Bien que ALWAYS triggers the subjunctive! Avoir: que j'aie, qu'il ait, que nous ayons."
                        ),
                        StudyCard(
                            "Il vaut mieux que nous partions dès maintenant.",
                            "It's better that we leave right now.",
                            "/il vo mjø/",
                            "Aller → aille; Faire → fasse; Pouvoir → puisse; Savoir → sache; Venir → vienne."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u2_l2_q1",
                            QuestionKind.FILL_BLANK,
                            "Subjunctive of être: « Il faut que nous ___ à l'heure. »",
                            null,
                            listOf("soyons", "sommes", "serons", "étions"),
                            0,
                            "Il faut que + subjunctive → soyons."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l2_q2",
                            QuestionKind.FILL_BLANK,
                            "Complete: « Bien qu'il ___ difficile, ce projet est passionnant. »",
                            null,
                            listOf("soit", "est", "sera", "était"),
                            0,
                            "Bien que always triggers the subjunctive → soit."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l2_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen and choose the meaning:",
                            "Je voudrais que vous veniez demain.",
                            listOf(
                                "I would like you to come tomorrow.",
                                "I know you came yesterday.",
                                "I think you will come.",
                                "You came with us."
                            ),
                            0,
                            "Vouloir que triggers the subjunctive (veniez)."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l2_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which expression takes INDICATIVE (not subjunctive) when affirmative?",
                            null,
                            listOf("Je pense que...", "Il faut que...", "Bien que...", "Je crains que..."),
                            0,
                            "Affirmative 'Je pense que' takes indicative; negative 'Je ne pense pas que' takes subjunctive!"
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l3",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Relative Pronouns (Qui, Que, Où, Dont)",
                    subtitle = "Connecting ideas without short choppy sentences",
                    xpReward = 65,
                    plumeReward = 24,
                    studyCards = listOf(
                        StudyCard(
                            "C'est un examen qui ouvre beaucoup de portes.",
                            "It's an exam that opens many doors.",
                            "/ki uvʁ/",
                            "Qui replaces the SUBJECT of the following verb (never drops the -i!)."
                        ),
                        StudyCard(
                            "Le livre que tu m'as conseillé est captivant.",
                            "The book that you recommended to me is captivating.",
                            "/lə livʁ kə ty ma kɔ̃.sɛ.je/",
                            "Que (qu' before vowel) replaces the DIRECT OBJECT."
                        ),
                        StudyCard(
                            "Voici le projet dont je suis le plus fier.",
                            "Here is the project of which I am proudest.",
                            "/dɔ̃ ʒə sɥi fjeʁ/",
                            "Dont replaces 'de + noun' (parler de, avoir besoin de, être fier de)."
                        ),
                        StudyCard(
                            "Montréal est une ville où l'on parle français.",
                            "Montreal is a city where French is spoken.",
                            "/u lɔ̃ paʁl/",
                            "Où replaces both places AND time expressions (le jour où je suis arrivé)."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u2_l3_q1",
                            QuestionKind.FILL_BLANK,
                            "« C'est l'outil ___ j'ai besoin pour réviser. » (avoir besoin DE)",
                            null,
                            listOf("dont", "que", "qui", "où"),
                            0,
                            "Avoir besoin DE → dont."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l3_q2",
                            QuestionKind.FILL_BLANK,
                            "« L'année ___ j'ai obtenu mon diplôme était inoubliable. »",
                            null,
                            listOf("où", "que", "qui", "dont"),
                            0,
                            "Use où for time antecedents like l'année, le jour, le moment."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l3_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the sentence:",
                            "Les étudiants qui pratiquent chaque jour progressent vite.",
                            listOf(
                                "Students who practice every day progress fast.",
                                "Students whom we met progressed fast.",
                                "The school where students practice.",
                                "The lesson of which we spoke."
                            ),
                            0,
                            "Qui is the subject relative pronoun before pratiquent."
                        ),
                        AssessmentQuestion(
                            "b1_u2_l3_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Why is « C'est le film qu'il parle » wrong?",
                            null,
                            listOf(
                                "Parler takes DE, so it must be 'dont il parle'",
                                "Parler takes À, so it must be 'qui'",
                                "Film is masculine so use 'où'",
                                "Nothing is wrong"
                            ),
                            0,
                            "Since we say 'parler DE ce film', the relative pronoun is dont."
                        )
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion(
                    "b1_u2_rev_1",
                    QuestionKind.FILL_BLANK,
                    "Complete: « ___ ses efforts, il n'a pas encore fini. » (Despite)",
                    null,
                    listOf("Malgré", "Grâce à", "Donc", "Puisque"),
                    0,
                    "Malgré + noun = despite."
                ),
                AssessmentQuestion(
                    "b1_u2_rev_2",
                    QuestionKind.FILL_BLANK,
                    "Complete: « Il est essentiel que tu ___ ce rapport. » (faire)",
                    null,
                    listOf("fasses", "fais", "feras", "as fait"),
                    0,
                    "Il est essentiel que → subjunctive (fasses)."
                ),
                AssessmentQuestion(
                    "b1_u2_rev_3",
                    QuestionKind.LISTENING_CHOICE,
                    "Listen to the connector:",
                    "Le loyer est élevé ; en revanche, le quartier est très calme.",
                    listOf(
                        "The rent is high; on the other hand, the neighborhood is very quiet.",
                        "The rent is high because the neighborhood is noisy.",
                        "Thanks to the rent, we moved.",
                        "Although it is quiet, it is small."
                    ),
                    0,
                    "En revanche balances a drawback with an advantage."
                ),
                AssessmentQuestion(
                    "b1_u2_rev_4",
                    QuestionKind.FILL_BLANK,
                    "Complete with relative pronoun: « La collègue ___ m'a aidé travaille ici. »",
                    null,
                    listOf("qui", "que", "dont", "où"),
                    0,
                    "Subject before verb (m'a aidé) → qui."
                ),
                AssessmentQuestion(
                    "b1_u2_rev_5",
                    QuestionKind.MULTIPLE_CHOICE,
                    "Choose the correct subjunctive of avoir: « Je doute qu'elle ___ raison. »",
                    null,
                    listOf("ait", "a", "aura", "avait"),
                    0,
                    "Douter que + subjunctive of avoir → qu'elle ait."
                )
            )
        ),
        CurriculumUnit(
            id = "b1_u3",
            cefr = CefrLevel.B1,
            orderInLevel = 3,
            title = "Unit 9 • Civic Life & B1 Certification Strategy (NCLC 6)",
            description = "Master reported speech, formal complaints, and B1 TEF/TCF exam survival.",
            trophyTitle = "B1 Citizenship & NCLC 6 Shield",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u3_l1",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Reported Speech & Press Briefs",
                    subtitle = "Il a dit que, elle m'a demandé si...",
                    xpReward = 65,
                    plumeReward = 24,
                    studyCards = listOf(
                        StudyCard(
                            "Le ministre a annoncé que la loi entrerait en vigueur.",
                            "The minister announced that the law would take effect.",
                            "/lɔʁ.də lə mi.nistʁ/",
                            "When the reporting verb is past (a dit que), future shifts to conditionnel présent!"
                        ),
                        StudyCard(
                            "Elle m'a demandé si j'avais déjà passé le TCF.",
                            "She asked me whether I had already taken the TCF.",
                            "/si ʒa.vɛ de.ʒa/",
                            "Yes/no indirect questions use 'si' + present/imparfait/plus-que-parfait (no inversion!)."
                        ),
                        StudyCard(
                            "Le conseiller m'a dit de fournir un justificatif.",
                            "The advisor told me to provide proof of residence.",
                            "/də fuʁ.niʁ/",
                            "Commands in reported speech become: dire/demander + DE + infinitive."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u3_l1_q1",
                            QuestionKind.FILL_BLANK,
                            "Shift to past reported speech: « Il promet : 'Je viendrai.' » → « Il a promis qu'il ___. »",
                            null,
                            listOf("viendrait", "viendra", "vient", "venait"),
                            0,
                            "Future inside a past report shifts to conditionnel présent (viendrait)."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l1_q2",
                            QuestionKind.MULTIPLE_CHOICE,
                            "How do you report an imperative ('Attendez ici !')?",
                            null,
                            listOf(
                                "Il m'a demandé d'attendre ici.",
                                "Il m'a demandé que j'attends ici.",
                                "Il m'a dit attendez ici.",
                                "Il m'a demandé si j'attends."
                            ),
                            0,
                            "Demander/dire + DE + infinitive."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l1_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the radio brief:",
                            "La mairie a précisé que les inscriptions resteraient ouvertes jusqu'à vendredi.",
                            listOf(
                                "City hall specified that registration would remain open until Friday.",
                                "City hall closed registration yesterday.",
                                "Registration starts next Monday.",
                                "Only residents can register."
                            ),
                            0,
                            "Resteraient = reported future (conditionnel)."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l1_q4",
                            QuestionKind.FILL_BLANK,
                            "Reported question: « Tu viens ? » → « Il m'a demandé ___ je venais. »",
                            null,
                            listOf("si", "que", "ce que", "quand"),
                            0,
                            "Indirect yes/no question uses si (never est-ce que)."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l2",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Complaints & Administrative French",
                    subtitle = "Réclamation, remboursement & démarches",
                    xpReward = 65,
                    plumeReward = 24,
                    studyCards = listOf(
                        StudyCard(
                            "Je vous contacte au sujet d'une erreur sur ma facture.",
                            "I am contacting you regarding an error on my invoice.",
                            "/o sy.ʒɛ dyn e.ʁœʁ/",
                            "Au sujet de / concernant are crisp B1 formal openers."
                        ),
                        StudyCard(
                            "Conformément à votre règlement, je demande un remboursement.",
                            "In accordance with your policy, I request a refund.",
                            "/kɔ̃.fɔʁ.me.mɑ̃ a/",
                            "Conformément à + noun shows administrative fluency."
                        ),
                        StudyCard(
                            "Je vous saurais gré de traiter ma demande rapidement.",
                            "I would be grateful if you processed my request promptly.",
                            "/ʒə vu so.ʁɛ ɡʁe/",
                            "High-scoring polite formula for formal TEF/TCF letters."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u3_l2_q1",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which phrase politely states the reason for a complaint email?",
                            null,
                            listOf(
                                "Je me permets de vous écrire au sujet d'un retard de livraison.",
                                "Vous avez raté mon colis, c'est nul.",
                                "Donnez mon argent tout de suite.",
                                "Je veux parler à personne."
                            ),
                            0,
                            "Je me permets de vous écrire au sujet de... is polite and idiomatic."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l2_q2",
                            QuestionKind.FILL_BLANK,
                            "« ___ à nos échanges téléphoniques, voici les pièces jointes. » (Further to)",
                            null,
                            listOf("Suite", "Malgré", "Grâce", "Pendant"),
                            0,
                            "Suite à = following / further to."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l2_q3",
                            QuestionKind.LISTENING_CHOICE,
                            "Listen to the administration voicemail:",
                            "Votre dossier est complet ; votre attestation sera délivrée sous dix jours.",
                            listOf(
                                "Your file is complete; your certificate will be issued within 10 days.",
                                "Your file is missing a signature.",
                                "Please come back next month.",
                                "You must pay an extra fee."
                            ),
                            0,
                            "Dossier complet + délivrée sous dix jours."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l2_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "What are « les pièces jointes » in an email?",
                            null,
                            listOf("Email attachments", "Receipts in cash", "Broken parts", "Spare keys"),
                            0,
                            "Pièce jointe (PJ) = attachment."
                        )
                    )
                ),
                CurriculumLesson(
                    id = "b1_u3_l3",
                    unitId = "b1_u3",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "B1 TCF & TEF Strategy Primer",
                    subtitle = "Timing, distractors & NCLC 5–6 scoring rules",
                    xpReward = 70,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard(
                            "Repérez les nuances : souvent, parfois, presque jamais.",
                            "Spot frequency qualifiers: often, sometimes, almost never.",
                            "/ʁə.pe.ʁe le ny.ɑ̃s/",
                            "TEF/TCF traps turn 'toujours' in audio into 'jamais' or 'rarement' in wrong choices!"
                        ),
                        StudyCard(
                            "Soignez votre plan : Introduction → 2 arguments → Conclusion.",
                            "Structure your response: Intro → 2 developed points → Conclusion.",
                            "/swa.ɲe vɔtʁ plɑ̃/",
                            "Examiners grade coherence and paragraph transitions separately from grammar."
                        ),
                        StudyCard(
                            "Le niveau B1 correspond au NCLC 5–6.",
                            "CEFR B1 corresponds to Canadian NCLC 5–6.",
                            "/nə.sɛl.se sɛ̃k sis/",
                            "French citizenship (naturalisation) requires B1; Canada Express Entry targets NCLC 7+ (B2)."
                        )
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion(
                            "b1_u3_l3_q1",
                            QuestionKind.MULTIPLE_CHOICE,
                            "Which NCLC range aligns with CEFR B1?",
                            null,
                            listOf("NCLC 5–6", "NCLC 1–2", "NCLC 7–8", "NCLC 10–12"),
                            0,
                            "CEFR B1 maps to NCLC 5–6; B2 maps to NCLC 7–9."
                        ),
                        AssessmentQuestion(
                            "b1_u3_l3_q2",
                            QuestionKind.LISTENING_CHOICE,
                            "Spot the exam distractor:",
                            "J'avais prévu de prendre le train de huit heures, mais finalement j'ai opté pour le covoiturage.",
                            listOf(
                                "The speaker ended up taking carpooling instead of the 8 AM train.",
                                "The speaker took the 8 AM train.",
                                "The speaker prefers flying.",
                                "The carpool was cancelled."
                            ),
                            0,
                            "'Mais finalement...' reverses the initial plan—classic CO distractor!"
                        ),
                        AssessmentQuestion(
                            "b1_u3_l3_q3",
                            QuestionKind.MULTIPLE_CHOICE,
                            "In TCF Reading (CE) & Listening (CO), is there a penalty for guessing?",
                            null,
                            listOf(
                                "No—never leave any multiple-choice question blank!",
                                "Yes, -2 points per wrong answer",
                                "Only on the last 5 questions",
                                "Yes, in CO only"
                            ),
                            0,
                            "Neither TCF nor current TEF digital deducts points for wrong guesses—always answer!"
                        ),
                        AssessmentQuestion(
                            "b1_u3_l3_q4",
                            QuestionKind.MULTIPLE_CHOICE,
                            "What minimum CEFR level is typically required for French Naturalization?",
                            null,
                            listOf("B1 (moving toward B2 in 2026 reforms)", "A1", "A2 only", "C2"),
                            0,
                            "B1–B2 certification in spoken & written French is essential for residency/citizenship."
                        )
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion(
                    "b1_u3_rev_1",
                    QuestionKind.FILL_BLANK,
                    "Indirect speech: « Paul a dit : 'Je partirai.' » → « Paul a dit qu'il ___. »",
                    null,
                    listOf("partirait", "partira", "part", "est parti"),
                    0,
                    "Future shifts to conditionnel présent after a past reporting verb."
                ),
                AssessmentQuestion(
                    "b1_u3_rev_2",
                    QuestionKind.MULTIPLE_CHOICE,
                    "Formal email phrase meaning 'I would be grateful if you...':",
                    null,
                    listOf(
                        "Je vous saurais gré de...",
                        "Je vous donne merci pour...",
                        "Faites vite s'il vous plaît...",
                        "Je suis content si vous..."
                    ),
                    0,
                    "Je vous saurais gré de + infinitive is an authentic formal staple."
                ),
                AssessmentQuestion(
                    "b1_u3_rev_3",
                    QuestionKind.LISTENING_CHOICE,
                    "Listen carefully for the correction:",
                    "Le rendez-vous était fixé à mardi, mais le client l'a déplacé à jeudi après-midi.",
                    listOf(
                        "The appointment was moved to Thursday afternoon.",
                        "The appointment remains on Tuesday.",
                        "The client cancelled permanently.",
                        "The meeting is Thursday morning."
                    ),
                    0,
                    "Always listen past 'mais' for updates/changes."
                ),
                AssessmentQuestion(
                    "b1_u3_rev_4",
                    QuestionKind.MULTIPLE_CHOICE,
                    "CEFR B1 corresponds to which NCLC levels?",
                    null,
                    listOf("NCLC 5–6", "NCLC 3–4", "NCLC 7–8", "NCLC 9–10"),
                    0,
                    "NCLC 5–6 = B1."
                ),
                AssessmentQuestion(
                    "b1_u3_rev_5",
                    QuestionKind.FILL_BLANK,
                    "Indirect command: « Le professeur nous conseille ___ relire nos phrases. »",
                    null,
                    listOf("de", "que", "à", "pour"),
                    0,
                    "Conseiller À quelqu'un DE faire quelque chose."
                )
            )
        )
    )
}
