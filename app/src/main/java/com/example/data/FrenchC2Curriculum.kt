package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchC2Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c2_u1",
            cefr = CefrLevel.C2,
            orderInLevel = 1,
            title = "Unit 23 • C2 Grammar Traps & Hyper-Precision (NCLC 11)",
            description = "Master Voltaire/C2 agreement traps: tout/quelque/quel que, faire+inf, mood shifts, imperfect subjunctive & concordance.",
            trophyTitle = "Voltaire C2 Orthographe Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "c2_u1_l1",
                    unitId = "c2_u1",
                    cefr = CefrLevel.C2,
                    orderInUnit = 1,
                    title = "Tout, Quelque, Quel que & Même",
                    subtitle = "Adverb vs determiner agreement traps at C2 mastery",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Elles étaient tout émues vs Elles étaient toutes contentes.", "Tout (adverb = 'quite') only agrees before feminine consonant/h aspiré!", "/tu.t‿e.my/ • /tut kɔ̃.tɑ̃t/", "Rule: 'Tout' adverb stays 'tout' before masculine OR feminine vowel, but agrees 'toute(s)' before fem consonant!"),
                        StudyCard("Quelque brillants qu'ils soient ≠ Quelques progrès qu'il fasse.", "However brilliant (adverb = invariable) vs Whatever progress (det = agrees)!", "/kɛl.kə bʁi.jɑ̃/", "Before an adjective ('quelque brillants que'), quelque is invariable; before noun, it takes -s!"),
                        StudyCard("Quelles que soient vos raisons, agissez avec mesure.", "Whatever your reasons may be, act with restraint.", "/kɛl kə swa vo ʁɛ.zɔ̃/", "Two words 'quel(le)(s) que' + être agrees with the subject ('vos raisons' → quelles que soient)!"),
                        StudyCard("Les auteurs eux-mêmes reconnaissent cette limite.", "The authors themselves recognize this limit.", "/ø mɛm/", "After noun/pronoun = agrees (mêmes); modifying verb/adverb = invariable (même eux!)."),
                        StudyCard("Même les experts les plus aguerris hésitent parfois.", "Even the most seasoned experts hesitate at times.", "/mɛm le.z‿ɛks.pɛʁ/", "Adverbial 'même' (= even) never takes -s before a plural noun."),
                        StudyCard("Toute autre solution serait préférable (any other) vs Tout autre (completely different).", "Toute autre (any other) vs tout autre (altogether different).", "/tut otʁ/", "If 'tout' modifies 'autre' meaning 'entirely different', it stays invariable before masculine or feminine!"),
                        StudyCard("Cette maison est tout à fait différente de l'autre.", "This house is completely different from the other.", "/tu.t‿a fɛ/", "Notice liaison in tout_à fait; jamais 'toute à fait'."),
                        StudyCard("Des travaux quelque peu complexes mais fort utiles.", "Somewhat complex yet very useful work.", "/kɛl.kə pø/", "Quelque peu (= somewhat) is always singular adverbial.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u1_l1_q1", QuestionKind.FILL_BLANK, "Agreement trap: « Elle est restée ___ surprise en lisant la lettre. » (quite surprised)", null, listOf("toute", "tout", "toutes", "tous"), 0, "Adverb 'tout' agrees before a feminine adjective starting with consonant ('surprise') → toute!"),
                        AssessmentQuestion("c2_u1_l1_q2", QuestionKind.FILL_BLANK, "Feminine vowel trap: « Elles étaient ___ heureuses de ce résultat. » (quite happy, silent h)", null, listOf("tout", "toutes", "toute", "tous"), 0, "Before feminine vowel/silent h ('heureuses'), adverbial 'tout' stays invariable → tout heureuses!"),
                        AssessmentQuestion("c2_u1_l1_q3", QuestionKind.FILL_BLANK, "Pick the 2-word agreement: « ___ soient les difficultés, nous tiendrons bon. »", null, listOf("Quelles que", "Quelque", "Quel que", "Quelques"), 0, "Agree with feminine plural subject 'les difficultés' → Quelles que soient."),
                        AssessmentQuestion("c2_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Contrast 'quelque' before adjective vs noun:", null, listOf("Quelque habiles qu'ils soient / Quelques efforts qu'ils fassent", "Quelques habiles qu'ils soient / Quelque efforts", "Quelque toujours invariable", "Quelques toujours invariable"), 0, "Adverb before adj = invariable quelque; determiner before plural noun = quelques."),
                        AssessmentQuestion("c2_u1_l1_q5", QuestionKind.LISTENING_CHOICE, "Listen to the nuance:", "C'est une tout autre affaire que celle que nous examinions hier.", listOf("This is a completely different matter from what we examined yesterday.", "Any other meeting would work.", "Both matters are identical.", "Yesterday's affair solved this."), 0, "Tout autre = completely different (adverb 'tout')."),
                        AssessmentQuestion("c2_u1_l1_q6", QuestionKind.FILL_BLANK, "Pronoun emphasis: « Ces décisions, nous les avons prises ___ . » (ourselves)", null, listOf("nous-mêmes", "nous-même", "même nous", "mêmes"), 0, "Plural pronoun 'nous' (not royal singular) → nous-mêmes."),
                        AssessmentQuestion("c2_u1_l1_q7", QuestionKind.MULTIPLE_CHOICE, "Which sentence contains an orthographe error?", null, listOf("Mêmes les plus sceptiques ont applaudi.", "Même les plus sceptiques ont applaudi.", "Les membres eux-mêmes l'ont voté.", "Quel que soit votre choix, assumez-le."), 0, "Adverbial 'même' meaning 'even' is invariable."),
                        AssessmentQuestion("c2_u1_l1_q8", QuestionKind.FILL_BLANK, "Complete: « Elles étaient ___ honteuses de ce retard. » (h aspiré!)", null, listOf("toutes", "tout", "toute", "tous"), 0, "'Honteux' has an aspirated h (consonant behavior) → toutes honteuses!")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u1_l2",
                    unitId = "c2_u1",
                    cefr = CefrLevel.C2,
                    orderInUnit = 2,
                    title = "Participles with Faire, Laisser & Reflexives",
                    subtitle = "La pièce que j'ai fait construire vs qu'elle s'est laissé convaincre",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("La maison que j'ai fait construire est lumineuse.", "The house I had built is bright.", "/kə ʒɛ fɛ kɔ̃s.tʁɥiʁ/", "Golden C2 rule: 'fait' followed by an infinitive is ALWAYS INVARIABLE!"),
                        StudyCard("Elle s'est laissé séduire par ce projet.", "She let herself be charmed by this project.", "/sɛ lɛ.se se.dɥiʁ/", "Classic rule & modern tolerance: traditional 'laissé' invariable if subject receives infinitive's action (séduire → elle)!"),
                        StudyCard("Les chanteuses que j'ai entendues chanter étaient sublimes.", "The female singers I heard singing were sublime.", "/kə ʒɛ ɑ̃.tɑ̃.dy ʃɑ̃.te/", "With voir/entendre/regarder + inf: agree if preceding COD DOES the infinitive ('les chanteuses chantent' → entendues)!"),
                        StudyCard("La sonate que j'ai entendu jouer m'a bouleversé.", "The sonata I heard played moved me deeply.", "/ɑ̃.tɑ̃.dy ʒwe/", "Does the sonata play? No, someone plays the sonata → invariable 'entendu'!"),
                        StudyCard("Ils se sont parlé longtemps mais ne se sont pas vus depuis.", "They spoke to each other for long but haven't seen each other since.", "/sə sɔ̃ paʁ.le/", "Parler À quelqu'un → se = COI → NO agreement ('parlé'); Voir quelqu'un → se = COD → 'vus'!"),
                        StudyCard("Elles se sont succédé à la présidence pendant vingt ans.", "They succeeded one another as president for twenty years.", "/sə sɔ̃ syk.se.de/", "Succéder À, nuire À, plaire À, téléphoner À → ALWAYS invariable in reflexive PC!"),
                        StudyCard("Les chaleurs qu'il a fait cet été ont battu des records.", "The heatwaves there were this summer broke records.", "/kil a fɛ/", "Impersonal verb participles ('les efforts qu'il a fallu', 'la pluie qu'il y a eu') are ALWAYS invariable!"),
                        StudyCard("Elle s'est coupé le doigt (invariable) vs Elle s'est coupée (agrees).", "Body-part reflexive rule: COD follows ('le doigt') → coupé stays invariable.", "/ku.pe lə dwa/", "Ask 'qui/quoi' AFTER the verb: coupé quoi? le doigt (so 'se' is COI → invariable!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u1_l2_q1", QuestionKind.FILL_BLANK, "Causative faire + infinitive: « Voici les lettres qu'elle a ___ envoyer hier. »", null, listOf("fait", "faites", "faite", "faits"), 0, "'Fait' + infinitive is strictly invariable in French!"),
                        AssessmentQuestion("c2_u1_l2_q2", QuestionKind.FILL_BLANK, "Impersonal trap: « Je salue les sacrifices qu'il a ___ consentir. » (falloir)", null, listOf("fallu", "fallus", "fallue", "fallues"), 0, "Impersonal 'il a fallu' never agrees with preceding 'les sacrifices'."),
                        AssessmentQuestion("c2_u1_l2_q3", QuestionKind.MULTIPLE_CHOICE, "Pick the sentence with strictly accurate 'entendre + infinitive' agreement:", null, listOf("Les actrices que j'ai vues entrer ont salué le public.", "Les actrices que j'ai vu entrer ont salué.", "La chanson que j'ai entendue composer par Paul.", "La maison que j'ai faite bâtir."), 0, "'Les actrices' perform 'entrer' → vues; song doesn't compose itself; fait + inf invariable."),
                        AssessmentQuestion("c2_u1_l2_q4", QuestionKind.FILL_BLANK, "Reflexive COI verb: « Les trois directrices se sont ___ sans heurt. » (succéder)", null, listOf("succédé", "succédées", "succédés", "succédée"), 0, "Succéder À quelqu'un → se is COI → invariable succédé."),
                        AssessmentQuestion("c2_u1_l2_q5", QuestionKind.FILL_BLANK, "Body-part trap: « Claire s'est ___ les mains avant le repas. » (laver)", null, listOf("lavé", "lavée", "lavées", "lavés"), 0, "COD 'les mains' follows verb → 'se' is COI ('for herself') → lavé invariable."),
                        AssessmentQuestion("c2_u1_l2_q6", QuestionKind.LISTENING_CHOICE, "Listen to the artistic critique:", "La symphonie que nous avons entendu interpréter hier soir restera mémorable.", listOf("The symphony we heard performed last night will remain memorable.", "The symphony performed by itself.", "We composed a symphony.", "Nobody played last night."), 0, "Symphonie is object of interpréter (doesn't play itself) → entendu."),
                        AssessmentQuestion("c2_u1_l2_q7", QuestionKind.MULTIPLE_CHOICE, "Which reflexive pair is invariable in passé composé?", null, listOf("Elles se sont souri et se sont plu.", "Elles se sont rencontrées à Lyon.", "Elles se sont souvenues du voyage.", "Elles se sont inscrites au cours."), 0, "Sourire À and plaire À → COI 'se' → invariable."),
                        AssessmentQuestion("c2_u1_l2_q8", QuestionKind.FILL_BLANK, "Compare body-part position: « Les mains qu'elle s'est ___ étaient glacées. » (laver)", null, listOf("lavées", "lavé", "lavée", "lavés"), 0, "Here the COD 'les mains' precedes the verb via 'que' → agrees lavées!")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u1_l3",
                    unitId = "c2_u1",
                    cefr = CefrLevel.C2,
                    orderInUnit = 3,
                    title = "Hyper-Subtle Mood Shifts",
                    subtitle = "Il semble que vs il me semble que • de sorte que • tout... que",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Il semble que la crise soit durable (subj) vs Il me semble qu'elle est passagère (ind).", "No indirect pronoun → subjunctive; WITH 'me/lui/nous' → indicative!", "/il sɑ̃bl kə... swa/", "Why? 'Il semble que' signals uncertainty; 'il ME semble que' asserts a personal conviction!"),
                        StudyCard("De façon qu'il réussisse (purpose = subj) vs De façon qu'il a réussi (result = ind).", "De sorte que / de façon que takes subjunctive for GOAL, indicative for FACTUAL RESULT!", "/də sɔʁt kə/", "Tiny mood switch completely changes meaning between intention and achieved consequence."),
                        StudyCard("Si jamais tu pars tôt, préviens-moi.", "Si + indicative, BUT 'supposé que / pour peu que / sans que' → subjunctive.", "/puʁ pø kə/", "'Pour peu que' (= if ever so slightly / given the slightest) triggers subjunctive!"),
                        StudyCard("Le fait qu'il ait répondu vite rassure tout le monde.", "Topic-fronted 'Le fait que...' takes subjunctive (even for a real fact!).", "/lə fɛ kil ɛ/", "Notice how 'C'est un fait qu'il a répondu' takes indicative, while fronted 'Que/Le fait que...' prefers subjunctive!"),
                        StudyCard("Je cherche un appartement qui ait une terrasse (subj) vs qui a une terrasse (ind).", "Indefinite hypothetical ideal (subj) vs existing known place (ind)!", "/ki ɛ yn te.ʁas/", "Subjunctive in relative clauses signals an unverified wish vs specific existence."),
                        StudyCard("C'est le seul témoin qui ait tout vu.", "Superlative / unique restrictor (le seul, le premier, l'unique) → subjunctive.", "/lə sœl te.mwɛ̃/", "Superlative antecedent + subjunctive softens or underlines subjective judgment."),
                        StudyCard("Il ne croit pas que ce soit utile (subj) vs Croit-il qu'il pleuvra ? (subj or ind).", "Negated/interrogative verbs of opinion shift to subjunctive (or conditional).", "/nə kʁwa pa kə/", "Interrogative inversion ('Pensez-vous qu'il vienne ?') favors subjunctive in formal French."),
                        StudyCard("Tout érudit qu'il est / soit, il reste modeste.", "Both indicative and subjunctive occur after 'tout... que', with indicative highlighting reality.", "/tu.t‿e.ʁy.di/", "Indicative emphasizes conceded reality; subjunctive stresses hypothesis.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u1_l3_q1", QuestionKind.FILL_BLANK, "Impersonal vs personal conviction: « Il me semble que cette approche ___ efficace. » (être)", null, listOf("est", "soit", "fût", "être"), 0, "'Il ME semble que' (with me/nous/lui) expresses personal belief → indicative 'est'!"),
                        AssessmentQuestion("c2_u1_l3_q2", QuestionKind.FILL_BLANK, "Without indirect pronoun: « Il semble que l'accord ___ encore fragile. » (être)", null, listOf("soit", "est", "sera", "était"), 0, "Bare 'Il semble que' signals uncertainty → subjunctive 'soit'."),
                        AssessmentQuestion("c2_u1_l3_q3", QuestionKind.MULTIPLE_CHOICE, "What does the indicative mood communicate in « Il a parlé lentement, de sorte que tout le monde a compris »?", null, listOf("An actual, accomplished result ('with the result that everyone understood')", "A hoped-for intention not yet realized", "A hypothetical warning", "A sarcastic remark"), 0, "De sorte que + indicative = achieved consequence; + subjunctive = intended goal."),
                        AssessmentQuestion("c2_u1_l3_q4", QuestionKind.FILL_BLANK, "Hypothetical ideal in relative clause: « Nous cherchons une candidate qui ___ maîtriser le droit maritime. »", null, listOf("sache", "sait", "saura", "savait"), 0, "No specific person yet exists → subjunctive 'sache'."),
                        AssessmentQuestion("c2_u1_l3_q5", QuestionKind.FILL_BLANK, "Triggered by 'pour peu que': « Pour peu qu'on ___ attentif, ce biais saute aux yeux. » (être)", null, listOf("soit", "est", "sera", "était"), 0, "Pour peu que ('given even a little') ALWAYS takes subjunctive."),
                        AssessmentQuestion("c2_u1_l3_q6", QuestionKind.LISTENING_CHOICE, "Listen to the formal subject clause:", "Qu'il ait accepté de témoigner malgré les pressions force le respect.", listOf("That he agreed to testify despite pressure commands respect.", "He refused to testify under pressure.", "Pressures stopped any testimony.", "Nobody respected his decision."), 0, "Fronted 'Que + subjunctive' clause functioning as subject."),
                        AssessmentQuestion("c2_u1_l3_q7", QuestionKind.MULTIPLE_CHOICE, "Pick the sentence expressing INTENDED PURPOSE rather than observed outcome:", null, listOf("Réglez le micro de façon qu'on vous entende au fond.", "On a réglé le micro de façon qu'on vous entend bien.", "Il a agi si bien que chacun l'a félicité.", "Il me semble que le son est clair."), 0, "De façon que + subjunctive (entende) = intended goal."),
                        AssessmentQuestion("c2_u1_l3_q8", QuestionKind.FILL_BLANK, "Superlative relative: « C'est l'analyse la plus lucide que j'___ lue cette année. »", null, listOf("aie", "ai", "aurai", "avais"), 0, "Superlative 'la plus lucide' triggers subjunctive past: que j'aie lue.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u1_l4",
                    unitId = "c2_u1",
                    cefr = CefrLevel.C2,
                    orderInUnit = 4,
                    title = "Literary Imperfect & Pluperfect Subjunctive",
                    subtitle = "Fût-ce, eût-il fallu, qu'il parlât — recognition & fossilized gems",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Fût-ce au prix d'un long effort, il faut persévérer.", "Be it even at the cost of a long effort, we must persevere.", "/fys o pʁi/", "Fût-ce = 'even if it were' (fossilized 3rd-person imperfect subjunctive of être—still alive in C2 prose!)."),
                        StudyCard("Ne fût-ce que pour vérifier les sources, lisons l'annexe.", "Were it only to verify sources, let's read the appendix.", "/nə fys kə puʁ/", "Ne fût-ce que = even if only / if only to (very chic in oral & written C2!)."),
                        StudyCard("Encore eût-il fallu qu'il nous avertît à temps.", "Even then, he would have had to warn us in time.", "/ɑ̃.kɔʁ y.til fa.ly... a.vɛʁ.ti/", "3rd-person circumflex vowel marks imperfect subjunctive: il parlât, il finît, il vînt, il fût, il eût!"),
                        StudyCard("Plût au ciel qu'une telle sagesse prévalût !", "Would to heaven such wisdom prevailed!", "/ply.t‿o sjɛl/", "Classical inverted optative wish (Plût au ciel que...)."),
                        StudyCard("Eût-elle connu l'issue, elle eût renoncé.", "Had she known the outcome, she would have given up.", "/y.t‿ɛl kɔ.ny/", "In high literature, pluperfect subjunctive replaces both 'si + PQP' AND 'conditionnel passé'!"),
                        StudyCard("Sans qu'il prononçât un mot, tous comprirent.", "Without his uttering a word, everyone understood.", "/pʁɔ.nɔ̃.sa/", "Notice imperfect subjunctive = passé simple stem + -sse / -ssions / -^t!"),
                        StudyCard("Dût le projet être ajourné, la sécurité prime.", "Even if the project had to be postponed, safety comes first.", "/dy lə pʁɔ.ʒɛ/", "Inverted concessive 'Dût + subject + inf' = even though it should have to!"),
                        StudyCard("Aujourd'hui, seul le style littéraire ou juridique garde -ât / -ît ; C2 requiert la maîtrise de 'fût-ce' & 'eût-il'.", "Today only literary/legal style keeps -ât/-ît; C2 expects active command of 'fût-ce' & 'eût-il'.", "/fys/", "Don't overuse 'que vous parlassiez'—focus on decoding classics and wielding 'ne fût-ce que'!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u1_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Meaning of « ne fût-ce que cinq minutes »:", null, listOf("If only for / even just five minutes", "Not for five whole minutes", "Never five minutes", "About five minutes ago"), 0, "Fossilized imperfect subjunctive idiom = even if only."),
                        AssessmentQuestion("c2_u1_l4_q2", QuestionKind.FILL_BLANK, "Fixed C2 idiom: « Ce texte mérite d'être lu, ne ___ que pour son style incisif. »", null, listOf("fût-ce", "soit-il", "était-ce", "sera-ce"), 0, "Ne fût-ce que = if only / even just."),
                        AssessmentQuestion("c2_u1_l4_q3", QuestionKind.MULTIPLE_CHOICE, "Spot the tense difference: « il eut » vs « il eût » (with circumflex):", null, listOf("il eut = passé simple; il eût = imperfect subjunctive (or conditionnel passé 2e forme)", "Just a spelling typo", "il eût = future", "il eut = present"), 0, "Circumflex signals subjunctive imperfect in 3rd singular (-ât, -ît, -ût, -înt)!"),
                        AssessmentQuestion("c2_u1_l4_q4", QuestionKind.LISTENING_CHOICE, "Listen to the literary conditional:", "Eût-il disposé de délais supplémentaires, son mémoire n'eût pas été meilleur.", listOf("Even if he had had extra time, his thesis would not have been better.", "He finished early with extra time.", "He refused to submit a thesis.", "Extra time improved his grade sharply."), 0, "Literary pluperfect subjunctive counterfactual."),
                        AssessmentQuestion("c2_u1_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What does « Dût-il nous en coûter » mean?", null, listOf("Even if it should cost us dearly", "He owed us nothing", "Once costs drop", "Because it cost too much"), 0, "Inverted concessive devoir in imperfect subjunctive."),
                        AssessmentQuestion("c2_u1_l4_q6", QuestionKind.FILL_BLANK, "Classic retrospective critique: « Encore ___ fallu que chacun lût le rapport ! »", null, listOf("eût-il", "a-t-il", "est-il", "fût-il"), 0, "Encore eût-il fallu que... (high register variant of aurait-il fallu)."),
                        AssessmentQuestion("c2_u1_l4_q7", QuestionKind.MULTIPLE_CHOICE, "In « avant qu'il ne partît », what tense/mood is « partît »?", null, listOf("Imperfect subjunctive (literary anteriority after a past tense)", "Simple past indicative", "Present conditional", "Past imperative"), 0, "Circumflex î + -t marks 3rd-person singular imperfect subjunctive of partir."),
                        AssessmentQuestion("c2_u1_l4_q8", QuestionKind.LISTENING_CHOICE, "Listen to the essay argument:", "Toute réforme, fût-elle modeste, rencontre d'abord des résistances inertielles.", listOf("Any reform, however modest, initially meets inertial resistance.", "No modest reform ever faces pushback.", "Only radical reforms cause debate.", "Reforms never encounter inertia."), 0, "Fût-elle modeste = even if it be modest.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u1_l5",
                    unitId = "c2_u1",
                    cefr = CefrLevel.C2,
                    orderInUnit = 5,
                    title = "Concordance des Temps (Sequence Mastery)",
                    subtitle = "Reported past, future-in-the-past & subjunctive alignment",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Elle a affirmé qu'elle viendrait le lendemain.", "She stated she would come the next day.", "/vjɛ̃.dʁɛ lə lɑ̃.də.mɛ̃/", "Past reporting verb shifts Futur simple → Conditionnel présent ('future in the past')!"),
                        StudyCard("Il prétendait qu'il avait déjà remis le pli la veille.", "He claimed he had already handed in the envelope the day before.", "/la.vɛ de.ʒa ʁə.mi/", "Passé composé shifts to Plus-que-parfait; hier → la veille."),
                        StudyCard("Je pensais que la Terre était ronde — NO, est ronde ! (eternal truth).", "General/timeless truths stay in PRESENT even after a past reporting verb!", "/ɛ ʁɔ̃d/", "Exception: permanent scientific/general truths may keep present indicative!"),
                        StudyCard("Il craignait qu'on ne découvrît / qu'on ne découvre la faille.", "Literary sequence uses imp. subj., modern French uses present subjunctive.", "/kɔ̃ nə de.kuvʁ/", "In modern standard C2 French, present subjunctive follows past main clauses seamlessly!"),
                        StudyCard("Elle avait promis qu'elle aurait fini avant mon retour.", "She had promised she would have finished before my return.", "/o.ʁɛ fi.ni/", "Futur antérieur shifts to Conditionnel passé under past main clause."),
                        StudyCard("Il m'a demandé ce que je ferais dans trois jours → trois jours plus tard.", "Dans + duration shifts to '...plus tard / après' in past indirect speech.", "/tʁwa ʒuʁ ply taʁ/", "Time shift table: aujourd'hui→ce jour-là, demain→le lendemain, ici→là-bas."),
                        StudyCard("Nous ignorions si la séance avait bien eu lieu.", "We didn't know whether the session had indeed taken place.", "/a.vɛ bjɛ̃ y ljø/", "Indirect yes/no question uses 'si' + plus-que-parfait/imparfait (never *si avec conditionnel de futur!)."),
                        StudyCard("Il déclara qu'il ne céderait point, quel qu'en fût le prix.", "Literary narration blends passé simple + conditionnel + imperfect subjunctive seamlessly.", "/sə.dʁɛ pwɛ̃/", "Classic historical chronicle concordance.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u1_l5_q1", QuestionKind.FILL_BLANK, "Future-in-the-past: « Le directeur a annoncé que le site ___ ses portes en mai. » (fermer)", null, listOf("fermerait", "fermera", "ferme", "aurait fermé"), 0, "Past reporting verb ('a annoncé') converts future announcement into conditionnel présent (fermerait)."),
                        AssessmentQuestion("c2_u1_l5_q2", QuestionKind.FILL_BLANK, "Futur antérieur shift: « Il m'avait assuré qu'il ___ le rapport avant midi. » (terminer)", null, listOf("aurait terminé", "aura terminé", "terminerait", "a terminé"), 0, "Completed future deadline from past vantage → conditionnel passé (aurait terminé)."),
                        AssessmentQuestion("c2_u1_l5_q3", QuestionKind.MULTIPLE_CHOICE, "Transpose « Demain, j'aurai terminé » into past indirect speech (« Il dit qu'... » → « Il a dit qu'... »):", null, listOf("Il a dit que le lendemain il aurait terminé.", "Il a dit que demain il aura terminé.", "Il a dit que la veille il aurait terminé.", "Il a dit qu'hier il terminerait."), 0, "Demain → le lendemain; futur antérieur → conditionnel passé."),
                        AssessmentQuestion("c2_u1_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the court report:", "Le témoin affirma qu'il n'avait jamais aperçu ce véhicule auparavant.", listOf("The witness affirmed that he had never seen that vehicle beforehand.", "He sees the vehicle daily now.", "He promised to buy the vehicle.", "Nobody questioned the witness."), 0, "Passé simple (affirma) + plus-que-parfait (avait aperçu)."),
                        AssessmentQuestion("c2_u1_l5_q5", QuestionKind.MULTIPLE_CHOICE, "When is keeping the PRESENT tense after a past reporting verb grammatically recommended?", null, listOf("When stating an enduring fact or universal truth ('Galilée prouva que la Terre tourne')", "Whenever the speaker forgets past endings", "In every 'si' conditional clause", "After passé simple only"), 0, "Permanent truths preserve the present tense."),
                        AssessmentQuestion("c2_u1_l5_q6", QuestionKind.FILL_BLANK, "Time adverb shift: « Ce jour-là, elle se rappela ce qu'il lui avait confié deux mois ___. »", null, listOf("auparavant", "il y a", "dans", "demain"), 0, "Relative past ('two months earlier') uses 'auparavant / plus tôt', NOT 'il y a'!"),
                        AssessmentQuestion("c2_u1_l5_q7", QuestionKind.MULTIPLE_CHOICE, "Which indirect question correctly reports « Est-ce que vous viendrez lundi ? »?", null, listOf("Elle m'a demandé si je viendrais le lundi suivant.", "Elle m'a demandé que je viendrai lundi.", "Elle m'a demandé si je viendrai.", "Elle m'a demandé qu'est-ce que je viendrais."), 0, "'Si' + conditionnel (future-in-the-past) is valid when 'si' means 'whether'—NOT 'if'!"),
                        AssessmentQuestion("c2_u1_l5_q8", QuestionKind.FILL_BLANK, "Complete modern C2 alignment: « Il exigea sur-le-champ que chacun ___ ses responsabilités. »", null, listOf("prenne", "prend", "prendra", "prenait"), 0, "Modern standard sequence allows present subjunctive (prenne) cleanly after past exigere.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c2_u1_rev_1", QuestionKind.FILL_BLANK, "Agreement: « Elles sont arrivées ___ essoufflées mais ___ contentes. » (vowel vs consonant)", null, listOf("tout / toutes", "toutes / tout", "toute / toute", "tous / tous"), 0, "Invariable before vowel ('essoufflées'), agrees before fem consonant ('contentes')."),
                AssessmentQuestion("c2_u1_rev_2", QuestionKind.FILL_BLANK, "Causative trap: « Les archives qu'elle a ___ numériser datent du XVIIIe siècle. »", null, listOf("fait", "faites", "faite", "faits"), 0, "'Fait' + infinitive stays invariable!"),
                AssessmentQuestion("c2_u1_rev_3", QuestionKind.MULTIPLE_CHOICE, "Spot the subtle mood contrast: « Il semble qu'elle ___ raison, mais il me semble qu'il ___ tort. »", null, listOf("ait / a", "a / ait", "ait / ait", "a / a"), 0, "Il semble que + subjunctive (ait); Il ME semble que + indicative (a)!"),
                AssessmentQuestion("c2_u1_rev_4", QuestionKind.FILL_BLANK, "Fossilized C2 concession: « Venez nous voir, ne ___ que dix minutes ! »", null, listOf("fût-ce", "soit-ce", "eût-ce", "fut-ce"), 0, "Ne fût-ce que = even if only."),
                AssessmentQuestion("c2_u1_rev_5", QuestionKind.FILL_BLANK, "Indirect speech time shift: « Il promit qu'il s'en occuperait trois jours ___ . »", null, listOf("plus tard", "dans", "en", "il y a"), 0, "Dans 3 jours → 3 jours plus tard."),
                AssessmentQuestion("c2_u1_rev_6", QuestionKind.MULTIPLE_CHOICE, "Choose accurate 'quel(le) que' vs 'quelque':", null, listOf("Quelque brillant qu'il soit, quelles que soient ses preuves...", "Quelques brillant qu'il soit, quelque soient ses preuves...", "Quel qu'habile qu'il soit...", "Quelques soient ses preuves..."), 0, "Quelque + adj (invariable) vs Quelles que soient (agrees with noun subject)."),
                AssessmentQuestion("c2_u1_rev_7", QuestionKind.FILL_BLANK, "Reflexive verb check: « Ces deux chercheuses se sont longtemps ___ par courriel. » (écrire)", null, listOf("écrit", "écrites", "écrits", "écrite"), 0, "Écrire À quelqu'un → 'se' is COI → invariable écrit!"),
                AssessmentQuestion("c2_u1_rev_8", QuestionKind.LISTENING_CHOICE, "Listen to the C2 sentence:", "Les pièces que j'ai entendu jouer au conservatoire m'ont semblé tout à fait remarquables.", listOf("The pieces I heard played at the conservatory struck me as completely remarkable.", "The pieces played themselves.", "I disliked the conservatory completely.", "Nobody played at all."), 0, "Entendu invariable + tout à fait invariable.")
            )
        ),
        CurriculumUnit(
            id = "c2_u2",
            cefr = CefrLevel.C2,
            orderInLevel = 2,
            title = "Unit 24 • Rhetoric, Registers & Precision Lexicon (NCLC 11–12)",
            description = "Master figures of speech, the 3-register ladder, juridical prepositions, literary idioms & near-synonym precision.",
            trophyTitle = "Académie Stylistique C2 Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "c2_u2_l1",
                    unitId = "c2_u2",
                    cefr = CefrLevel.C2,
                    orderInUnit = 1,
                    title = "Figures of Speech & Rhetoric",
                    subtitle = "Litote, antiphrase, euphémisme, oxymore, anaphore",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Litote : « Va, je ne te hais point » (Corneille = je t'aime passionnément).", "Litotes: saying less negatively to imply far more!", "/li.tɔt/", "Classic example: 'Ce n'est pas mal' = it's great; 'Il n'est pas sot' = he's sharp."),
                        StudyCard("Euphémisme : « Il nous a quittés » (= il est mort) ; « un plan social » (= licenciements).", "Euphemism: softening harsh, taboo, or blunt reality.", "/ø.fe.mism/", "Frequent in French political and press vocabulary (demandeurs d'emploi = unemployed)."),
                        StudyCard("Oxymore : « Une obscure clarté » (Corneille) ; « un silence assourdissant ».", "Oxymoron: fusing two contradictory terms side by side.", "/ɔk.si.mɔʁ/", "Evocative poetic/editorial contrast."),
                        StudyCard("Anaphore : répéter un mot en tête de phrases pour frapper l'auditoire.", "Anaphora: repeating the same opening across successive clauses.", "/a.na.fɔʁ/", "Famous in speeches ('Moi président...', Martin Luther King style)."),
                        StudyCard("Antiphrase (ironie) : dire le contraire de ce qu'on pense par moquerie.", "Antiphrasis: saying the opposite of what one truly means.", "/ɑ̃.ti.fʁaz/", "Ex: 'Bravo, quel génie !' after an obvious blunder."),
                        StudyCard("Métonymie : « Boire un verre » (container = contents) ; « L'Élysée déclare... ».", "Metonymy: naming something via a closely linked symbol or place.", "/me.tɔ.ni.mi/", "L'Élysée (French Presidency), Matignon (PM), Quai d'Orsay (Foreign Ministry)!"),
                        StudyCard("Chiasme : symétrie croisée AB / BA (« Il faut manger pour vivre et non vivre pour manger »).", "Chiasmus: mirrored AB/BA rhetorical reversal.", "/kjasm/", "Molière's famous line creates punchy philosophical symmetry."),
                        StudyCard("Périphrase : « La Ville Lumière » (= Paris) ; « L'Hexagone » (= France).", "Periphrasis: descriptive multi-word alias replacing a single noun.", "/pe.ʁi.fʁaz/", "French journalism constantly uses La Ville Rose (Toulouse), Outre-Atlantique (North America).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u2_l1_q1", QuestionKind.MULTIPLE_CHOICE, "Identify the figure of speech in « Un silence assourdissant régnait dans l'amphithéâtre »:", null, listOf("Oxymore", "Anaphore", "Euphémisme", "Périphrase"), 0, "Juxtaposing contradictory 'silence' + 'deafening' = oxymoron."),
                        AssessmentQuestion("c2_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "In French journalism, what does the metonymy « Le Quai d'Orsay » stand for?", null, listOf("The French Ministry of Foreign Affairs", "The Paris train authority", "The Central Bank", "The Ministry of Education"), 0, "Élysée = Presidency, Matignon = PM, Quai d'Orsay = Foreign Affairs, Bercy = Finance."),
                        AssessmentQuestion("c2_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the political speech excerpt:", "Faute de moyens, faute d'écoute, faute de courage, la réforme a échoué.", listOf("Uses anaphora ('faute de') to build rhythmic rhetorical force.", "Uses euphemism to hide failure.", "Uses chiasmus AB/BA.", "Uses metonymy for parliament."), 0, "Repeating 'faute de' at the head of clauses = anaphore."),
                        AssessmentQuestion("c2_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What is « La Ville Lumière » an example of?", null, listOf("Périphrase (descriptive substitution for Paris)", "Oxymore", "Antiphrasis", "Litotes"), 0, "Périphrase replaces a proper name with an evocative phrase."),
                        AssessmentQuestion("c2_u2_l1_q5", QuestionKind.MULTIPLE_CHOICE, "Classify « Il faut rire avant d'être heureux, de peur de mourir sans avoir ri » vs « Il faut manger pour vivre et non vivre pour manger »:", null, listOf("Chiasme (mirrored AB / BA structure)", "Litotes", "Euphemism", "Hyperbole"), 0, "Manger/vivre → vivre/manger = classic chiasme."),
                        AssessmentQuestion("c2_u2_l1_q6", QuestionKind.FILL_BLANK, "Identify the financial metonymy in French news: « ___ prépare le prochain budget de l'État. »", null, listOf("Bercy", "L'Hexagone", "La Sorbonne", "Le Louvre"), 0, "Bercy houses France's Ministry of Economy and Finance."),
                        AssessmentQuestion("c2_u2_l1_q7", QuestionKind.MULTIPLE_CHOICE, "When press reports call layoffs « un plan de sauvegarde de l'emploi », this illustrates:", null, listOf("Un euphémisme", "Une hyperbole", "Un pléonasme", "Une allégorie"), 0, "Softens harsh dismissal news via comforting phrasing."),
                        AssessmentQuestion("c2_u2_l1_q8", QuestionKind.LISTENING_CHOICE, "Listen to the literary appreciation:", "Dire « ce n'est guère mauvais » devant un chef-d'œuvre relève d'une élégante litote.", listOf("Calling a masterpiece 'hardly bad' is an elegant litotes (understatement).", "It is cruel sarcasm.", "It is an oxymoron.", "It exaggerates flaws."), 0, "Litote reinforces affirmation via modest negation.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u2_l2",
                    unitId = "c2_u2",
                    cefr = CefrLevel.C2,
                    orderInUnit = 2,
                    title = "The Tri-Register Mastery Ladder",
                    subtitle = "Soutenu / Courant / Familier parity across everyday concepts",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("S'esquiver (soutenu) • Partir discrètement (courant) • Filer à l'anglaise (idiom) / Se barrer (fam).", "Slip away / Leave quietly / Take off.", "/sɛs.ki.ve/", "C2 mastery requires switching register purposefully—never accidentally!"),
                        StudyCard("Démuni / Impécunieux (soutenu) • Pauvre (courant) • Fauché (familier).", "Destitute / Poor / Broke.", "/ɛ̃.pe.ky.njø/", "Recognize 'être fauché' in film dialogue while writing 'démuni / modeste' in essays."),
                        StudyCard("Courroux / Indignation (soutenu) • Colère (courant) • Rogne / Pétard (familier).", "Wrath / Anger / Irritation.", "/ku.ʁu/", "Journalistic style often uses courroux, indignation, fronde (revolt)."),
                        StudyCard("S'étonner / S'émouvoir (soutenu) • Être surpris (courant) • Tomber des nues / Rester scotché (fam).", "Marvel / Be stunned / Be floored.", "/tɔ̃.be de ny/", "Tomber des nues ('fall from the clouds') = be utterly astounded (refined colloquial)."),
                        StudyCard("Discuter à bâtons rompus (courant/soutenu) • Bavarder (courant) • Tailler une bavette (fam).", "Chat freely without set agenda / Chat / Chew the fat.", "/a ba.tɔ̃ ʁɔ̃.py/", "À bâtons rompus = informal wide-ranging conversation."),
                        StudyCard("Redouter / Appréhender (soutenu) • Craindre (courant) • Avoir la trouille / Flippé (fam).", "Dread / Fear / Be terrified.", "/a.pʁe.ɑ̃.de/", "Appréhender means BOTH 'to dread/fear' AND 'to arrest/grasp'—watch context!"),
                        StudyCard("Prodiguer des conseils (soutenu) • Conseiller (courant) • Tuyauter (fam).", "Lavish advice / Advise / Give a tip.", "/pʁɔ.di.ɡe/", "Prodiguer des soins / des conseils = bestow attentively."),
                        StudyCard("Un labeur acharné (soutenu) • Un travail dur (courant) • Un boulot monstre (fam).", "Relentless toil / Hard work / Huge grind.", "/la.bœʁ/", "Un labeur = noble/literary effort.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u2_l2_q1", QuestionKind.MULTIPLE_CHOICE, "Align Soutenu → Courant → Familier for 'broke / penniless':", null, listOf("Impécunieux → Pauvre → Fauché", "Fauché → Pauvre → Impécunieux", "Courroux → Colère → Rogne", "Labeur → Travail → Bouquin"), 0, "Impécunieux (literary) → pauvre (neutral) → fauché (casual)."),
                        AssessmentQuestion("c2_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does the elevated verb « appréhender » mean in « J'appréhende son verdict »?", null, listOf("I dread / anxiously await his verdict", "I warmly praise his verdict", "I forgot his verdict", "I arrested him"), 0, "Appréhender (+ noun/inf) often means 'to view with apprehension/dread'."),
                        AssessmentQuestion("c2_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the idiomatic report:", "Nous avons discuté à bâtons rompus pendant deux heures sans ordre du jour figé.", listOf("We chatted freely across topics for two hours with no rigid agenda.", "We argued fiercely with wooden sticks.", "The meeting followed strict minutes.", "We stayed silent for two hours."), 0, "À bâtons rompus = wide-ranging, unscripted conversation."),
                        AssessmentQuestion("c2_u2_l2_q4", QuestionKind.FILL_BLANK, "Elevated register: « La médecin lui a ___ des soins attentifs. » (lavished/provided)", null, listOf("prodigué", "tuyauté", "barré", "fauché"), 0, "Prodiguer des soins / des conseils = provide/bestow carefully."),
                        AssessmentQuestion("c2_u2_l2_q5", QuestionKind.MULTIPLE_CHOICE, "When someone says « Je suis tombé des nues ! », they express:", null, listOf("Utter astonishment / shock", "A weather forecast", "Extreme boredom", "Sleepiness"), 0, "Tomber des nues = be dumbfounded."),
                        AssessmentQuestion("c2_u2_l2_q6", QuestionKind.FILL_BLANK, "Select the formal (soutenu) verb for slipping away discreetly: « Il a préféré ___ avant la fin du banquet. »", null, listOf("s'esquiver", "se barrer", "filer", "se casser"), 0, "S'esquiver = slip away quietly (refined register)."),
                        AssessmentQuestion("c2_u2_l2_q7", QuestionKind.MULTIPLE_CHOICE, "What does « s'attirer le courroux de... » mean in press prose?", null, listOf("To incur the wrath / fierce anger of...", "To win the affection of...", "To borrow funds from...", "To imitate the style of..."), 0, "Le courroux = elevated/literary wrath."),
                        AssessmentQuestion("c2_u2_l2_q8", QuestionKind.LISTENING_CHOICE, "Listen to the casual friend remark:", "Désolé, je suis complètement fauché jusqu'à la fin du mois !", listOf("Sorry, I'm completely broke until month-end!", "Sorry, I'm exhausted from mowing.", "I'm leaving town tonight.", "I lost my house keys."), 0, "Fauché = broke/out of cash (familiar spoken French).")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u2_l3",
                    unitId = "c2_u2",
                    cefr = CefrLevel.C2,
                    orderInUnit = 3,
                    title = "Juridical & Classical Prepositions",
                    subtitle = "Eu égard à, nonobstant, faute de quoi, à l'insu de",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Eu égard à la situation exceptionnelle, un délai est accordé.", "In view of / Having regard to the exceptional situation, an extension is granted.", "/ø e.ɡaʁ a/", "Eu égard à + noun = taking into account / in consideration of."),
                        StudyCard("Nonobstant son jeune âge, elle dirige déjà l'institut.", "Notwithstanding her young age, she already leads the institute.", "/nɔ.nɔps.tɑ̃/", "Direct preposition—do NOT insert 'de' after nonobstant!"),
                        StudyCard("Veuillez signer sous huitaine, faute de quoi l'offre expire.", "Please sign within 8 days, failing which the offer expires.", "/fot də kwa/", "Faute de quoi = failing which (links clauses cleanly in contracts & essays)."),
                        StudyCard("Le transfert a eu lieu à l'insu des employés.", "The transfer took place without the employees' knowledge.", "/a lɛ̃.sy de/", "À l'insu de quelqu'un = unbeknownst to someone."),
                        StudyCard("L'arrêt s'applique de plein droit, sans formalité.", "The ruling applies automatically by right, without formality.", "/də plɛ̃ dʁwa/", "De plein droit = as of right / automatically under law."),
                        StudyCard("À charge pour le locataire d'entretenir le jardin.", "With the obligation upon the tenant to maintain the garden.", "/a ʃaʁʒ puʁ/", "À charge pour X de + infinitive = with the responsibility falling on X to..."),
                        StudyCard("Sous peine de nullité, le document doit porter deux signatures.", "On pain of invalidity, the document must bear two signatures.", "/su pɛn də ny.li.te/", "Sous peine de = under penalty of (forfeiture, fine, nullity)."),
                        StudyCard("Le dossier demeure caduc au terme du délai légal.", "The file becomes null/lapsed at the end of the legal period.", "/ka.dyk/", "Caduc / caduque = null and void, obsolete, lapsed.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u2_l3_q1", QuestionKind.FILL_BLANK, "Fixed legal preposition (no 'de'!): « ___ ses réserves initiales, le jury a validé la thèse. »", null, listOf("Nonobstant", "Eu égard", "À l'insu", "Sous peine"), 0, "Nonobstant + noun directly = despite / notwithstanding."),
                        AssessmentQuestion("c2_u2_l3_q2", QuestionKind.FILL_BLANK, "Relative penalty clause: « Réglez la cotisation avant lundi, ___ votre accès sera suspendu. »", null, listOf("faute de quoi", "eu égard à quoi", "à l'insu de quoi", "nonobstant quoi"), 0, "Faute de quoi = failing which / otherwise."),
                        AssessmentQuestion("c2_u2_l3_q3", QuestionKind.MULTIPLE_CHOICE, "What does « agir à l'insu de quelqu'un » mean?", null, listOf("To act behind someone's back / without their knowledge", "To insult someone publicly", "To act on someone's behalf", "To resign immediately"), 0, "À l'insu de = unknown to."),
                        AssessmentQuestion("c2_u2_l3_q4", QuestionKind.LISTENING_CHOICE, "Listen to the official notice:", "Eu égard à l'affluence exceptionnelle, deux guichets supplémentaires resteront ouverts.", listOf("In view of exceptional crowds, two extra counters will remain open.", "All counters closed early despite crowds.", "Nobody came to the office.", "Extra fees apply today."), 0, "Eu égard à = taking into account / in view of."),
                        AssessmentQuestion("c2_u2_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Meaning of « un contrat caduc »:", null, listOf("A contract that has lapsed / become void", "A brand-new lucrative contract", "An eternal treaty", "A handwritten draft"), 0, "Caduc (fem. caduque) = lapsed/null and void."),
                        AssessmentQuestion("c2_u2_l3_q6", QuestionKind.FILL_BLANK, "Penalty risk: « Les pièces doivent être certifiées, ___ de rejet automatique. »", null, listOf("sous peine", "à charge", "de plein", "à l'insu"), 0, "Sous peine de = on pain of / under penalty of."),
                        AssessmentQuestion("c2_u2_l3_q7", QuestionKind.FILL_BLANK, "Obligation allocation: « La mairie finance les travaux, ___ pour l'association d'animer le lieu. »", null, listOf("à charge", "faute", "eu égard", "sous peine"), 0, "À charge pour X de + inf = provided X undertakes to..."),
                        AssessmentQuestion("c2_u2_l3_q8", QuestionKind.LISTENING_CHOICE, "Listen to the legal summary:", "Passé le délai de trente jours, la clause de rétractation devient caduque de plein droit.", listOf("After 30 days, the withdrawal clause automatically lapses as of right.", "You can cancel anytime forever.", "Fees double after 30 days.", "Two witnesses must sign."), 0, "Caduc de plein droit = void automatically by law.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u2_l4",
                    unitId = "c2_u2",
                    cefr = CefrLevel.C2,
                    orderInUnit = 4,
                    title = "Literary Idioms & Cultural Allusions",
                    subtitle = "À huis clos, coup d'épée dans l'eau, faire florès",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Le procès s'est déroulé à huis clos.", "The trial was held behind closed doors.", "/a ɥi klo/", "Remember: silent 's' in huis (/ɥi/)! Famous Sartre play title too: Huis clos."),
                        StudyCard("Cette pétition fut un coup d'épée dans l'eau.", "This petition was a futile/ineffective gesture.", "/ku de.pe dɑ̃ lo/", "Lit. 'a sword thrust in water'—intense effort yielding zero lasting trace."),
                        StudyCard("Sa théorie fit florès dans les salons européens.", "His theory enjoyed great vogue / took off brilliantly.", "/fɛʁ flɔ.ʁɛs/", "Faire florès = thrive, be all the rage (pronounce final -s!)."),
                        StudyCard("Nous risquons d'ouvrir la boîte de Pandore.", "We risk opening Pandora's box.", "/bwat də pɑ̃.dɔʁ/", "Mythological idiom for triggering uncontrollable cascading troubles."),
                        StudyCard("C'est un secret de Polichinelle !", "That is an open secret!", "/pɔ.li.ʃi.nɛl/", "A secret everybody already knows (from Commedia dell'arte)."),
                        StudyCard("Il a franchi le Rubicon en démissionnant en direct.", "He crossed the Rubicon by resigning live on air.", "/fʁɑ̃.ʃiʁ lə ʁy.bi.kɔ̃/", "Point of no return (Caesar allusion)."),
                        StudyCard("Cette polémique ressemble à une tempête dans un verre d'eau.", "This controversy looks like a tempest in a teacup.", "/tɑ̃.pɛt/", "Much fuss over a trivial issue."),
                        StudyCard("Gardons-nous d'un combat d'arrière-garde.", "Let's avoid fighting a rearguard / outdated battle.", "/daʁ.jɛʁ ɡaʁd/", "Resisting an irreversible historical/technological shift too late.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u2_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What does « un coup d'épée dans l'eau » signify?", null, listOf("A completely futile, fruitless action", "A brilliant diplomatic victory", "A dangerous maritime accident", "A sudden surprise attack"), 0, "Effort that leaves no mark."),
                        AssessmentQuestion("c2_u2_l4_q2", QuestionKind.MULTIPLE_CHOICE, "Meaning of « un secret de Polichinelle »:", null, listOf("An open secret known to everyone", "A top-secret state code", "A forgotten childhood myth", "A private confession"), 0, "Everyone whispers it openly."),
                        AssessmentQuestion("c2_u2_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the political report:", "Les négociations se poursuivront à huis clos tout au long du week-end.", listOf("Negotiations will continue behind closed doors all weekend.", "Negotiations will be broadcast live.", "Negotiators left town.", "Public seats are free."), 0, "À huis clos = behind closed doors / in private session."),
                        AssessmentQuestion("c2_u2_l4_q4", QuestionKind.FILL_BLANK, "Irrevocable decision: « En publiant ce manifeste, l'écrivaine a franchi le ___ . »", null, listOf("Rubicon", "Polichinelle", "Pandore", "Florès"), 0, "Franchir le Rubicon = pass the point of no return."),
                        AssessmentQuestion("c2_u2_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What does « un combat d'arrière-garde » mean?", null, listOf("An outdated, losing struggle against inevitable change", "A modern military victory", "An early-stage startup", "A loyal defense of truth"), 0, "Fighting yesterday's battle."),
                        AssessmentQuestion("c2_u2_l4_q6", QuestionKind.FILL_BLANK, "Enjoy huge vogue: « Ce courant architectural a fait ___ dans les années vingt. »", null, listOf("florès", "huis clos", "verre d'eau", "arrière-garde"), 0, "Faire florès = flourish / enjoy great success."),
                        AssessmentQuestion("c2_u2_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the columnist:", "Autoriser cette dérogation reviendrait à ouvrir la boîte de Pandore.", listOf("Granting this exemption would open a can of worms / Pandora's box.", "The exemption solves every problem.", "Boxes must stay closed during shipping.", "Nobody asked for an exemption."), 0, "Unleash unforeseen cascading problems."),
                        AssessmentQuestion("c2_u2_l4_q8", QuestionKind.MULTIPLE_CHOICE, "How should « Tempête dans un verre d'eau » be translated?", null, listOf("Storm in a teacup / much ado about nothing", "A major maritime crisis", "A refreshing summer drink", "An urgent emergency"), 0, "Disproportionate fuss over something tiny.")
                    )
                ),
                CurriculumLesson(
                    id = "c2_u2_l5",
                    unitId = "c2_u2",
                    cefr = CefrLevel.C2,
                    orderInUnit = 5,
                    title = "Near-Synonym Precision",
                    subtitle = "Engendrer / susciter / induire • démentir / récuser • écueil / entrave",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Susciter (spark an emotion/debate) vs Engendrer (give rise to consequences/system).", "Susciter l'intérêt vs Engendrer des coûts.", "/sy.si.te/ • /ɑ̃.ʒɑ̃.dʁe/", "Choose exact collocations: susciter la polémique, engendrer une crise, induire en erreur!"),
                        StudyCard("Démentir (officially deny facts) vs Récuser (reject authority/legitimacy of judge/claim).", "Démentir une rumeur vs Récuser un argument.", "/de.mɑ̃.tiʁ/ • /ʁe.ky.ze/", "Don't say 'récuser' for a weather rumor or 'démentir' for bias challenge!"),
                        StudyCard("Un écueil (hidden danger/pitfall) vs Une entrave (external hindrance/shackle).", "Éviter un écueil vs Lever une entrave.", "/e.kœj/ • /ɑ̃.tʁav/", "Écueil = reef/pitfall to avoid; entrave = obstacle blocking progress."),
                        StudyCard("Occasionner (cause incidental damage/delay) vs Provoquer (trigger sharply).", "Occasionner des retards vs Provoquer une rupture.", "/ɔ.ka.zjɔ.ne/", "Train delays 'occasionnent une gêne'; insults 'provoquent un tollé'."),
                        StudyCard("Estimer (assess calmly) vs Postuler (posit as an axiom) vs Prétendre (claim doubtfully).", "Nuance epistemic distance via your reporting verb!", "/pɔs.ty.le/", "Using 'prétendre' hints skepticism; 'souligner' grants credibility!"),
                        StudyCard("Dénoter (reveal as a symptom) vs Connoter (evoke secondary cultural/emotional meaning).", "Ce silence dénote un malaise / Ce mot connote le luxe.", "/de.nɔ.te/", "Crucial distinction for DALF C2 textual commentary."),
                        StudyCard("Éprouver (experience deeply) vs Ressentir (feel internally/physically) vs Subir (endure passively).", "Éprouver une joie / Ressentir une douleur / Subir une perte.", "/e.pʁu.ve/", "Rich collocation precision raises C2 Lexique to 20/20."),
                        StudyCard("Étoffer (flesh out/enrich) vs Étayer (prop up with proof/evidence).", "Étoffer son lexique vs Étayer une thèse par des faits.", "/e.tɔ.fe/ • /e.tɛ.je/", "You 'étayer' (shore up) an argument with evidence; you 'étoffer' (expand) a dossier!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c2_u2_l5_q1", QuestionKind.FILL_BLANK, "Exact collocation ('support an argument with proof'): « Il convient d'___ cette hypothèse par des études empiriques. »", null, listOf("étayer", "étoffer", "subir", "démentir"), 0, "Étayer une thèse = back up/substantiate an argument with proof."),
                        AssessmentQuestion("c2_u2_l5_q2", QuestionKind.MULTIPLE_CHOICE, "Which reporting verb discreetly signals skepticism toward the quoted speaker?", null, listOf("Prétendre que...", "Démontrer que...", "Constater que...", "Observer que..."), 0, "'Il prétend que...' implies the speaker may be exaggerating or mistaken."),
                        AssessmentQuestion("c2_u2_l5_q3", QuestionKind.FILL_BLANK, "Hidden reef/pitfall: « Pour éviter tout ___ juridique, consultons un notaire. »", null, listOf("écueil", "courroux", "florès", "verre"), 0, "Éviter un écueil = steer clear of a pitfall."),
                        AssessmentQuestion("c2_u2_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen for the legal verb precision:", "Le ministère a formellement démenti les rumeurs de fermeture publiées ce matin.", listOf("The ministry formally denied this morning's closure rumors.", "The ministry confirmed closures.", "The ministry challenged the judge's neutrality.", "Rumors began tomorrow."), 0, "Démentir une rumeur = issue an official factual denial."),
                        AssessmentQuestion("c2_u2_l5_q5", QuestionKind.FILL_BLANK, "Collocation ('spark curiosity/debate'): « Cette exposition a ___ un vif engouement. »", null, listOf("suscité", "occasionné", "induit", "subi"), 0, "Susciter l'intérêt / l'engouement = spark/arouse enthusiasm."),
                        AssessmentQuestion("c2_u2_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Distinguish « dénoter » vs « connoter »:", null, listOf("Dénoter = indicate/reveal directly; Connoter = carry secondary cultural/emotional overtones", "They are exact synonyms", "Connoter means deny factually", "Dénoter is only musical"), 0, "Denotation vs connotation."),
                        AssessmentQuestion("c2_u2_l5_q7", QuestionKind.FILL_BLANK, "Passively endure: « Le commerce local a ___ de lourdes pertes durant la crue. »", null, listOf("subi", "prodigué", "suscité", "étayé"), 0, "Subir une perte / un revers = suffer/undergo passively."),
                        AssessmentQuestion("c2_u2_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Best pair matching 'obstacle blocking movement' vs 'enriching a resume':", null, listOf("Une entrave / Étoffer un CV", "Un écueil / Démentir un CV", "Une litote / Récuser un CV", "Un labeur / Subir un CV"), 0, "Lever une entrave; étoffer un dossier/CV.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c2_u2_rev_1", QuestionKind.MULTIPLE_CHOICE, "Identify the rhetorical device in « Le Quai d'Orsay a publié un communiqué »:", null, listOf("Métonymie", "Oxymore", "Litote", "Chiasme"), 0, "Physical landmark standing for the Foreign Ministry."),
                AssessmentQuestion("c2_u2_rev_2", QuestionKind.FILL_BLANK, "Direct legal preposition: « ___ les critiques, l'assemblée a adopté le texte. »", null, listOf("Nonobstant", "Eu égard", "Faute", "À l'insu"), 0, "Nonobstant + noun = notwithstanding."),
                AssessmentQuestion("c2_u2_rev_3", QuestionKind.MULTIPLE_CHOICE, "What does « un coup d'épée dans l'eau » describe?", null, listOf("An utterly pointless / ineffective effort", "A thrilling duel", "A naval triumph", "A secret meeting"), 0, "Futility."),
                AssessmentQuestion("c2_u2_rev_4", QuestionKind.FILL_BLANK, "Collocation precision: « Veuillez ___ votre démonstration par des exemples chiffrés. » (substantiate)", null, listOf("étayer", "démentir", "s'esquiver", "subir"), 0, "Étayer = support with solid evidence."),
                AssessmentQuestion("c2_u2_rev_5", QuestionKind.LISTENING_CHOICE, "Listen to the contract warning:", "Les justificatifs doivent parvenir avant vendredi, faute de quoi le dossier sera classé sans suite.", listOf("Supporting docs must arrive by Friday, failing which the file will be closed.", "No documents are required before Friday.", "Files stay open indefinitely.", "Friday's office is closed for holidays."), 0, "Faute de quoi = failing which."),
                AssessmentQuestion("c2_u2_rev_6", QuestionKind.MULTIPLE_CHOICE, "Select the true formal (soutenu) synonym for 'se sauver discrètement':", null, listOf("s'esquiver", "se barrer", "tuyauter", "être fauché"), 0, "S'esquiver = slip away cleanly."),
                AssessmentQuestion("c2_u2_rev_7", QuestionKind.FILL_BLANK, "Complete: « La réunion décisive s'est tenue à ___ clos. » (behind closed doors)", null, listOf("huis", "fût", "peine", "droit"), 0, "À huis clos."),
                AssessmentQuestion("c2_u2_rev_8", QuestionKind.MULTIPLE_CHOICE, "Which figure appears in « Cette obscure clarté qui tombe des étoiles »?", null, listOf("Oxymore", "Euphémisme", "Périphrase", "Anaphore"), 0, "Obscure + clarté fuses two opposites.")
            )
        )
    )
}
