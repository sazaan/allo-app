package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchAdvancedCurriculum {

    val b1Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b1_u1",
            cefr = CefrLevel.B1,
            orderInLevel = 1,
            title = "Unit 5 • Pronouns, Future & Work",
            description = "Avoid repetition with le/la/lui/y/en, speak in the simple future, and ace interviews.",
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
                        StudyCard("Je lui ai envoyé le dossier ce matin.", "I sent him/her the file this morning.", "/ʒə lɥi ɛ ɑ̃.vwa.je/", "Lui replaces 'à + person' (COI); leur is for plural people."),
                        StudyCard("Tu vas à Paris ? Oui, j'y vais demain.", "Going to Paris? Yes, I'm going there tomorrow.", "/ʒi vɛ də.mɛ̃/", "Y replaces places (à/dans/en + place) or 'à + thing'."),
                        StudyCard("Du café ? Oui, j'en prends volontiers.", "Coffee? Yes, I'll gladly have some.", "/ʒɑ̃ pʁɑ̃ vɔ.lɔ̃.tje/", "En replaces 'de + noun' or quantities."),
                        StudyCard("Je les ai déjà lus.", "I have already read them.", "/ʒə le.z‿ɛ de.ʒa ly/", "In passé composé with avoir, COD before the verb triggers agreement (lus).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l1_q1", QuestionKind.FILL_BLANK, "Replace 'à mon collègue': « Je ___ téléphone tout de suite. »", null, listOf("lui", "le", "y", "en"), 0, "Téléphoner À quelqu'un → indirect object pronoun lui."),
                        AssessmentQuestion("b1_u1_l1_q2", QuestionKind.FILL_BLANK, "Replace 'à Lyon': « Tu habites à Lyon ? Oui, j'___ habite depuis 3 ans. »", null, listOf("y", "en", "lui", "le"), 0, "Y replaces a location introduced by à."),
                        AssessmentQuestion("b1_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen and choose the meaning:", "Des croissants ? J'en ai acheté quatre.", listOf("Croissants? I bought four of them.", "I gave them to four friends.", "I'm going there at four.", "I forgot the croissants."), 0, "En replaces 'of them' when a quantity is specified."),
                        AssessmentQuestion("b1_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which sentence has correct COD agreement?", null, listOf("La lettre ? Je l'ai écrite hier.", "La lettre ? Je l'ai écrit hier.", "La lettre ? Je lui ai écrite.", "La lettre ? J'en ai écrite."), 0, "l' refers to la lettre (fem. sing.) before avoir → écrite."),
                        AssessmentQuestion("b1_u1_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Which pronoun replaces 'de ce projet' in 'Nous parlons de ce projet'?", null, listOf("en (Nous en parlons)", "y (Nous y parlons)", "lui (Nous lui parlons)", "le (Nous le parlons)"), 0, "Parler DE quelque chose → en.")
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
                        StudyCard("Si tu viens à Montréal, nous irons au Vieux-Port.", "If you come to Montreal, we will go to the Old Port.", "/nu.z‿i.ʁɔ̃/", "Never put futur simple right after 'si' for real conditions! Use Si + présent → futur."),
                        StudyCard("L'année prochaine, je parlerai couramment.", "Next year, I will speak fluently.", "/ʒə paʁ.lə.ʁe ku.ʁa.mɑ̃/", "Future stem + -ai, -as, -a, -ons, -ez, -ont."),
                        StudyCard("Ce sera prêt dès lundi.", "It will be ready as early as Monday.", "/sə sə.ʁa pʁɛ/", "Key irregular stems: être → ser-, avoir → aur-, faire → fer-, pouvoir → pourr-.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l2_q1", QuestionKind.FILL_BLANK, "Complete the conditional hypothesis: « S'il fait beau, nous ___ une randonnée. »", null, listOf("ferons", "faisons", "ferions", "avons fait"), 0, "Si + present → futur simple (nous ferons)."),
                        AssessmentQuestion("b1_u1_l2_q2", QuestionKind.MULTIPLE_CHOICE, "Which future sentence is grammatically accurate?", null, listOf("Si j'ai le temps, je t'appellerai.", "Si j'aurai le temps, je t'appellerai.", "Si j'ai le temps, je t'appelais.", "Si j'avais le temps, je t'appellerai."), 0, "Use present after Si when the result is in futur simple."),
                        AssessmentQuestion("b1_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the forecast:", "Il pleuvra demain matin, mais le soleil reviendra.", listOf("It will rain tomorrow morning, but the sun will return.", "It rained yesterday morning.", "It would rain if we stayed.", "It is snowing right now."), 0, "Pleuvra (pleuvoir) and reviendra (revenir) are in the future."),
                        AssessmentQuestion("b1_u1_l2_q4", QuestionKind.FILL_BLANK, "Irregular future of savoir: « Bientôt, vous ___ tout. »", null, listOf("saurez", "saverez", "serez", "ferez"), 0, "Savoir → saur- → vous saurez.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l3",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Workplace & TEF/TCF Roleplay",
                    subtitle = "Entretien, compétences & politesse pro",
                    xpReward = 60,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard("Je souhaiterais postuler à ce poste.", "I would like to apply for this position.", "/ʒə swɛ.tə.ʁɛ pɔs.ty.le/", "Souhaiterais is ideal for cover letters and TEF Section B."),
                        StudyCard("J'ai acquis cinq ans d'expérience en gestion.", "I gained five years of experience in management.", "/ʒɛ a.ki/", "Acquérir → acquis; great formal vocabulary for interviews."),
                        StudyCard("Pourriez-vous me préciser les horaires ?", "Could you clarify the schedule for me?", "/pu.ʁje vu mə pʁe.zi.ze/", "Conditional Pourriez-vous sounds courteous and natural.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Which opening is best for a formal job email?", null, listOf("Je souhaiterais vous proposer ma candidature.", "Salut, je veux le job !", "Donnez-moi un entretien.", "C'est combien le salaire ?"), 0, "Souhaiterais + proposer ma candidature is polished B1+ French."),
                        AssessmentQuestion("b1_u1_l3_q2", QuestionKind.LISTENING_CHOICE, "Listen to the interview response:", "J'ai travaillé en équipe pendant quatre ans.", listOf("I worked in a team for four years.", "I prefer working alone.", "I will start next Monday.", "I don't have any experience."), 0, "Travailler en équipe = teamwork."),
                        AssessmentQuestion("b1_u1_l3_q3", QuestionKind.FILL_BLANK, "Polite request: « ___ -vous me rappeler demain ? »", null, listOf("Pourriez", "Pouvez", "Peux", "Pourra"), 0, "Pourriez-vous is the polite conditional form."),
                        AssessmentQuestion("b1_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What does « mettre en valeur » mean on a CV?", null, listOf("To highlight / showcase", "To cancel", "To postpone", "To pay back"), 0, "Mettre en valeur = to showcase skills or strengths.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u1_rev_1", QuestionKind.FILL_BLANK, "Complete with pronouns: « Mes parents ? Je ___ écris souvent et je ___ rends visite. »", null, listOf("leur / leur", "les / les", "lui / y", "en / leur"), 0, "Écrire À quelqu'un and rendre visite À quelqu'un both take leur (plural)."),
                AssessmentQuestion("b1_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Choose the right conditional chain:", null, listOf("Si nous partons tôt, nous arriverons à l'heure.", "Si nous partirons tôt, nous arriverons à l'heure.", "Si nous partions tôt, nous arriverons.", "Si nous partons tôt, nous arrivions."), 0, "Si + présent → futur simple."),
                AssessmentQuestion("b1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Tu as du thé ? Oui, j'en ai rapporté du Japon.", listOf("Do you have tea? Yes, I brought some back from Japan.", "Are you going to Japan? Yes, tomorrow.", "Did you call him? Yes, yesterday.", "I wrote the report."), 0, "En replaces 'du thé'."),
                AssessmentQuestion("b1_u1_rev_4", QuestionKind.FILL_BLANK, "Complete: « Les clés ? Oui, je ___ ai posées sur la table. »", null, listOf("les", "leur", "en", "y"), 0, "Poser quelque chose → direct object les (with fem. plural agreement posées)."),
                AssessmentQuestion("b1_u1_rev_5", QuestionKind.MULTIPLE_CHOICE, "Best polite question in a TEF speaking role-play:", null, listOf("Pourriez-vous m'indiquer les conditions d'inscription ?", "Dis-moi les conditions.", "Tu me donnes les papiers ?", "Je sais pas."), 0, "Pourriez-vous m'indiquer is ideal for TEF Section B/A.")
            )
        ),
        CurriculumUnit(
            id = "b1_u2",
            cefr = CefrLevel.B1,
            orderInLevel = 2,
            title = "Unit 6 • Opinions & Subjunctive Intro",
            description = "Structure persuasive arguments and unlock essential subjunctive triggers.",
            trophyTitle = "B1 Salon Debater Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u2_l1",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Discourse Connectors",
                    subtitle = "Cependant, en revanche, grâce à",
                    xpReward = 60,
                    plumeReward = 22,
                    studyCards = listOf(
                        StudyCard("Le télétravail fait gagner du temps ; cependant, il peut isoler.", "Remote work saves time; however, it can isolate.", "/sə.pɑ̃.dɑ̃/", "Cependant / toutefois = however (ideal for TEF/TCF writing)."),
                        StudyCard("Grâce à cette initiative, la ville respire mieux.", "Thanks to this initiative, the city breathes better.", "/ɡʁɑs a/", "Grâce à = positive cause; à cause de = negative cause."),
                        StudyCard("D'une part... d'autre part...", "On one hand... on the other hand...", "/dyn paʁ... dotʁ paʁ/", "Essential structure for balanced opinion essays.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l1_q1", QuestionKind.FILL_BLANK, "Positive cause: « ___ votre aide, nous avons réussi ! »", null, listOf("Grâce à", "À cause de", "Malgré", "Cependant"), 0, "Use grâce à for positive outcomes."),
                        AssessmentQuestion("b1_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Which connector introduces a contrast similar to 'however'?", null, listOf("Cependant", "Donc", "Puisque", "C'est pourquoi"), 0, "Cependant / toutefois / en revanche introduce contrast."),
                        AssessmentQuestion("b1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the argument:", "Malgré la pluie, l'événement a attiré beaucoup de monde.", listOf("Despite the rain, the event drew many people.", "Because of the rain, it was cancelled.", "Thanks to the sun, everyone came.", "Therefore we stayed inside."), 0, "Malgré + noun = despite."),
                        AssessmentQuestion("b1_u2_l1_q4", QuestionKind.FILL_BLANK, "Negative cause: « Le vol a été retardé ___ brouillard. »", null, listOf("à cause du", "grâce au", "en revanche du", "pour"), 0, "À cause de + le = à cause du.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l2",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Essential Subjunctive",
                    subtitle = "Il faut que, je veux que & irregulars",
                    xpReward = 65,
                    plumeReward = 24,
                    studyCards = listOf(
                        StudyCard("Il faut que tu fasses attention.", "You must be careful.", "/il fo kə ty fas/", "Necessity with a specific subject (Il faut que...) triggers the subjunctive!"),
                        StudyCard("Je suis ravi(e) que vous soyez là.", "I am delighted that you are here.", "/kə vu swa.je la/", "Être subjunctive: que je sois, que nous soyons, que vous soyez."),
                        StudyCard("Bien qu'il ait peu de temps, il nous aide.", "Although he has little time, he helps us.", "/bjɛ̃ kil ɛ/", "Bien que always requires the subjunctive!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l2_q1", QuestionKind.FILL_BLANK, "Complete with subjunctive: « Il faut que nous ___ à l'heure. » (être)", null, listOf("soyons", "sommes", "serons", "étions"), 0, "Il faut que + subjunctive of être → soyons."),
                        AssessmentQuestion("b1_u2_l2_q2", QuestionKind.FILL_BLANK, "Complete: « Bien qu'il ___ difficile, ce projet est passionnant. » (être)", null, listOf("soit", "est", "sera", "était"), 0, "Bien que always triggers the subjunctive → soit."),
                        AssessmentQuestion("b1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen and choose the meaning:", "Je voudrais que vous veniez demain.", listOf("I would like you to come tomorrow.", "I know you came yesterday.", "I think you will come.", "You came with us."), 0, "Vouloir que triggers the subjunctive (veniez)."),
                        AssessmentQuestion("b1_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which expression does NOT normally trigger the subjunctive in affirmative statements?", null, listOf("Je pense que...", "Il faut que...", "Bien que...", "Je crains que..."), 0, "Affirmative 'Je pense que' takes the indicative; negative 'Je ne pense pas que' takes the subjunctive!")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u2_rev_1", QuestionKind.FILL_BLANK, "Complete: « ___ ses efforts, il n'a pas encore fini. » (Despite)", null, listOf("Malgré", "Grâce à", "Donc", "Puisque"), 0, "Malgré + noun = despite."),
                AssessmentQuestion("b1_u2_rev_2", QuestionKind.FILL_BLANK, "Complete: « Il est essentiel que tu ___ ce rapport. » (faire)", null, listOf("fasses", "fais", "feras", "as fait"), 0, "Il est essentiel que → subjunctive (fasses)."),
                AssessmentQuestion("b1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the connector:", "Le loyer est élevé ; en revanche, le quartier est très calme.", listOf("The rent is high; on the other hand, the neighborhood is very quiet.", "The rent is high because the neighborhood is noisy.", "Thanks to the rent, we moved.", "Although it is quiet, it is small."), 0, "En revanche balances a drawback with an advantage."),
                AssessmentQuestion("b1_u2_rev_4", QuestionKind.MULTIPLE_CHOICE, "Choose the correct subjunctive of avoir: « Je doute qu'elle ___ raison. »", null, listOf("ait", "a", "aura", "avait"), 0, "Douter que + subjunctive of avoir → qu'elle ait.")
            )
        )
    )

    val b2Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b2_u1",
            cefr = CefrLevel.B2,
            orderInLevel = 1,
            title = "Unit 7 • B2 Debate, Conditionals & Media",
            description = "Master hypothetical regret, advanced subjunctive nuance, and NCLC 7–9 argumentation.",
            trophyTitle = "NCLC 7+ Diplomat Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u1_l1",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Conditional Past & Regret",
                    subtitle = "Si + plus-que-parfait → conditionnel passé",
                    xpReward = 70,
                    plumeReward = 25,
                    studyCards = listOf(
                        StudyCard("Si j'avais su, je serais venu plus tôt.", "If I had known, I would have come earlier.", "/si ʒa.vɛ sy ʒə sə.ʁɛ və.ny/", "3rd conditional: Si + plus-que-parfait → conditionnel passé."),
                        StudyCard("Vous auriez dû vérifier la date limite.", "You should have checked the deadline.", "/vu.z‿o.ʁje dy/", "Aurais/auriez dû + infinitive = should have."),
                        StudyCard("À votre place, j'aurais accepté cette offre.", "In your shoes, I would have accepted that offer.", "/a vɔtʁ plas/", "Polite hypothetical advice using past conditional.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l1_q1", QuestionKind.FILL_BLANK, "Complete: « S'il ___ plus tôt, il n'aurait pas raté le train. » (partir)", null, listOf("était parti", "partait", "est parti", "partira"), 0, "Si + plus-que-parfait (était parti) pairs with conditionnel passé."),
                        AssessmentQuestion("b2_u1_l1_q2", QuestionKind.MULTIPLE_CHOICE, "How do you express 'I should have called'?", null, listOf("J'aurais dû appeler.", "Je devais appeler.", "Je dois avoir appelé.", "J'avais dû appeler."), 0, "Devoir in past conditional (j'aurais dû) expresses hindsight regret."),
                        AssessmentQuestion("b2_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the hypothetical reflection:", "Sans ton soutien, je n'aurais jamais réussi.", listOf("Without your support, I would never have succeeded.", "With your help, I will succeed.", "I didn't need support.", "I couldn't attend yesterday."), 0, "Sans + noun can replace a si-clause before conditionnel passé."),
                        AssessmentQuestion("b2_u1_l1_q4", QuestionKind.FILL_BLANK, "Complete: « Nous ___ venus si nous avions reçu l'invitation. »", null, listOf("serions", "aurions", "sommes", "étions"), 0, "Venir takes être in compound tenses → nous serions venus.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l2",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "Nuance & Formal Register",
                    subtitle = "Pourvu que, à moins que, afin de",
                    xpReward = 70,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("À moins qu'il ne pleuve, la conférence aura lieu dehors.", "Unless it rains, the conference will take place outside.", "/a mwɛ̃ kil nə pløv/", "À moins que takes the subjunctive (and often formal 'ne explétif')."),
                        StudyCard("Afin de réduire les coûts, l'entreprise innove.", "In order to reduce costs, the company innovates.", "/a.fɛ̃ də/", "Same subject → afin de + infinitive; different subject → afin que + subjunctive."),
                        StudyCard("Il va sans dire que cette réforme suscite le débat.", "It goes without saying that this reform sparks debate.", "/il va sɑ̃ diʁ/", "High-value B2/C1 opening phrase for TEF Section B essays.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l2_q1", QuestionKind.FILL_BLANK, "Same subject in both clauses: « Elle étudie ___ obtenir le B2. »", null, listOf("afin d'", "afin qu'", "pour que", "à moins qu'"), 0, "When subject is the same (elle/elle), use afin de + infinitive."),
                        AssessmentQuestion("b2_u1_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « à moins que » mean?", null, listOf("Unless", "Provided that", "Even though", "Because"), 0, "À moins que = unless (+ subjunctive)."),
                        AssessmentQuestion("b2_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal statement:", "Pourvu que la météo reste favorable tout le week-end !", listOf("Provided that the weather stays favorable all weekend!", "Because the weather ruined the weekend.", "Unless it snows next week.", "In order to check the forecast."), 0, "Pourvu que = provided that / let's hope."),
                        AssessmentQuestion("b2_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase raises your essay register to B2?", null, listOf("Force est de constater que...", "C'est super cool que...", "Alors voilà...", "Ben je crois..."), 0, "Force est de constater que ('One must acknowledge that') is classic formal French.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « Si vous ___ attentivement, vous ___ évité cette erreur. »", null, listOf("aviez lu / auriez", "lisez / aurez", "avez lu / auriez", "lisiez / aviez"), 0, "Past unreal condition: Si + plus-que-parfait → conditionnel passé."),
                AssessmentQuestion("b2_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Choose the right connector when subjects differ: « J'explique clairement ___ chacun comprenne. »", null, listOf("pour que", "pour", "afin de", "de sorte à"), 0, "Different subjects (je / chacun) → pour que + subjunctive."),
                AssessmentQuestion("b2_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the commentary:", "Quoi qu'on en dise, la transition numérique transforme nos métiers.", listOf("Whatever people say, the digital transition is transforming our jobs.", "Because nobody noticed, nothing changed.", "If people agree, we will pause.", "I should have studied digital design."), 0, "Quoi qu'on en dise = whatever people may say about it."),
                AssessmentQuestion("b2_u1_rev_4", QuestionKind.FILL_BLANK, "Complete: « Il ___ fallu prévenir les participants plus tôt. »", null, listOf("aurait", "serait", "avait", "aura"), 0, "Falloir takes avoir → il aurait fallu (we should have).")
            )
        )
    )

    val c1Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c1_u1",
            cefr = CefrLevel.C1,
            orderInLevel = 1,
            title = "Unit 8 • C1 Rhetoric, Idioms & Synthesis",
            description = "Command C1 precision: concessive structures, literary idioms, and persuasive nuance.",
            trophyTitle = "Académie C1 Laureate Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "c1_u1_l1",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 1,
                    title = "Concessive & Causal Precision",
                    subtitle = "Quoique, quand bien même, attendu que",
                    xpReward = 80,
                    plumeReward = 30,
                    studyCards = listOf(
                        StudyCard("Quoique cette solution soit coûteuse, elle demeure pérenne.", "Although this solution is costly, it remains sustainable.", "/kwa.kə/", "Quoique (one word) = although (+ subjunctive); quoi que (two words) = whatever."),
                        StudyCard("Quand bien même il refuserait, nous maintiendrions le cap.", "Even if he were to refuse, we would stay the course.", "/kɑ̃ bjɛ̃ mɛm/", "Quand bien même + conditional expresses a strong hypothetical concession."),
                        StudyCard("Or, les données récentes prouvent le contraire.", "Yet / Now, recent data prove the opposite.", "/ɔʁ le dɔ.ne/", "Or introduces a pivotal premise in logical syllogisms and essays.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l1_q1", QuestionKind.MULTIPLE_CHOICE, "Distinguish 'quoique' vs 'quoi que':", null, listOf("quoique = although; quoi que = whatever", "quoique = whatever; quoi que = although", "They are interchangeable", "quoique takes indicative"), 0, "One word = although; two words = whatever."),
                        AssessmentQuestion("c1_u1_l1_q2", QuestionKind.FILL_BLANK, "Complete the formal concession: « ___ il en soit, l'accord reste valide. »", null, listOf("Quoi qu'", "Quoiqu'", "Bien qu'", "Afin qu'"), 0, "Quoi qu'il en soit = be that as it may / in any case."),
                        AssessmentQuestion("c1_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the rhetorical transition:", "Quand bien même les critiques s'intensifieraient, le projet aboutira.", listOf("Even if criticism were to intensify, the project will succeed.", "Because critics praised it, it ended.", "As soon as criticism stops, we begin.", "Although it failed, we tried."), 0, "Quand bien même + conditional = even if."),
                        AssessmentQuestion("c1_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What does « pérenne » mean in C1 discourse?", null, listOf("Long-lasting / sustainable", "Temporary", "Negligible", "Controversial"), 0, "Pérenne = enduring, sustainable.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u1_l2",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Idiomatic Mastery & Synthesis",
                    subtitle = "Mettre les points sur les i, avoir le dernier mot",
                    xpReward = 85,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Il faut appeler un chat un chat.", "One must call a spade a spade.", "/a.pə.le œ̃ ʃa œ̃ ʃa/", "Classic French idiom for speaking candidly without euphemisms."),
                        StudyCard("Ce compromis permet de ménager la chèvre et le chou.", "This compromise satisfies both sides delicately.", "/me.na.ʒe la ʃɛvʁ/", "Means balancing conflicting interests without offending anyone."),
                        StudyCard("En somme, loin de nuire à la créativité, la contrainte la stimule.", "In short, far from harming creativity, constraint stimulates it.", "/lwɛ̃ də nɥiʁ/", "Loin de + infinitive is an incisive C1 synthesis pivot.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l2_q1", QuestionKind.MULTIPLE_CHOICE, "What does « ménager la chèvre et le chou » mean?", null, listOf("To please two opposing sides simultaneously", "To abandon a task", "To speak too bluntly", "To lose patience"), 0, "An essential C1 cultural idiom for diplomacy."),
                        AssessmentQuestion("c1_u1_l2_q2", QuestionKind.FILL_BLANK, "Complete the C1 synthesis frame: « ___ de freiner l'innovation, cette règle l'encourage. »", null, listOf("Loin", "Près", "Malgré", "Quoique"), 0, "Loin de + infinitive = far from."),
                        AssessmentQuestion("c1_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the idiom:", "Il a voulu mettre les points sur les i dès le début.", listOf("He wanted to set the record straight right from the start.", "He wanted to write a short letter.", "He forgot to dot his letters.", "He changed his mind at the end."), 0, "Mettre les points sur les i = to make things crystal clear."),
                        AssessmentQuestion("c1_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase concludes a formal C1 synthesis eloquently?", null, listOf("Tout bien pesé, il convient de nuancer ce constat.", "Bon, c'est fini maintenant.", "Pour finir, je sais pas trop.", "Et voilà tout."), 0, "Tout bien pesé ('All things considered') signals C1 mastery.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « ___ ce bilan soit mitigé, les perspectives restent prometteuses. »", null, listOf("Quoique", "Quoi que", "Or", "Loin de"), 0, "Quoique (one word) + subjunctive = although."),
                AssessmentQuestion("c1_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which idiomatic expression means 'to speak candidly and directly'?", null, listOf("Appeler un chat un chat", "Ménager la chèvre et le chou", "Couper la poire en deux", "Tomber dans les pommes"), 0, "Appeler un chat un chat = call a spade a spade."),
                AssessmentQuestion("c1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 statement:", "Loin d'être anodin, ce choix engage l'avenir de l'institution.", listOf("Far from being trivial, this choice shapes the institution's future.", "Although it is trivial, nobody cares.", "Because it was easy, we agreed.", "Unless it changes, we will leave."), 0, "Anodin = trivial/harmless; loin d'être = far from being."),
                AssessmentQuestion("c1_u1_rev_4", QuestionKind.FILL_BLANK, "Complete: « ___ qu'il en soit, nous maintenons notre engagement. »", null, listOf("Quoi", "Quoique", "Quel", "Quand"), 0, "Fixed C1 expression: Quoi qu'il en soit.")
            )
        )
    )

    fun placementQuestionsFor(targetLevel: CefrLevel): List<AssessmentQuestion> = when (targetLevel) {
        CefrLevel.A2 -> listOf(
            AssessmentQuestion("pl_a2_1", QuestionKind.FILL_BLANK, "« J'___ très soif après la marche. »", null, listOf("ai", "suis", "voudrais", "fais"), 0, "Avoir soif = to be thirsty."),
            AssessmentQuestion("pl_a2_2", QuestionKind.MULTIPLE_CHOICE, "Choose the correct negative:", null, listOf("Nous ne travaillons pas le samedi.", "Nous pas travaillons le samedi.", "Nous travaillons ne pas.", "Nous ne travaillons le samedi."), 0, "ne...pas wraps the verb."),
            AssessmentQuestion("pl_a2_3", QuestionKind.LISTENING_CHOICE, "Listen to Pip:", "Allez tout droit, puis tournez à gauche.", listOf("Go straight, then turn left.", "Turn right at the café.", "Wait at the station.", "Pay by card."), 0, "Directions check."),
            AssessmentQuestion("pl_a2_4", QuestionKind.FILL_BLANK, "« Elle ___ un croissant au beurre. »", null, listOf("voudrait", "voudrais", "vouloir", "avez"), 0, "3rd-person singular conditional.")
        )
        CefrLevel.B1 -> listOf(
            AssessmentQuestion("pl_b1_1", QuestionKind.FILL_BLANK, "« Hier, Sophie ___ à Lyon en train. » (aller)", null, listOf("est allée", "a allé", "est allé", "allait"), 0, "Aller takes être + feminine agreement."),
            AssessmentQuestion("pl_b1_2", QuestionKind.MULTIPLE_CHOICE, "Translate: 'This book is better than the other.'", null, listOf("Ce livre est meilleur que l'autre.", "Ce livre est plus bon que l'autre.", "Ce livre est mieux que l'autre.", "Ce livre est moins bien."), 0, "Meilleur is the comparative adjective."),
            AssessmentQuestion("pl_b1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Il neigeait quand je suis sorti de chez moi.", listOf("It was snowing when I left home.", "It will snow tomorrow.", "I stayed home because of snow.", "I bought a warm coat."), 0, "Imparfait vs passé composé."),
            AssessmentQuestion("pl_b1_4", QuestionKind.FILL_BLANK, "« Demain, nous ___ au musée. » (futur proche)", null, listOf("allons aller", "sommes allés", "allions", "avons été"), 0, "Aller + infinitive.")
        )
        CefrLevel.B2 -> listOf(
            AssessmentQuestion("pl_b2_1", QuestionKind.FILL_BLANK, "« Tu as vu Paul ? Oui, je ___ ai parlé ce matin. »", null, listOf("lui", "le", "y", "en"), 0, "Parler à quelqu'un → lui."),
            AssessmentQuestion("pl_b2_2", QuestionKind.FILL_BLANK, "« Il faut que vous ___ prêts avant midi. » (être)", null, listOf("soyez", "êtes", "serez", "étiez"), 0, "Il faut que + subjunctive."),
            AssessmentQuestion("b2_pl_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Si j'ai le temps, je finirai le rapport ce soir.", listOf("If I have time, I will finish the report tonight.", "If I had time, I would finish.", "I finished the report yesterday.", "I don't have time."), 0, "Si + présent → futur simple."),
            AssessmentQuestion("pl_b2_4", QuestionKind.MULTIPLE_CHOICE, "Positive cause connector:", null, listOf("Grâce à", "À cause de", "Malgré", "Quoique"), 0, "Grâce à is for positive causes.")
        )
        CefrLevel.C1 -> listOf(
            AssessmentQuestion("pl_c1_1", QuestionKind.FILL_BLANK, "« Si elle ___ plus tôt, elle aurait vu le directeur. »", null, listOf("était arrivée", "est arrivée", "arrivait", "arrivera"), 0, "Si + plus-que-parfait → conditionnel passé."),
            AssessmentQuestion("pl_c1_2", QuestionKind.MULTIPLE_CHOICE, "Correct same-subject purpose phrase:", null, listOf("Il s'entraîne afin de réussir.", "Il s'entraîne afin qu'il réussisse.", "Il s'entraîne pour que réussir.", "Il s'entraîne à moins de réussir."), 0, "Afin de + infinitive when subject matches."),
            AssessmentQuestion("pl_c1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Quoi qu'on en dise, cette réforme était indispensable.", listOf("Whatever people say, this reform was essential.", "Because everyone agreed, it passed.", "Although it failed, we tried.", "I should have voted earlier."), 0, "C1 concessive nuance."),
            AssessmentQuestion("pl_c1_4", QuestionKind.FILL_BLANK, "« ___ ce retard soit regrettable, nous poursuivons. »", null, listOf("Bien que", "Parce que", "Puisque", "Afin que"), 0, "Bien que + subjunctive.")
        )
        CefrLevel.A1 -> emptyList()
    }
}
