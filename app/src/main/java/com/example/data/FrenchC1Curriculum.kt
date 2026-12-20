package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchC1Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c1_u1",
            cefr = CefrLevel.C1,
            orderInLevel = 1,
            title = "Unit 19 • C1 Rhetoric, Nominalization & Syntax (NCLC 9)",
            description = "Command concessives, academic idioms, nominalization, cleft emphasis & ne explétif.",
            trophyTitle = "Académie C1 Laureate Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "c1_u1_l1",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 1,
                    title = "Concessive & Causal Precision",
                    subtitle = "Quoique, quoi que, quand bien même, attendu que",
                    xpReward = 80,
                    plumeReward = 30,
                    studyCards = listOf(
                        StudyCard("Quoique cette solution soit coûteuse, elle demeure pérenne.", "Although this solution is costly, it remains sustainable.", "/kwa.kə/", "Quoique (1 word) = although (+ subjunctive); quoi que (2 words) = whatever."),
                        StudyCard("Quand bien même il refuserait, nous maintiendrions le cap.", "Even if he were to refuse, we would stay the course.", "/kɑ̃ bjɛ̃ mɛm/", "Quand bien même + conditional expresses strong hypothetical concession."),
                        StudyCard("Or, les données récentes prouvent le contraire.", "Yet / Now, recent data prove the opposite.", "/ɔʁ le dɔ.ne/", "Or introduces a pivotal premise in logical syllogisms and essays."),
                        StudyCard("Attendu que le dossier est incomplet, la demande est ajournée.", "Given that / Whereas the file is incomplete, the request is deferred.", "/a.tɑ̃.dy kə/", "Attendu que / vu que = formal legal & administrative causal conjunctions."),
                        StudyCard("Quoi qu'il en soit, cette orientation mérite d'être débattue.", "Be that as it may, this direction deserves debate.", "/kwa kil ɑ̃ swa/", "Classic C1 pivot after acknowledging counter-arguments."),
                        StudyCard("Tout ambitieux qu'il soit, ce calendrier semble réaliste.", "Ambitious as it may be, this timeline seems realistic.", "/tu.t‿ɑ̃.bi.sjø/", "Tout + adjective + que agrees unexpectedly before feminine nouns ('toute brillante qu'elle est')!"),
                        StudyCard("Dans la mesure où les ressources sont limitées, priorisons.", "Insofar as resources are limited, let's prioritize.", "/dɑ̃ la mə.zyʁ u/", "Dans la mesure où (+ indicative) = insofar as / to the extent that."),
                        StudyCard("Force est de reconnaître qu'il a visé juste, nonobstant les critiques.", "One must admit he aimed right, notwithstanding criticism.", "/nɔ.nɔps.tɑ̃/", "Nonobstant + noun = formal/legal synonym for malgré.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l1_q1", QuestionKind.MULTIPLE_CHOICE, "Distinguish 'quoique' vs 'quoi que':", null, listOf("quoique = although; quoi que = whatever", "quoique = whatever; quoi que = although", "They are interchangeable", "quoique takes indicative"), 0, "One word = although; two words = whatever."),
                        AssessmentQuestion("c1_u1_l1_q2", QuestionKind.FILL_BLANK, "Complete the formal concession: « ___ il en soit, l'accord reste valide. »", null, listOf("Quoi qu'", "Quoiqu'", "Bien qu'", "Afin qu'"), 0, "Quoi qu'il en soit = be that as it may."),
                        AssessmentQuestion("c1_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the rhetorical transition:", "Quand bien même les critiques s'intensifieraient, le projet aboutira.", listOf("Even if criticism were to intensify, the project will succeed.", "Because critics praised it, it ended.", "As soon as criticism stops, we begin.", "Although it failed, we tried."), 0, "Quand bien même + conditional = even if."),
                        AssessmentQuestion("c1_u1_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What does « pérenne » mean in C1 discourse?", null, listOf("Long-lasting / sustainable", "Temporary", "Negligible", "Controversial"), 0, "Pérenne = enduring, sustainable."),
                        AssessmentQuestion("c1_u1_l1_q5", QuestionKind.FILL_BLANK, "Syllogism pivot: « Tous les contrats doivent être datés ; ___, celui-ci ne porte aucune date. »", null, listOf("or", "donc", "afin que", "car"), 0, "'Or' introduces the minor premise contrasting with the general rule."),
                        AssessmentQuestion("c1_u1_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Mood after « quand bien même »:", null, listOf("Conditionnel (présent ou passé)", "Futur simple", "Impératif", "Infinitif seul"), 0, "Quand bien même always pairs with the conditional."),
                        AssessmentQuestion("c1_u1_l1_q7", QuestionKind.FILL_BLANK, "Complete: « ___ les faits soient avérés, l'enquête se poursuit. » (Although)", null, listOf("Quoique", "Quoi que", "Or", "Attendu que"), 0, "Quoique (one word) + subjunctive = although."),
                        AssessmentQuestion("c1_u1_l1_q8", QuestionKind.LISTENING_CHOICE, "Listen to the legal framing:", "Dans la mesure où l'entreprise respecte ces critères, la subvention lui sera maintenue.", listOf("Insofar as the company meets these criteria, its grant will continue.", "Criteria were abolished completely.", "The grant ends regardless of criteria.", "We must rewrite all laws."), 0, "Dans la mesure où = insofar as.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u1_l2",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Idiomatic Mastery & Synthesis",
                    subtitle = "Appeler un chat un chat, loin de + infinitif",
                    xpReward = 85,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Il faut appeler un chat un chat.", "One must call a spade a spade.", "/a.pə.le œ̃ ʃa œ̃ ʃa/", "Speak candidly without hiding behind euphemisms."),
                        StudyCard("Ce compromis permet de ménager la chèvre et le chou.", "This compromise satisfies both sides delicately.", "/me.na.ʒe la ʃɛvʁ/", "Balance conflicting interests without offending either party."),
                        StudyCard("En somme, loin de nuire à la créativité, la contrainte la stimule.", "In short, far from harming creativity, constraint stimulates it.", "/lwɛ̃ də nɥiʁ/", "Loin de + infinitive is an incisive C1 synthesis pivot."),
                        StudyCard("Il a voulu mettre les points sur les i dès le début.", "He wanted to set the record straight right from the start.", "/mɛtʁ le pwɛ̃ syʁ le.z‿i/", "Make expectations crystal clear."),
                        StudyCard("Cette annonce est l'arbre qui cache la forêt.", "This announcement is the tip of the iceberg / hides the larger picture.", "/laʁbʁ ki kaʃ la fɔ.ʁɛ/", "Lit. 'the tree hiding the forest' — focusing on a minor detail obscuring structural issues."),
                        StudyCard("Ne jetons pas le bébé avec l'eau du bain !", "Let's not throw the baby out with the bathwater!", "/lo dy bɛ̃/", "Don't discard good elements while fixing flawed ones."),
                        StudyCard("Tout bien pesé, cette réforme arrive à point nommé.", "All things considered, this reform comes at just the right moment.", "/tu bjɛ̃ pə.ze/", "À point nommé = at the opportune moment; tout bien pesé = all things weighed."),
                        StudyCard("Vous prêchez un convaincu !", "You're preaching to the converted!", "/pʁe.ʃe œ̃ kɔ̃.vɛ̃.ky/", "Witty oral response when someone argues what you already agree with.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l2_q1", QuestionKind.MULTIPLE_CHOICE, "What does « ménager la chèvre et le chou » mean?", null, listOf("To please two opposing sides simultaneously", "To abandon a task", "To speak too bluntly", "To lose patience"), 0, "Essential C1 diplomatic idiom."),
                        AssessmentQuestion("c1_u1_l2_q2", QuestionKind.FILL_BLANK, "Complete the C1 synthesis frame: « ___ de freiner l'innovation, cette règle l'encourage. »", null, listOf("Loin", "Près", "Malgré", "Quoique"), 0, "Loin de + infinitive = far from."),
                        AssessmentQuestion("c1_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the idiom:", "Il a voulu mettre les points sur les i dès le début.", listOf("He wanted to set the record straight right from the start.", "He wanted to write a short letter.", "He forgot to dot his letters.", "He changed his mind at the end."), 0, "Mettre les points sur les i = make things crystal clear."),
                        AssessmentQuestion("c1_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase concludes a formal C1 synthesis eloquently?", null, listOf("Tout bien pesé, il convient de nuancer ce constat.", "Bon, c'est fini maintenant.", "Pour finir, je sais pas trop.", "Et voilà tout."), 0, "Tout bien pesé ('All things considered') signals C1 mastery."),
                        AssessmentQuestion("c1_u1_l2_q5", QuestionKind.MULTIPLE_CHOICE, "What does « l'arbre qui cache la forêt » mean in an editorial?", null, listOf("A visible symptom distracting from a much bigger underlying problem", "A pleasant city park", "Protecting forests from logging", "A clear long-term solution"), 0, "A small detail hiding the deeper issue."),
                        AssessmentQuestion("c1_u1_l2_q6", QuestionKind.FILL_BLANK, "Complete: « La hausse des effectifs arrive à ___ nommé pour absorber la demande. »", null, listOf("point", "pied", "chat", "bain"), 0, "À point nommé = at just the right time."),
                        AssessmentQuestion("c1_u1_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the debate response:", "Critiquer les abus ne signifie pas rejeter tout le modèle : ne jetons pas le bébé avec l'eau du bain.", listOf("Criticizing abuses shouldn't mean discarding the entire model.", "We must abolish the whole system immediately.", "Nothing needs reform.", "Babies shouldn't take warm baths."), 0, "Preserve what works while fixing flaws."),
                        AssessmentQuestion("c1_u1_l2_q8", QuestionKind.MULTIPLE_CHOICE, "When an ally says « Tu prêches un convaincu », they mean:", null, listOf("They already agree completely with your argument", "They strongly disagree", "They are confused", "They want more evidence"), 0, "Preaching to the choir / already convinced.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u1_l3",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 3,
                    title = "Nominalization & Participle Clauses",
                    subtitle = "Concise academic & journalistic phrasing",
                    xpReward = 85,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("La suppression des frais a stimulé la demande.", "Removing fees stimulated demand.", "/la sy.pʁe.sjɔ̃/", "Nominalization turns verbose verb clauses into crisp noun phrases (-tion, -ment, -ance)."),
                        StudyCard("Ayant analysé les chiffres, le comité a tranché.", "Having analyzed the figures, the committee decided.", "/ɛ.jɑ̃.t‿a.na.li.ze/", "Participe passé composé (ayant/étant + participle) expresses anterior cause concisely."),
                        StudyCard("Sous réserve d'approbation par le conseil.", "Subject to approval by the board.", "/su ʁe.zɛʁv/", "Precision prepositional phrase valued in C1 administrative prose."),
                        StudyCard("Étant rentrée tard, elle a reporté l'appel au lendemain.", "Having come home late, she postponed the call to the next day.", "/e.tɑ̃ ʁɑ̃.tʁe/", "Étant + être verb agrees with the subject (rentrée)!"),
                        StudyCard("Accroître → l'accroissement • Résoudre → la résolution.", "To increase → increase • To solve → resolution.", "/akʁwas.mɑ̃/", "DALF C1 synthèse de documents relies heavily on dense nominalization."),
                        StudyCard("S'étant rendu compte de l'erreur, il a réagi aussitôt.", "Having realized the error, he reacted at once.", "/se.tɑ̃ ʁɑ̃.dy kɔ̃t/", "Reflexive participle clause: s'étant + participle."),
                        StudyCard("À défaut d'une réorganisation, l'engorgement persistera.", "Without a reorganization, congestion will persist.", "/ʁe.ɔʁ.ɡa.ni.za.sjɔ̃/", "Pairs negative condition noun smoothly with formal future."),
                        StudyCard("Sitôt la séance levée, les délégués ont débattu.", "As soon as the session adjourned, delegates debated.", "/si.to/", "Participial absolute clause: Sitôt / Une fois + noun + past participle.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Which nominalization concisely replaces 'Parce que la population vieillit...'?", null, listOf("En raison du vieillissement démographique...", "Parce que vieux les gens...", "Quand on devient vieux...", "Pour vieillir la population..."), 0, "Vieillir → le vieillissement."),
                        AssessmentQuestion("c1_u1_l3_q2", QuestionKind.FILL_BLANK, "Past participle clause: « ___ terminé sa présentation, elle a ouvert le débat. »", null, listOf("Ayant", "Étant", "Avoir", "En ayant"), 0, "Terminer takes avoir → Ayant terminé."),
                        AssessmentQuestion("c1_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal announcement:", "Sous réserve de modifications ultérieures, le calendrier est maintenu.", listOf("Subject to later changes, the schedule stands.", "The schedule has been cancelled.", "Changes are prohibited.", "Only preliminary figures exist."), 0, "Sous réserve de = subject to."),
                        AssessmentQuestion("c1_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What is the noun form of 'résoudre' (to solve)?", null, listOf("la résolution", "le résolvage", "la résoudrance", "le résolut"), 0, "Résoudre → la résolution."),
                        AssessmentQuestion("c1_u1_l3_q5", QuestionKind.FILL_BLANK, "Agreement in participle clause: « ___ arrivées en avance, elles ont visité le campus. »", null, listOf("Étant", "Ayant", "Sont", "Faisant"), 0, "Arriver uses être → Étant arrivées."),
                        AssessmentQuestion("c1_u1_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Nominalize 'Parce qu'on manque d'enseignants qualifiés':", null, listOf("Faute d'enseignants qualifiés / En raison de la pénurie d'enseignants", "Parce que le manquement profs", "Pour l'absence des enseignants avoir", "Quant à manquer d'enseignants"), 0, "Clean nominal phrase without verbose subclauses."),
                        AssessmentQuestion("c1_u1_l3_q7", QuestionKind.FILL_BLANK, "Reflexive anteriority: « ___ trompé de quai, Marc a raté sa correspondance. » (se tromper)", null, listOf("S'étant", "Ayant se", "S'ayant", "Étant se"), 0, "Reflexive past participle clause → S'étant trompé."),
                        AssessmentQuestion("c1_u1_l3_q8", QuestionKind.LISTENING_CHOICE, "Listen to the academic summary:", "Le durcissement des critères d'admission suscite une vive polémique parmi les recteurs.", listOf("Tightening admission standards is sparking heated debate among university presidents.", "Standards were relaxed last week.", "Nobody reacted to admissions rules.", "All students passed automatically."), 0, "Durcissement (from durcir = toughen) + vive polémique.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u1_l4",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 4,
                    title = "Cleft Focus & Stylistic Fronting",
                    subtitle = "Ce qui importe, c'est... • C'est à juste titre que...",
                    xpReward = 85,
                    plumeReward = 32,
                    studyCards = listOf(
                        StudyCard("Ce qui pose problème, c'est le manque de concertation.", "What poses a problem is the lack of consultation.", "/sə ki poz pʁɔ.blɛm/", "Pseudo-cleft 'Ce qui... c'est...' spotlights the subject cleanly."),
                        StudyCard("Ce dont nous avons besoin, c'est d'une vision à long terme.", "What we need is a long-term vision.", "/sə dɔ̃ nu.z‿a.vɔ̃ bə.zwɛ̃/", "Watch the 'de' mirror: besoin DE → c'est D'une vision!"),
                        StudyCard("C'est précisément sur ce point que nos avis divergent.", "It is precisely on this point that our views diverge.", "/sɛ pʁe.si.ze.mɑ̃/", "C'est [prepositional phrase] que... emphasizes an angle sharply."),
                        StudyCard("Quant à la question budgétaire, elle reste en suspens.", "As for the budget question, it remains unresolved.", "/kɑ̃.t‿a/", "Dislocation with 'Quant à + noun, elle/il...' gives crisp essay transitions."),
                        StudyCard("Encore faut-il que les moyens suivent les ambitions.", "Even so, resources still need to match ambitions.", "/ɑ̃.kɔʁ fo.til kə/", "Encore faut-il (+ que + subjunctive) = rhetorical realism check."),
                        StudyCard("Toujours est-il que le délai n'a pas été respecté.", "Be that as it may / Still, the deadline wasn't met.", "/tu.ʒuʁ.z‿ɛ.til kə/", "Toujours est-il que = nonetheless, the fact remains that."),
                        StudyCard("Nombreux sont les observateurs qui saluent cette avancée.", "Many are the observers who welcome this breakthrough.", "/nɔ̃.bʁø sɔ̃/", "Adjective fronting elevates 'Beaucoup d'observateurs' to literary C1 prose."),
                        StudyCard("Rares sont ceux qui osent contredire ce consensus.", "Rare are those who dare challenge this consensus.", "/ʁaʁ sɔ̃ sø ki/", "Matches plural subject pronoun 'ceux' with plural verb 'sont'.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l4_q1", QuestionKind.FILL_BLANK, "Echo preposition with 'ce dont': « Ce dont je me souviens, c'est ___ son calme. »", null, listOf("de", "que", "à", "sans"), 0, "Se souvenir DE → c'est DE son calme."),
                        AssessmentQuestion("c1_u1_l4_q2", QuestionKind.FILL_BLANK, "Subject cleft: « ___ me préoccupe le plus, c'est l'accès aux soins. »", null, listOf("Ce qui", "Ce que", "Ce dont", "C'est que"), 0, "Missing subject before 'me préoccupe' → Ce qui."),
                        AssessmentQuestion("c1_u1_l4_q3", QuestionKind.MULTIPLE_CHOICE, "What does « Encore faut-il que... » express in a C1 debate?", null, listOf("A cautionary condition ('Still, X must actually happen for that to work')", "Repeating a past mistake", "Unconditional praise", "Total agreement"), 0, "Encore faut-il = provided / yet it remains necessary that."),
                        AssessmentQuestion("c1_u1_l4_q4", QuestionKind.LISTENING_CHOICE, "Listen to the commentator:", "C'est à juste titre que les riverains réclament davantage de transparence.", listOf("Residents are rightly demanding greater transparency.", "Residents made an unfair claim.", "Transparency was already perfect.", "Nobody complained at the meeting."), 0, "C'est à juste titre que = rightly/justifiably."),
                        AssessmentQuestion("c1_u1_l4_q5", QuestionKind.FILL_BLANK, "Adjective fronting: « ___ sont les pays qui ont déjà adopté cette norme. »", null, listOf("Rares", "Beaucoup", "Peu", "Très"), 0, "Rares sont + plural noun + qui = Few/Rare are the..."),
                        AssessmentQuestion("c1_u1_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Translate « Toujours est-il que... »:", null, listOf("Still / Be that as it may, the fact remains that...", "Always and forever...", "Every day he goes...", "As long as possible..."), 0, "Inverted concessive discourse marker."),
                        AssessmentQuestion("c1_u1_l4_q7", QuestionKind.FILL_BLANK, "Choose the right pronoun: « Ce ___ je m'oppose, c'est à cette précipitation. » (s'opposer À)", null, listOf("à quoi", "dont", "que", "où"), 0, "S'opposer À → Ce à quoi je m'oppose, c'est à..."),
                        AssessmentQuestion("c1_u1_l4_q8", QuestionKind.LISTENING_CHOICE, "Listen to the priority focus:", "Ce que nous préconisons avant tout, c'est une évaluation indépendante du dispositif.", listOf("What we recommend above all is an independent review of the scheme.", "We oppose any evaluation.", "The review finished yesterday.", "Everything works without checks."), 0, "Préconiser = advocate/recommend; ce que = direct object.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u1_l5",
                    unitId = "c1_u1",
                    cefr = CefrLevel.C1,
                    orderInUnit = 5,
                    title = "Ne Explétif & Refined Negation",
                    subtitle = "De peur qu'il ne..., ne... guère, nullement",
                    xpReward = 85,
                    plumeReward = 32,
                    studyCards = listOf(
                        StudyCard("Agissons avant qu'il ne soit trop tard.", "Let's act before it is too late.", "/a.vɑ̃ kil nə swa/", "Optional formal 'ne explétif' after avant que, à moins que—NOT a negative!"),
                        StudyCard("Il craint que la situation ne s'aggrave.", "He fears the situation may worsen.", "/kʁɛ̃ kə... nə sa.ɡʁav/", "Verbs of fear (craindre, redouter, avoir peur) take formal 'ne' for an affirmative fear!"),
                        StudyCard("Cette explication n'est guère convaincante.", "This explanation is scarcely/hardly convincing.", "/nɛ ɡɛʁ/", "Ne... guère = hardly/barely (elevated register replacing 'presque pas')."),
                        StudyCard("Nous ne contestons nullement la légitimité du projet.", "We in no way dispute the project's legitimacy.", "/ny.lə.mɑ̃/", "Ne... nullement / aucunement = not at all (emphatic academic denial)."),
                        StudyCard("La réforme est plus complexe qu'on ne le pense.", "The reform is more complex than people think.", "/kɔ̃ nə lə pɑ̃s/", "Comparative inequality (plus/moins/autrement + que) triggers optional 'ne explétif'."),
                        StudyCard("Je doute fort qu'il puisse éviter un tel écueil.", "I strongly doubt he can avoid such a pitfall.", "/dut fɔʁ kil pɥis/", "Notice affirmative 'douter que' has NO ne explétif unless negated ('je ne doute pas qu'il ne...')."),
                        StudyCard("Nul n'est censé ignorer la loi.", "No one is supposed to be ignorant of the law.", "/nyl nɛ sɑ̃.se/", "Nul ne (pronoun, singular) = nobody/no one in legal/academic French."),
                        StudyCard("Elle a répondu sans hésitation aucune.", "She answered without any hesitation whatsoever.", "/sɑ̃.z‿e.zi.ta.sjɔ̃ o.kyn/", "Placing 'aucun(e)' AFTER a noun adds crisp literary emphasis!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l5_q1", QuestionKind.MULTIPLE_CHOICE, "Does 'ne' in « J'ai peur qu'il ne parte » mean 'I fear he will NOT leave'?", null, listOf("No! It is a formal non-negative 'ne explétif' ('I fear he will leave')", "Yes, it makes the clause negative", "It turns the verb into past tense", "It is a typo"), 0, "Real negation inside fear clauses requires 'ne ... pas': J'ai peur qu'il ne vienne pas."),
                        AssessmentQuestion("c1_u1_l5_q2", QuestionKind.FILL_BLANK, "Elevated 'hardly/scarcely': « Ces chiffres ne laissent ___ d'espoir. »", null, listOf("guère", "jamais", "rien", "nullement"), 0, "Ne... guère = hardly/scarcely."),
                        AssessmentQuestion("c1_u1_l5_q3", QuestionKind.FILL_BLANK, "Emphatic 'in no way': « Ce retard ne remet ___ en cause notre partenariat. »", null, listOf("nullement", "guère", "que", "plus"), 0, "Ne... nullement = in no way / not in the slightest."),
                        AssessmentQuestion("c1_u1_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the cautionary advice:", "Vérifiez les clauses avant que vous ne signiez le bail définitif.", listOf("Check the clauses before you sign the final lease.", "Don't sign any lease at all.", "Wait until after signing to check.", "The lease was already voided."), 0, "Avant que + ne explétif = before you sign (affirmative!)."),
                        AssessmentQuestion("c1_u1_l5_q5", QuestionKind.MULTIPLE_CHOICE, "How do you say 'I'm afraid he WON'T arrive on time' accurately in formal French?", null, listOf("Je crains qu'il n'arrive pas à l'heure.", "Je crains qu'il n'arrive à l'heure.", "Je crains qu'il arrive nullement.", "Je crains s'il vient pas."), 0, "Actual negation requires pas (qu'il n'arrive pas)."),
                        AssessmentQuestion("c1_u1_l5_q6", QuestionKind.FILL_BLANK, "Literary negative pronoun: « ___ n'est à l'abri d'une erreur d'appréciation. »", null, listOf("Nul", "Aucun", "Pas un seul", "Rien"), 0, "Nul n'est à l'abri de = no one is immune to."),
                        AssessmentQuestion("c1_u1_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the comparison:", "La mise en œuvre s'est révélée bien plus délicate que nous ne l'avions anticipé.", listOf("Implementation turned out far trickier than we had anticipated.", "Implementation went faster than expected.", "We anticipated every single snag.", "Nobody attempted implementation."), 0, "Plus délicate que nous ne l'avions anticipé (comparative ne explétif)."),
                        AssessmentQuestion("c1_u1_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Spot the true post-noun emphatic negation:", null, listOf("Sans aucune trace / Sans trace aucune", "Sans ne pas trace", "Avec nullement trace", "Guère sans trace"), 0, "'Sans [noun] aucun(e)' adds refined emphasis.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « ___ ce bilan soit mitigé, les perspectives restent prometteuses. »", null, listOf("Quoique", "Quoi que", "Or", "Loin de"), 0, "Quoique (one word) + subjunctive = although."),
                AssessmentQuestion("c1_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which idiomatic expression means 'to speak candidly and directly'?", null, listOf("Appeler un chat un chat", "Ménager la chèvre et le chou", "Couper la poire en deux", "Tomber dans les pommes"), 0, "Appeler un chat un chat = call a spade a spade."),
                AssessmentQuestion("c1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 statement:", "Loin d'être anodin, ce choix engage l'avenir de l'institution.", listOf("Far from being trivial, this choice shapes the institution's future.", "Although it is trivial, nobody cares.", "Because it was easy, we agreed.", "Unless it changes, we will leave."), 0, "Anodin = trivial/harmless; loin d'être = far from being."),
                AssessmentQuestion("c1_u1_rev_4", QuestionKind.FILL_BLANK, "Complete: « ___ qu'il en soit, nous maintenons notre engagement. »", null, listOf("Quoi", "Quoique", "Quel", "Quand"), 0, "Fixed C1 expression: Quoi qu'il en soit."),
                AssessmentQuestion("c1_u1_rev_5", QuestionKind.FILL_BLANK, "Cleft emphasis: « Ce ___ nous manquons cruellement, c'est de visibilité. »", null, listOf("dont", "que", "qui", "où"), 0, "Manquer DE quelque chose → Ce dont nous manquons."),
                AssessmentQuestion("c1_u1_rev_6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « ne... guère »:", null, listOf("Hardly / scarcely", "Frequently", "Never again", "Not only"), 0, "Ne... guère = hardly/barely."),
                AssessmentQuestion("c1_u1_rev_7", QuestionKind.FILL_BLANK, "Participle clause: « ___ obtenu l'unanimité, la motion fut adoptée. »", null, listOf("Ayant", "Étant", "Avoir", "S'étant"), 0, "Obtenir takes avoir → Ayant obtenu."),
                AssessmentQuestion("c1_u1_rev_8", QuestionKind.MULTIPLE_CHOICE, "Choose the accurate conditional concession:", null, listOf("Quand bien même ils refuseraient, nous agirions.", "Quand bien même ils refusent, nous agissons.", "Quoique ils refuseraient, nous agissons.", "Malgré qu'ils refuseraient."), 0, "Quand bien même requires the conditional.")
            )
        ),
        CurriculumUnit(
            id = "c1_u2",
            cefr = CefrLevel.C1,
            orderInLevel = 2,
            title = "Unit 20 • Diplomatic Nuance & Literary Syntax (NCLC 10)",
            description = "Master subjunctive past, precision lexicon, passé simple recognition & stylistic inversion.",
            trophyTitle = "Sovereign C1 Certification Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "c1_u2_l1",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 1,
                    title = "Diplomatic Disagreeing & Subjunctive Past",
                    subtitle = "Bien qu'il ait échoué, sans pour autant...",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Je doute qu'ils aient mesuré l'ampleur du problème.", "I doubt they have gauged the scale of the problem.", "/kil.z‿ɛ mə.zy.ʁe/", "Subjunctive past = present subjunctive of avoir/être + past participle!"),
                        StudyCard("Cette approche séduit, sans pour autant convaincre les experts.", "This approach appeals, without thereby convincing experts.", "/sɑ̃ puʁ o.tɑ̃/", "Sans pour autant + infinitive nuances criticism gracefully."),
                        StudyCard("Souscrire à une telle hypothèse reviendrait à nier les faits.", "Endorsing such a hypothesis would amount to denying facts.", "/ʁə.vjɛ̃.dʁɛ a/", "Revenir à + infinitive = amount to / be tantamount to."),
                        StudyCard("Loin de moi l'idée de minimiser vos efforts ; il n'en reste pas moins que...", "Far be it from me to downplay your efforts; the fact remains that...", "/il nɑ̃ ʁɛst pa mwɛ̃/", "Respectful opening before delivering a firm counter-argument."),
                        StudyCard("Il est regrettable qu'aucune concertation n'ait été menée.", "It is regrettable that no consultation was conducted.", "/nɛ.t‿e.te mə.ne/", "Passive subjunctive past: ait été + past participle!"),
                        StudyCard("Avec tout le respect que je vous dois, permettez-moi d'en douter.", "With all due respect, allow me to doubt that.", "/pɛʁ.mɛ.te mwa dɑ̃ du.te/", "Polite diplomatic dissent formula for oral panels."),
                        StudyCard("Bien qu'elle se soit investie pleinement, le résultat déçoit.", "Although she invested herself fully, the outcome disappoints.", "/kɛl sə swa.t‿ɛ̃.vɛs.ti/", "Reflexive subjunctive past uses être + agrees: se soit investie."),
                        StudyCard("Force est d'admettre que l'équilibre reste précaire.", "One must admit the balance remains precarious.", "/fɔʁs ɛ dad.mɛtʁ/", "Diplomatic framing that avoids personal attacks.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l1_q1", QuestionKind.FILL_BLANK, "Subjunctive past: « Bien qu'elle ___ partie tôt, elle a manqué le vol. »", null, listOf("soit", "est", "ait", "était"), 0, "Partir uses être → subjunctive past: qu'elle soit partie."),
                        AssessmentQuestion("c1_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Meaning of « sans pour autant négliger »:", null, listOf("Without thereby neglecting", "In order to completely neglect", "Instead of choosing", "Because of neglecting"), 0, "Sans pour autant = without for all that."),
                        AssessmentQuestion("c1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the diplomat's critique:", "Loin de moi l'idée de minimiser vos efforts ; il n'en reste pas moins que des ajustements s'imposent.", listOf("Not wishing to minimize efforts, yet adjustments are still necessary.", "Your efforts were pointless.", "No adjustments are needed.", "We should restart from scratch."), 0, "Il n'en reste pas moins que = the fact remains that."),
                        AssessmentQuestion("c1_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Translate « l'ampleur »:", null, listOf("Scale / magnitude / extent", "Salary", "Obstacle", "Detail"), 0, "L'ampleur d'un phénomène = magnitude/scale."),
                        AssessmentQuestion("c1_u2_l1_q5", QuestionKind.FILL_BLANK, "Passive subjunctive past: « Je déplore que ces avertissements ___ ignorés. »", null, listOf("aient été", "ont été", "soient été", "avaient été"), 0, "Être takes avoir → qu'ils aient été ignorés."),
                        AssessmentQuestion("c1_u2_l1_q6", QuestionKind.MULTIPLE_CHOICE, "What does « Cela reviendrait à fermer les yeux » mean?", null, listOf("That would amount to turning a blind eye", "That would reopen the case", "That would double costs", "That would solve it immediately"), 0, "Revenir à = amount to."),
                        AssessmentQuestion("c1_u2_l1_q7", QuestionKind.FILL_BLANK, "Reflexive subjunctive past: « Quoiqu'ils ___ excusés, la tension persiste. » (s'excuser)", null, listOf("se soient", "se sont", "s'aient", "se seraient"), 0, "Se soient excusés."),
                        AssessmentQuestion("c1_u2_l1_q8", QuestionKind.LISTENING_CHOICE, "Listen to the disagreement:", "Votre proposition est stimulante ; cela dit, elle soulève d'importantes réserves juridiques.", listOf("Your proposal is stimulating; that said, it raises major legal concerns.", "I accept every legal detail enthusiastically.", "The proposal has no legal basis or value.", "We need to fire the legal team."), 0, "Cela dit, elle soulève des réserves = polite academic counter.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u2_l2",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Precision Lexicon & Verbal Traps",
                    subtitle = "Pallier un manque, prôner, effets pervers, obérer",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Il faut pallier ce manque de financement.", "We must make up for / remedy this lack of funding.", "/pa.lje sə mɑ̃k/", "Exam trap: 'pallier' takes a DIRECT object—never 'pallier à'!"),
                        StudyCard("Le rapport prône une refonte complète du système.", "The report advocates a complete overhaul of the system.", "/pʁon yn ʁə.fɔ̃t/", "Prôner = advocate/champion; une refonte = comprehensive overhaul."),
                        StudyCard("Ce dispositif comporte des effets pervers insoupçonnés.", "This scheme entails unforeseen unintended consequences.", "/e.fɛ pɛʁ.vɛʁ/", "Effet pervers = counterproductive side effect."),
                        StudyCard("Une dette excessive risque d'obérer l'avenir des jeunes.", "Excessive debt risks mortgaging/burdening youth's future.", "/ɔ.be.ʁe/", "Obérer = weigh down heavily / jeopardize financially."),
                        StudyCard("Cette découverte corrobore les hypothèses initiales.", "This discovery corroborates initial hypotheses.", "/kɔ.ʁɔ.bɔʁ/", "Corroborer vs infirmer (refute/disprove) — strong academic pair."),
                        StudyCard("Il convient d'endiguer la fuite des cerveaux.", "We must stem the brain drain.", "/ɑ̃.di.ɡe/", "Endiguer = stem/contain (a flood, crisis, epidemic)."),
                        StudyCard("Ne pas confondre : à l'instar de (just like) vs au détriment de (at the expense of).", "Just like X vs At the expense of X.", "/a lɛ̃s.taʁ də/", "High-frequency C1 prepositional locutions!"),
                        StudyCard("Ce compromis est de nature à apaiser les tensions.", "This compromise is likely to / serves to ease tensions.", "/də na.tyʁ a/", "Être de nature à + infinitive = be apt to / likely to.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l2_q1", QuestionKind.MULTIPLE_CHOICE, "Which construction with 'pallier' is strictly accurate in C1 exams?", null, listOf("Pallier une difficulté", "Pallier à une difficulté", "Pallier de une difficulté", "Pallier sur une difficulté"), 0, "Pallier is directly transitive (no preposition à!)."),
                        AssessmentQuestion("c1_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « prôner » mean?", null, listOf("To advocate / champion", "To forbid", "To postpone", "To criticize harshly"), 0, "Prôner une réforme = advocate a reform."),
                        AssessmentQuestion("c1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the policy insight:", "Une régulation excessive risque d'engendrer des effets pervers sur l'emploi.", listOf("Excessive regulation risks causing counterproductive side effects on jobs.", "Regulation always boosts employment.", "Jobs are unaffected by rules.", "The policy was repealed."), 0, "Engendrer = generate; effets pervers = unintended negative consequences."),
                        AssessmentQuestion("c1_u2_l2_q4", QuestionKind.FILL_BLANK, "Complete: « Une ___ complète de la formation est envisagée. » (overhaul)", null, listOf("refonte", "pénurie", "grève", "fuite"), 0, "Une refonte = deep overhaul/redesign."),
                        AssessmentQuestion("c1_u2_l2_q5", QuestionKind.FILL_BLANK, "Contrast prepositions: « Ce succès s'est fait au ___ de la cohésion sociale. » (at the expense of)", null, listOf("détriment", "instar", "grès", "égard"), 0, "Au détriment de = to the detriment of."),
                        AssessmentQuestion("c1_u2_l2_q6", QuestionKind.MULTIPLE_CHOICE, "What is the antonym of « corroborer une thèse »?", null, listOf("Infirmer une thèse", "Appuyer une thèse", "Souligner une thèse", "Prôner une thèse"), 0, "Corroborer = confirm; infirmer = disprove/refute."),
                        AssessmentQuestion("c1_u2_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the comparative opening:", "À l'instar de plusieurs métropoles européennes, Lyon investit dans le rail de nuit.", listOf("Like several European metropolises, Lyon is investing in night rail.", "Unlike European cities, Lyon rejects trains.", "Lyon banned rail investment.", "Only buses operate at night."), 0, "À l'instar de = just like / following the example of."),
                        AssessmentQuestion("c1_u2_l2_q8", QuestionKind.FILL_BLANK, "Complete: « De telles économies ne sont pas de ___ à stimuler l'emploi. »", null, listOf("nature", "façon", "sorte", "cause"), 0, "Être de nature à + inf = be likely/liable to.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u2_l3",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 3,
                    title = "C1 / NCLC 10+ Oral & Reading Capstone",
                    subtitle = "Synthesize nuance under TEF/TCF exam pressure",
                    xpReward = 100,
                    plumeReward = 40,
                    studyCards = listOf(
                        StudyCard("À bien des égards, ce phénomène dépasse le cadre économique.", "In many respects, this trend goes beyond economics.", "/a bjɛ̃ de.z‿e.ɡaʁ/", "Elevate openings with 'À bien des égards' (in many respects)."),
                        StudyCard("Autant l'outil est prometteur, autant son encadrement reste lacunaire.", "As promising as the tool is, its oversight remains patchy.", "/o.tɑ̃... o.tɑ̃/", "Autant ... autant ... pairs sharp symmetry with analytical balance."),
                        StudyCard("Viser 546+ au TEF ou 550+ au TCF consacre le niveau C1 (NCLC 10).", "Reaching 546+ TEF or 550+ TCF certifies C1 (NCLC 10).", "/vi.ze/", "Calibrate your stamina for 60–90 minute exam sessions."),
                        StudyCard("Il y a lieu de s'interroger sur la pertinence de ce modèle.", "There is reason to question the relevance of this model.", "/il j‿a ljø də/", "Il y a lieu de = there is cause/reason to (very formal)."),
                        StudyCard("Gardons-nous de céder à tout angélisme ou catastrophisme.", "Let's avoid succumbing to naive optimism or doom-mongering.", "/ɑ̃.ʒe.lism/", "Balanced C1 framing rejects simplistic extremes."),
                        StudyCard("En dernier ressort, l'arbitrage relève des pouvoirs publics.", "Ultimately / As a last resort, the decision rests with public authorities.", "/ɑ̃ dɛʁ.nje ʁə.sɔʁ/", "En dernier ressort / en ultime analyse = in the final analysis."),
                        StudyCard("Cet argument vaut autant pour l'individu que pour la collectivité.", "This point holds true as much for individuals as for society.", "/vo.t‿o.tɑ̃/", "Valoir pour = hold true/apply for."),
                        StudyCard("La problématique s'articule autour de trois axes complémentaires.", "The central issue revolves around three complementary pillars.", "/saʁ.ti.kyl/", "Classic DALF C1 exposé thesis roadmap.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l3_q1", QuestionKind.FILL_BLANK, "Symmetric C1 contrast: « ___ cette avancée fascine, ___ elle interroge sur l'éthique. »", null, listOf("Autant / autant", "Si / si", "Comme / comme", "Plus / moins"), 0, "Autant ..., autant ... expresses balanced contrast."),
                        AssessmentQuestion("c1_u2_l3_q2", QuestionKind.MULTIPLE_CHOICE, "What does « à bien des égards » mean?", null, listOf("In many respects", "At all costs", "Without hesitation", "Despite everything"), 0, "À bien des égards = in many respects."),
                        AssessmentQuestion("c1_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 oral capstone:", "S'il convient de saluer cette initiative, gardons-nous toutefois de tout angélisme.", listOf("While welcoming this initiative, let us avoid naive optimism.", "This initiative solved everything perfectly.", "Nobody supports the initiative.", "We must reject the proposal."), 0, "Se garder de tout angélisme = avoid naive optimism."),
                        AssessmentQuestion("c1_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "On the TCF / TEF 699-point scale, CEFR C1 generally begins around:", null, listOf("500–546+ / 699", "200–299 / 699", "300–399 / 699", "100–199 / 699"), 0, "B1 ≈ 300–399, B2 ≈ 400–499, C1 ≈ 500–599, C2 ≈ 600–699."),
                        AssessmentQuestion("c1_u2_l3_q5", QuestionKind.FILL_BLANK, "Complete the formal transition: « Il y a ___ de distinguer cause directe et facteur aggravant. »", null, listOf("lieu", "place", "raison", "sorte"), 0, "Il y a lieu de + inf = there is reason to."),
                        AssessmentQuestion("c1_u2_l3_q6", QuestionKind.MULTIPLE_CHOICE, "What does « lacunaire » mean?", null, listOf("Incomplete / patchy / having gaps", "Flawless", "Luxury", "Rapid"), 0, "From une lacune (a gap/deficiency)."),
                        AssessmentQuestion("c1_u2_l3_q7", QuestionKind.FILL_BLANK, "Oral exposé roadmap: « Mon propos s'___ autour de deux axes principaux. »", null, listOf("articulera", "parlera", "mettra", "finira"), 0, "S'articuler autour de = be structured around."),
                        AssessmentQuestion("c1_u2_l3_q8", QuestionKind.LISTENING_CHOICE, "Listen to the concluding judgment:", "En dernier ressort, c'est la volonté politique qui déterminera l'issue de cette réforme.", listOf("Ultimately, political will will determine the reform's outcome.", "Reform requires zero political decisions.", "Nobody voted on the policy.", "The outcome is already forgotten."), 0, "En dernier ressort = ultimately / in the final analysis.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u2_l4",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 4,
                    title = "Passé Simple & Literary Concordance",
                    subtitle = "Recognizing literary past tenses in journalism & novels",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Elle entra, observa la salle, puis prit la parole.", "She entered, scanned the room, then spoke up.", "/ɑ̃.tʁa... pʁi/", "Passé simple replaces passé composé in literature, history, and formal press profiles (-a, -it, -ut, -int)."),
                        StudyCard("Ils furent surpris par l'ampleur de l'accueil.", "They were surprised by the warmth of the welcome.", "/il fyʁ syʁ.pʁi/", "Être passé simple: je fus, il fut, nous fûmes, ils furent."),
                        StudyCard("Nous eûmes la chance d'assister à ce discours.", "We had the good fortune to witness this speech.", "/nu.z‿ym/", "Avoir passé simple: j'eus, il eut, nous eûmes, ils eurent."),
                        StudyCard("L'écrivaine fit paraître son premier roman en 1998.", "The author published her first novel in 1998.", "/fi pa.ʁɛtʁ/", "Faire: il fit, ils firent; Venir: il vint, ils vinrent."),
                        StudyCard("Il fallut trois décennies pour achever le pont.", "It took three decades to complete the bridge.", "/il fa.ly/", "Falloir → il fallut; Pouvoir → il put; Savoir → il sut."),
                        StudyCard("Lorsque le rideau fut tombé, le public applaudit.", "Once the curtain had fallen, the audience applauded.", "/fy tɔ̃.be/", "Passé antérieur (fut/eut + participle) shows instant completion just before a passé simple!"),
                        StudyCard("Le traité vécut une crise sans précédent.", "The treaty went through an unprecedented crisis.", "/ve.ky/", "Vivre → il vécut; Voir → il vit; Naître → il naquit."),
                        StudyCard("Aujourd'hui encore, son œuvre demeure vivante.", "Even today, his/her work remains alive.", "/də.mœʁ vi.vɑ̃t/", "Know how to decode passé simple rapidly in DALF C1 / TCF reading passages!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Identify the passé simple of 'être' (3rd person plural):", null, listOf("ils furent", "ils eurent", "ils firent", "ils étaient"), 0, "Être: il fut / ils furent."),
                        AssessmentQuestion("c1_u2_l4_q2", QuestionKind.FILL_BLANK, "Identify the verb in « Le célèbre architecte ___ ce musée en 1977. » (faire/concevoir → faire)", null, listOf("fit", "fut", "eut", "vint"), 0, "Faire → il fit; être → il fut; avoir → il eut."),
                        AssessmentQuestion("c1_u2_l4_q3", QuestionKind.MULTIPLE_CHOICE, "Which infinitive produced « ils vinrent »?", null, listOf("venir", "voir", "vivre", "vouloir"), 0, "Venir/tenir take nasal stems: vint / vinrent."),
                        AssessmentQuestion("c1_u2_l4_q4", QuestionKind.LISTENING_CHOICE, "Listen to the historical biography:", "À peine eut-il achevé ses études qu'il publia un essai retentissant.", listOf("Scarcely had he finished his studies when he published a landmark essay.", "He never finished university.", "His essay went completely unnoticed.", "He retired before studying."), 0, "À peine eut-il + participle (passé antérieur) = scarcely had he."),
                        AssessmentQuestion("c1_u2_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Distinguish « il vit » (from voir) vs « il vécut »:", null, listOf("vit = saw (voir); vécut = lived (vivre)", "vit = lived; vécut = saw", "Both come from venir", "vécut is conditional"), 0, "Voir → vit; Vivre → vécut."),
                        AssessmentQuestion("c1_u2_l4_q6", QuestionKind.FILL_BLANK, "Complete the literary line: « Dès que l'orage ___ passé, nous reprîmes la route. » (passé antérieur)", null, listOf("fut", "eut", "est", "ait"), 0, "Passer/être → Dès que l'orage fut passé."),
                        AssessmentQuestion("c1_u2_l4_q7", QuestionKind.MULTIPLE_CHOICE, "Which verb does « ils eurent » belong to?", null, listOf("avoir", "être", "aller", "savoir"), 0, "Avoir passé simple: j'eus, il eut, ils eurent."),
                        AssessmentQuestion("c1_u2_l4_q8", QuestionKind.LISTENING_CHOICE, "Listen to the literary excerpt:", "Nul ne sut jamais comment le manuscrit disparut des archives.", listOf("No one ever learned how the manuscript vanished from the archives.", "Everyone knew who moved the manuscript.", "The manuscript was sold at auction.", "Archives published the text online."), 0, "Sut (savoir) + disparut (disparaître).")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u2_l5",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 5,
                    title = "Stylistic Inversion & Emphasis",
                    subtitle = "Ainsi, peut-être, à peine, encore convient-il...",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Peut-être conviendrait-il de revoir ce barème.", "Perhaps it would be advisable to review this scale.", "/pø.tɛtʁ kɔ̃.vjɛ̃.dʁɛ.til/", "Opening with peut-être, aussi, sans doute, encore triggers formal verb-pronoun inversion!"),
                        StudyCard("Aussi avons-nous décidé d'ajourner le vote.", "Therefore / Consequently, we decided to adjourn the vote.", "/o.si a.vɔ̃ nu/", "At sentence start + inversion, 'Aussi' means 'therefore/accordingly' (NOT 'also'!)."),
                        StudyCard("À peine le décret fut-il publié que le débat éclata.", "Scarcely was the decree published when debate erupted.", "/a pɛn lə de.kʁɛ fy.til/", "Complex inversion inserts a backup pronoun (-il/-elle) after the noun subject!"),
                        StudyCard("Ainsi s'achève une décennie de transformations.", "Thus ends a decade of transformations.", "/ɛ̃.si sa.ʃɛv/", "Intransitive verbs easily invert directly after ainsi, là, ici."),
                        StudyCard("Du moins pouvons-nous espérer une amélioration.", "At least we can hope for an improvement.", "/dy mwɛ̃ pu.vɔ̃ nu/", "Du moins / tout au moins at clause head invites formal inversion."),
                        StudyCard("Encore eût-il fallu nous prévenir à temps !", "Even so, they would have had to warn us in time!", "/ɑ̃.kɔʁ y.til fa.ly/", "Pluperfect subjunctive literary conditional (= Encore aurait-il fallu)."),
                        StudyCard("Sans doute est-il préférable d'attendre les résultats.", "No doubt it is preferable to await the results.", "/sɑ̃ dut ɛ.til/", "Note: 'sans doute' in French usually means 'probably/presumably', not 'undoubtedly'!"),
                        StudyCard("Toujours est-il que ces efforts portent leurs fruits.", "Be that as it may, these efforts are bearing fruit.", "/pɔʁt lœʁ fʁɥi/", "Porter ses fruits = bear fruit / pay off.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l5_q1", QuestionKind.MULTIPLE_CHOICE, "What does « Aussi » mean when placed at the start of a sentence WITH inversion (« Aussi devons-nous agir »)?", null, listOf("Therefore / Consequently", "Also / Too", "Even though", "As soon as"), 0, "Sentence-initial Aussi + inversion = therefore!"),
                        AssessmentQuestion("c1_u2_l5_q2", QuestionKind.FILL_BLANK, "Complex inversion: « Peut-être la direction ___ réviser sa copie. » (devoir)", null, listOf("devrait-elle", "devrait", "elle devrait", "doit-il"), 0, "Keep noun subject before verb and echo with -elle: la direction devrait-elle."),
                        AssessmentQuestion("c1_u2_l5_q3", QuestionKind.FILL_BLANK, "Time inversion: « À ___ la réforme annoncée fut-elle appliquée que les résultats parurent. »", null, listOf("peine", "moins", "cause", "défaut"), 0, "À peine ... que = scarcely ... when."),
                        AssessmentQuestion("c1_u2_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the formal essay transition:", "Aussi convient-il d'examiner avec rigueur l'ensemble des pistes proposées.", listOf("Therefore, it is appropriate to rigorously examine all proposed avenues.", "Also, let's skip all proposals.", "However, nothing was proposed.", "Rarely do examiners check drafts."), 0, "Aussi convient-il de = therefore it is fitting to."),
                        AssessmentQuestion("c1_u2_l5_q5", QuestionKind.MULTIPLE_CHOICE, "Precision trap: what does « sans doute » usually mean in modern French?", null, listOf("Probably / Presumably (less than 100% certain)", "Without any doubt whatsoever (100% certainty)", "Never", "Doubtfully"), 0, "For 100% certainty, French uses 'sans aucun doute / indubitablement'."),
                        AssessmentQuestion("c1_u2_l5_q6", QuestionKind.FILL_BLANK, "Elegantly inverted ending: « Ainsi ___ notre analyse comparative. » (se conclure)", null, listOf("se conclut", "conclut-elle se", "se conclut-il", "est conclue"), 0, "Simple inversion after ainsi with noun subject: Ainsi se conclut notre analyse."),
                        AssessmentQuestion("c1_u2_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the literary exclamation:", "Encore aurait-il fallu que les signataires lisent l'annexe avant le vote !", listOf("Even then, signatories should have read the appendix before voting!", "Signatories read every page carefully.", "No appendix existed.", "The vote was unanimous."), 0, "Encore aurait-il fallu que = yet they ought to have..."),
                        AssessmentQuestion("c1_u2_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Which sentence demonstrates correct C1 inversion after 'Peut-être'?", null, listOf("Peut-être aurons-nous l'occasion d'en débattre.", "Peut-être nous aurons l'occasion.", "Peut-être que aurons-nous l'occasion.", "Peut-être aurons nous-mêmes."), 0, "No 'que' when inverting directly after peut-être!")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u2_rev_1", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free academic phrasing:", null, listOf("Ce programme vise à pallier les inégalités territoriales.", "Ce programme vise à pallier aux inégalités territoriales.", "Ce programme vise pallier des inégalités.", "Ce programme pallie contre les inégalités."), 0, "Pallier takes a direct object without à."),
                AssessmentQuestion("c1_u2_rev_2", QuestionKind.FILL_BLANK, "Subjunctive past: « Je suis ravi qu'ils ___ obtenu leur certification ! »", null, listOf("aient", "ont", "soient", "auront"), 0, "Obtenir takes avoir → subjunctive past qu'ils aient obtenu."),
                AssessmentQuestion("c1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 critique:", "Autant la démarche est louable, autant les moyens alloués demeurent insuffisants.", listOf("While the approach is praiseworthy, the allocated resources remain insufficient.", "Both approach and budget are flawless.", "Neither the goal nor funding matters.", "The budget was doubled."), 0, "Autant..., autant... balances praise and critique."),
                AssessmentQuestion("c1_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « À ___ des égards, la maîtrise du français ouvre un horizon mondial. »", null, listOf("bien", "bon", "beaucoup", "peu"), 0, "Fixed idiom: À bien des égards."),
                AssessmentQuestion("c1_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "Meaning of initial « Aussi » in « Aussi avons-nous retenu cette option »:", null, listOf("Therefore / Accordingly", "Also / As well", "Unless", "However"), 0, "Initial Aussi + inversion = therefore."),
                AssessmentQuestion("c1_u2_rev_6", QuestionKind.FILL_BLANK, "Recognize passé simple of 'vivre': « Le poète ___ ses dernières années en Bretagne. »", null, listOf("vécut", "vit", "vint", "fut"), 0, "Vivre → il vécut."),
                AssessmentQuestion("c1_u2_rev_7", QuestionKind.MULTIPLE_CHOICE, "Correct meaning of « sans doute » vs « sans aucun doute »:", null, listOf("sans doute = probably; sans aucun doute = undoubtedly", "Both mean 100% certain", "sans doute = maybe never", "Both are negative"), 0, "Nuance cruciale for C1 listening/reading."),
                AssessmentQuestion("c1_u2_rev_8", QuestionKind.FILL_BLANK, "Formal contrast: « Il agit ___ l'intérêt général. » (at the expense of)", null, listOf("au détriment de", "à l'instar de", "sous réserve de", "à bien des égards"), 0, "Au détriment de = at the expense of.")
            )
        )
    )
}
