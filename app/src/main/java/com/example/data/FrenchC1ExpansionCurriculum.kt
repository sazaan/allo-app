package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchC1ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c1_u3",
            cefr = CefrLevel.C1,
            orderInLevel = 3,
            title = "Unit 21 • DALF C1 Domains: Law, Macro & Arts (NCLC 10)",
            description = "Build C1 specialization across law/citizenship, macroeconomics, cultural criticism & document synthesis.",
            trophyTitle = "Institut de France C1 Medal",
            lessons = listOf(
                CurriculumLesson(
                    id = "c1_u3_l1",
                    unitId = "c1_u3",
                    cefr = CefrLevel.C1,
                    orderInUnit = 1,
                    title = "Law, Institutions & Civic Ethics",
                    subtitle = "État de droit, jurisprudence, citoyenneté, décret",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("L'État de droit garantit la séparation des pouvoirs.", "The rule of law guarantees the separation of powers.", "/le.ta də dʁwa/", "L'État de droit = rule of law (capital É for the State!)."),
                        StudyCard("Ce projet de loi a été promulgué après examen du Conseil.", "This bill was enacted after review by the Council.", "/pʁɔ.myl.ɡe/", "Un projet de loi (government bill) vs une proposition de loi (MP bill)."),
                        StudyCard("Cette décision fait désormais jurisprudence.", "This ruling now sets a legal precedent.", "/ʒy.ʁis.pʁy.dɑ̃s/", "Faire jurisprudence = establish precedent."),
                        StudyCard("La liberté d'expression s'exerce dans le respect d'autrui.", "Freedom of speech operates with respect for others.", "/o.tʁɥi/", "Autrui = others (formal pronoun used only after prepositions or as direct object)."),
                        StudyCard("Le médiateur veille à la conciliation des droits.", "The ombudsman oversees reconciliation of rights.", "/kɔ̃.si.lja.sjɔ̃/", "Also: un recours (appeal), un arrêté (municipal/prefectural order)."),
                        StudyCard("Cette clause porte atteinte à la vie privée des salariés.", "This clause infringes upon employees' privacy.", "/pɔʁt a.tɛ̃t a/", "Porter atteinte à = infringe upon / harm."),
                        StudyCard("L'intérêt général prime sur les intérêts particuliers.", "The public interest takes precedence over private interests.", "/pʁim syʁ/", "Primer sur = take priority over."),
                        StudyCard("Une consultation citoyenne permet de légitimer la décision.", "A citizen consultation helps legitimize the decision.", "/le.ʒi.ti.me/", "Légitimer, concertation, référendum = core French civic debate words.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u3_l1_q1", QuestionKind.MULTIPLE_CHOICE, "What does « L'État de droit » translate to?", null, listOf("The rule of law", "Right-wing politics", "Human rights tax", "State property"), 0, "État de droit = system governed by law."),
                        AssessmentQuestion("c1_u3_l1_q2", QuestionKind.FILL_BLANK, "Legal precedent: « L'arrêt de la cour fait désormais ___ dans tout le pays. »", null, listOf("jurisprudence", "pénurie", "refonte", "grève"), 0, "Faire jurisprudence = set legal precedent."),
                        AssessmentQuestion("c1_u3_l1_q3", QuestionKind.MULTIPLE_CHOICE, "What does « porter atteinte à » mean?", null, listOf("To infringe upon / harm", "To protect closely", "To draft a law", "To appeal calmly"), 0, "Porter atteinte aux libertés = infringe upon liberties."),
                        AssessmentQuestion("c1_u3_l1_q4", QuestionKind.LISTENING_CHOICE, "Listen to the constitutional commentary:", "Dans une démocratie exigeante, l'intérêt général doit primer sur toute logique partisane.", listOf("In a demanding democracy, the public interest must outweigh partisan motives.", "Partisan interests supersede laws.", "Democracy ignores public debate.", "Citizens cannot vote on bills."), 0, "Primer sur = take precedence over."),
                        AssessmentQuestion("c1_u3_l1_q5", QuestionKind.FILL_BLANK, "Formal pronoun 'others': « Nul n'est censé nuire à ___. »", null, listOf("autrui", "autres", "eux", "quelqu'un"), 0, "Autrui = other people in legal/ethical French."),
                        AssessmentQuestion("c1_u3_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Distinguish « promulguer » vs « abroger »:", null, listOf("Promulguer = officially enact a law; abroger = repeal it", "Both mean postpone", "Abroger = pass unanimously", "Promulguer = cancel"), 0, "Promulguer enacts; abroger repeals."),
                        AssessmentQuestion("c1_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the labor ruling:", "Les juges ont estimé que la surveillance constante des écrans portait atteinte à la vie privée.", listOf("Judges ruled constant screen monitoring violated privacy.", "Constant monitoring was encouraged.", "Employees asked for more cameras.", "The court dismissed privacy claims."), 0, "Porter atteinte à = infringe/violate."),
                        AssessmentQuestion("c1_u3_l1_q8", QuestionKind.FILL_BLANK, "Complete: « Une large ___ préalable aurait évité ce blocage. » (consultation)", null, listOf("concertation", "contrainte", "dérive", "lacune"), 0, "La concertation = structured dialogue/consultation.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u3_l2",
                    unitId = "c1_u3",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Macroeconomics, Work & Inequality",
                    subtitle = "Croissance, conjoncture, redistribution, compétitivité",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("La conjoncture économique incite les ménages à épargner.", "The economic climate prompts households to save.", "/kɔ̃.ʒɔ̃k.tyʁ/", "Conjoncturel (short-term cyclical) vs structurel (deep systemic)!"),
                        StudyCard("Comment concilier compétitivité industrielle et justice sociale ?", "How to reconcile industrial competitiveness and social justice?", "/kɔ̃.pe.ti.ti.vi.te/", "Classic DALF C1 Sciences Humaines & Économie prompt tension."),
                        StudyCard("Le modèle social repose sur la solidarité intergénérationnelle.", "The social model rests on intergenerational solidarity.", "/ʁə.poz syʁ/", "Reposer sur = rest/rely upon."),
                        StudyCard("Une hausse du déficit public creuse la dette souveraine.", "A rise in public deficit widens sovereign debt.", "/de.fi.sit/", "Dette souveraine, croissance, taux d'inflation, PIB (GDP)."),
                        StudyCard("L'ascenseur social semble parfois en panne dans les grandes villes.", "Social mobility sometimes seems stalled in major cities.", "/la.sɑ̃.sœʁ sɔ.sjal/", "L'ascenseur social = upward social mobility."),
                        StudyCard("Les disparités territoriales s'accentuent entre métropoles et campagnes.", "Regional disparities are widening between cities and rural areas.", "/dis.pa.ʁi.te/", "Disparités / clivages = sharp gaps/divides."),
                        StudyCard("Investir dans la formation continue dope la productivité.", "Investing in lifelong training boosts productivity.", "/dɔp/", "Doper (journalistic) / stimuler = boost; formation continue = upskilling."),
                        StudyCard("La sobriété devient un levier de résilience économique.", "Sufficiency is becoming a lever of economic resilience.", "/lə.vje də ʁe.zi.ljɑ̃s/", "Un levier = a strategic lever.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "Contrast « conjoncturel » vs « structurel »:", null, listOf("Conjoncturel = temporary/cyclical; structurel = deep-rooted/systemic", "Both mean strictly seasonal", "Structurel means accidental", "Conjoncturel means permanent"), 0, "Crucial economic distinction in C1 articles."),
                        AssessmentQuestion("c1_u3_l2_q2", QuestionKind.FILL_BLANK, "Upward mobility metaphor: « L'éducation demeure le principal moteur de l'___ social. »", null, listOf("ascenseur", "escalier", "téléphérique", "essor"), 0, "L'ascenseur social = social mobility."),
                        AssessmentQuestion("c1_u3_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the economist:", "Au-delà de la croissance du PIB, les chercheurs s'intéressent aux disparités territoriales.", listOf("Beyond GDP growth, researchers focus on regional disparities.", "GDP is the only metric that matters.", "Regional gaps disappeared.", "Economists stopped measuring growth."), 0, "PIB = GDP; disparités territoriales = regional gaps."),
                        AssessmentQuestion("c1_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "What is « la formation continue »?", null, listOf("Adult / lifelong professional training", "Primary school classes", "Military service", "Unpaid internships"), 0, "Formation initiale (school) vs formation continue (career upskilling)."),
                        AssessmentQuestion("c1_u3_l2_q5", QuestionKind.FILL_BLANK, "Complete: « La transition verte constitue un ___ majeur d'innovation. » (lever)", null, listOf("levier", "écueil", "bilan", "revers"), 0, "Un levier de = a driver/lever for."),
                        AssessmentQuestion("c1_u3_l2_q6", QuestionKind.MULTIPLE_CHOICE, "Verb meaning 'rests upon / relies upon':", null, listOf("Reposer sur", "Retenir contre", "Dépêcher vers", "Céder sous"), 0, "Ce système repose sur la confiance."),
                        AssessmentQuestion("c1_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the fiscal briefing:", "Les économistes préviennent qu'un déficit durable risquerait d'alourdir le service de la dette.", listOf("Economists warn a lasting deficit could increase debt-servicing costs.", "Deficits reduce national debt automatically.", "Debt costs hit zero.", "Economists praised unlimited deficits."), 0, "Alourdir = make heavier / increase burden."),
                        AssessmentQuestion("c1_u3_l2_q8", QuestionKind.FILL_BLANK, "Complete: « Il s'agit de ___ les ménages à investir dans la rénovation. » (prompt/encourage)", null, listOf("inciter", "obérer", "subir", "endiguer"), 0, "Inciter quelqu'un à = incentivize/prompt someone to.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u3_l3",
                    unitId = "c1_u3",
                    cefr = CefrLevel.C1,
                    orderInUnit = 3,
                    title = "Arts, Literature & Aesthetic Critique",
                    subtitle = "Émancipateur, subversif, mise en abyme, patrimoine",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Ce roman dresse un portrait sans concession de la société.", "This novel paints an uncompromising portrait of society.", "/sɑ̃ kɔ̃.sɛ.sjɔ̃/", "Sans concession = unflinching/uncompromising."),
                        StudyCard("La mise en scène dépouillée met en valeur le jeu des acteurs.", "The stripped-back staging highlights the actors' performance.", "/de.pu.je/", "Dépouillé = minimalist/bare; baroque/foisonnant = ornate/abundant."),
                        StudyCard("L'œuvre interroge la frontière poreuse entre fiction et réel.", "The work probes the porous boundary between fiction and reality.", "/pɔ.ʁøz/", "Interroger + noun = critically explore/question a theme."),
                        StudyCard("Le patrimoine immatériel mérite autant d'égards que les monuments.", "Intangible heritage deserves as much care as monuments.", "/pa.tʁi.mwan/", "Patrimoine immatériel = culinary traditions, oral arts, crafts."),
                        StudyCard("Ce cinéaste adopte un regard lucide, teinté d'autodérision.", "This filmmaker takes a clear-eyed view tinged with self-mockery.", "/tẽ.te do.to.de.ʁi.zjɔ̃/", "Teinté de = tinged with; autodérision = self-deprecating humor."),
                        StudyCard("La critique a salué la virtuosité stylistique de l'autrice.", "Critics praised the author's stylistic virtuosity.", "/viʁ.tɥo.zi.te/", "Notice modern inclusive/feminine form 'l'autrice' (or l'auteure)."),
                        StudyCard("Une œuvre engagée cherche à éveiller les consciences.", "A socially committed work seeks to awaken awareness.", "/ɑ̃.ɡa.ʒe/", "Art engagé = politically/socially committed art."),
                        StudyCard("Ce film évite les clichés faciles grâce à une écriture ciselée.", "This film avoids cheap clichés thanks to finely crafted writing.", "/si.zə.le/", "Écriture ciselée = chiseled/finely honed prose.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "What does « une mise en scène dépouillée » mean?", null, listOf("Minimalist, uncluttered staging", "Overly crowded special effects", "Cancelled theater production", "Expensive historical costumes"), 0, "Dépouillé = sparse, stripped to essentials."),
                        AssessmentQuestion("c1_u3_l3_q2", QuestionKind.FILL_BLANK, "Sharp realism: « La réalisatrice livre une fresque sociale sans ___. »", null, listOf("concession", "patience", "pénurie", "lacune"), 0, "Sans concession = uncompromising, unflinching."),
                        AssessmentQuestion("c1_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the book review:", "À travers une plume ciselée et teintée d'ironie, l'autrice interroge nos illusions contemporaines.", listOf("With finely crafted, ironic prose, the female author examines modern illusions.", "Critics mocked the clumsy writing.", "The book is a non-fiction science textbook.", "The author wrote without irony."), 0, "Plume ciselée = finely crafted writing style."),
                        AssessmentQuestion("c1_u3_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What is « le patrimoine immatériel »?", null, listOf("Cultural practices, languages, recipes & traditions (intangible heritage)", "Broken stone ruins", "Private real estate taxes", "Digital NFT files only"), 0, "UNESCO category for living cultural traditions."),
                        AssessmentQuestion("c1_u3_l3_q5", QuestionKind.FILL_BLANK, "Complete: « Son humour repose souvent sur l'___. » (self-deprecation)", null, listOf("autodérision", "angélisme", "essor", "égard"), 0, "Autodérision = poking gentle fun at oneself."),
                        AssessmentQuestion("c1_u3_l3_q6", QuestionKind.MULTIPLE_CHOICE, "What is « la littérature engagée »?", null, listOf("Writing committed to social, political, or moral causes", "Romantic engagement announcements", "Pure escapist fantasy only", "Technical repair manuals"), 0, "Art/littérature engagée = socially committed art."),
                        AssessmentQuestion("c1_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the museum curator:", "Cette rétrospective met en lumière le dialogue fécond entre peinture et photographie.", listOf("This retrospective highlights the fruitful dialogue between painting and photography.", "Painting and photography never influenced each other.", "The museum closed its photography wing.", "Only ancient sculptures are displayed."), 0, "Mettre en lumière = shed light on; fécond = fruitful."),
                        AssessmentQuestion("c1_u3_l3_q8", QuestionKind.FILL_BLANK, "Complete: « Le cinéaste ___ les certitudes de son époque. » (probes/questions)", null, listOf("interroge", "abroge", "pallie", "obère"), 0, "Interroger + noun = critically probe/question.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u3_l4",
                    unitId = "c1_u3",
                    cefr = CefrLevel.C1,
                    orderInUnit = 4,
                    title = "DALF C1 Synthèse de Documents",
                    subtitle = "Synthesize 2–3 texts objectively without copying or opinion",
                    xpReward = 95,
                    plumeReward = 38,
                    studyCards = listOf(
                        StudyCard("Dans la synthèse DALF C1, aucun avis personnel n'est toléré.", "In a DALF C1 synthesis, NO personal opinion is allowed (unlike TCF Tâche 3!).", "/o.kœ̃.n‿a.vi/", "Crucial rule: Synthèse = objective cross-text reorganization (never 'Je pense que')."),
                        StudyCard("Regroupez les textes par idées thématiques, non texte par texte.", "Organize by thematic ideas, NOT Text 1 then Text 2.", "/ʁə.ɡʁu.pe/", "Make the texts 'dialogue' inside each paragraph using convergence & divergence links!"),
                        StudyCard("Les auteurs s'accordent à reconnaître que... (convergence)", "The authors agree in acknowledging that...", "/sa.kɔʁd a/", "Also: convergent sur ce point / rejoignent ce constat."),
                        StudyCard("Là où le premier auteur privilégie X, le second met l'accent sur Y.", "Whereas the first author favors X, the second emphasizes Y.", "/la u/", "Là où (+ indicative) elegantly maps disagreement between sources."),
                        StudyCard("Reformulez systématiquement : pas de copier-coller des textes !", "Paraphrase systematically—no copying phrases verbatim!", "/ʁə.fɔʁ.my.le/", "Zero credit for lifted phrases; use nominalization and synonyms."),
                        StudyCard("Terminez par une ouverture ou bilan neutre fidèle au dossier.", "End with a brief neutral conclusion grounded strictly in the texts.", "/bi.lɑ̃ nøtʁ/", "Never invent external examples or statistics absent from the dossier!"),
                        StudyCard("Toutefois, des divergences persistent quant aux causes profondes.", "However, disagreements persist regarding root causes.", "/di.vɛʁ.ʒɑ̃s/", "Quant à = as for / regarding."),
                        StudyCard("Mentionnez discrètement les sources : « Selon Le Monde (doc. 1)... »", "Cite sources concisely without bulky titles.", "/sə.lɔ̃/", "Helps readers track who claims what effortlessly.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u3_l4_q1", QuestionKind.MULTIPLE_CHOICE, "What strictly distinguishes DALF C1 'Synthèse de documents' from TCF 'Tâche 3'?", null, listOf("Synthèse forbids personal opinion & outside examples; TCF Tâche 3 requires your opinion in Part 2", "Synthèse requires a formal letter greeting", "TCF forbids paraphrasing", "They have identical rules"), 0, "DALF C1 Synthèse is 100% objective cross-text synthesis."),
                        AssessmentQuestion("c1_u3_l4_q2", QuestionKind.MULTIPLE_CHOICE, "Best paragraph architecture for a DALF C1 Synthèse:", null, listOf("2–3 thematic axes synthesizing all documents together inside each part", "Part 1 summarizes Doc 1 alone; Part 2 summarizes Doc 2 alone", "Copying each intro verbatim", "Writing bullet lists of quotes"), 0, "Organize thematically so sources interact."),
                        AssessmentQuestion("c1_u3_l4_q3", QuestionKind.FILL_BLANK, "Contrast sources neutrally: « ___ où le premier texte dénonce un risque, le second y voit une chance. »", null, listOf("Là", "Parce", "Quoique", "Don"), 0, "Là où = whereas / while."),
                        AssessmentQuestion("c1_u3_l4_q4", QuestionKind.LISTENING_CHOICE, "Listen to the C1 oral synthesis intro:", "À travers ces trois documents se dessine une interrogation commune sur l'avenir des centres-villes.", listOf("Across these three documents emerges a shared question on downtowns' future.", "Two documents contradict the prompt title.", "I personally dislike downtown areas.", "Let's read Document 1 word for word."), 0, "Objectively names the unifying problematic."),
                        AssessmentQuestion("c1_u3_l4_q5", QuestionKind.MULTIPLE_CHOICE, "Which phrase must NEVER appear inside a DALF C1 Synthèse?", null, listOf("À mon avis, les auteurs se trompent totalement...", "Les documents convergent sur la nécessité de...", "D'après le premier article...", "Cependant, l'analyse diverge quant au financement."), 0, "Remove all first-person subjective judgment ('À mon avis, je pense')."),
                        AssessmentQuestion("c1_u3_l4_q6", QuestionKind.FILL_BLANK, "Show agreement across sources: « Les experts s'___ pour souligner l'urgence de la mesure. »", null, listOf("accordent", "opposent", "détournent", "tairent"), 0, "S'accorder pour + inf = agree in emphasizing."),
                        AssessmentQuestion("c1_u3_l4_q7", QuestionKind.MULTIPLE_CHOICE, "How should you treat statistics/facts NOT mentioned in the source dossier during Synthèse?", null, listOf("Exclude them—rely exclusively on facts from the dossier", "Invent estimates to sound smart", "Quote your own childhood memory", "Copy Wikipedia summaries"), 0, "Fidelity to the corpus is mandatory."),
                        AssessmentQuestion("c1_u3_l4_q8", QuestionKind.LISTENING_CHOICE, "Listen to the neutral synthesis close:", "En somme, le dossier met en évidence une tension durable entre efficacité et équité.", listOf("In summary, the dossier highlights a lasting tension between efficiency and equity.", "Therefore, I strongly recommend voting yes.", "Efficiency always wins easily.", "Equity was ignored in every text."), 0, "Objective wrap-up capturing the dossier's central tension.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u3_rev_1", QuestionKind.MULTIPLE_CHOICE, "Which rule governs a DALF C1 Synthèse de documents?", null, listOf("Zero personal opinion and thematic cross-document structure", "Summarize Doc 1 then Doc 2 separately", "Add personal anecdotes", "Copy key sentences verbatim"), 0, "Thematic synthesis without subjectivity."),
                AssessmentQuestion("c1_u3_rev_2", QuestionKind.FILL_BLANK, "Civic law: « L'intérêt général doit ___ sur les calculs particuliers. »", null, listOf("primer", "abroger", "obérer", "doper"), 0, "Primer sur = take precedence over."),
                AssessmentQuestion("c1_u3_rev_3", QuestionKind.MULTIPLE_CHOICE, "Difference between « conjoncturel » and « structurel »:", null, listOf("Short-term economic cycle vs deep long-term system", "Both mean legal", "Conjoncturel = permanent", "Structurel = rare"), 0, "Economic precision pair."),
                AssessmentQuestion("c1_u3_rev_4", QuestionKind.LISTENING_CHOICE, "Listen to the cultural critique:", "Dépouillée à l'extrême, cette pièce interroge nos solitudes contemporaines sans concession.", listOf("Radically minimalist, this play unflinchingly probes modern loneliness.", "A lavishly decorated comedy mocking history.", "Critics found the staging overly crowded.", "The theater closed early."), 0, "Dépouillée + sans concession."),
                AssessmentQuestion("c1_u3_rev_5", QuestionKind.FILL_BLANK, "Legal action: « Cet arrêt fait désormais ___ devant tous les tribunaux. »", null, listOf("jurisprudence", "concertation", "autodérision", "disparité"), 0, "Faire jurisprudence = set precedent."),
                AssessmentQuestion("c1_u3_rev_6", QuestionKind.FILL_BLANK, "Contrast sources: « ___ où l'économiste prône la dérégulation, la juriste réclame des garde-fous. »", null, listOf("Là", "Lorsque", "Puisque", "Quoi"), 0, "Là où = whereas."),
                AssessmentQuestion("c1_u3_rev_7", QuestionKind.MULTIPLE_CHOICE, "What is « l'ascenseur social »?", null, listOf("Upward socioeconomic mobility", "A skyscraper elevator", "A municipal tax", "A union strike"), 0, "Social mobility metaphor."),
                AssessmentQuestion("c1_u3_rev_8", QuestionKind.FILL_BLANK, "Complete: « Ce décret porte ___ aux libertés fondamentales. »", null, listOf("atteinte", "égard", "recours", "suite"), 0, "Porter atteinte à = infringe upon.")
            )
        ),
        CurriculumUnit(
            id = "c1_u4",
            cefr = CefrLevel.C1,
            orderInLevel = 4,
            title = "Unit 22 • Implicit Meaning, Modality & C1 Bridge (NCLC 10+)",
            description = "Decode irony & litotes, command subtle epistemic modality, oral discourse markers & C2 transition.",
            trophyTitle = "Laurel of C1 Mastery",
            lessons = listOf(
                CurriculumLesson(
                    id = "c1_u4_l1",
                    unitId = "c1_u4",
                    cefr = CefrLevel.C1,
                    orderInUnit = 1,
                    title = "Detecting Implicit Irony & Litotes",
                    subtitle = "Ce n'est pas rien, on aura tout vu, sous-entendus",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Ce n'est pas un mince exploit ! (= c'est un très grand exploit).", "That is no small feat! (Litotes understatement)", "/sə nɛ pa œ̃ mɛ̃s/", "Litotes says less ('not bad', 'no small thing') to mean MORE!"),
                        StudyCard("On ne peut pas dire qu'il brille par sa ponctualité.", "One can hardly say he shines for his punctuality.", "/il bʁij paʁ/", "Dry French understatement masking sharp critique."),
                        StudyCard("Belle réussite, vraiment : le serveur a planté dès l'ouverture !", "Great success indeed: the server crashed at launch! (Antiphrasis)", "/bɛl ʁe.y.sit/", "Tone & context signal sarcasm/irony—essential for C1/C2 Listening!"),
                        StudyCard("Il s'en faut de beaucoup que le compte y soit.", "It is far from sufficient / far short of the mark.", "/il sɑ̃ fo də bo.ku/", "Il s'en faut de peu (nearly) vs il s'en faut de beaucoup (far from!)."),
                        StudyCard("C'est le moins qu'on puisse dire !", "That is the very least one can say!", "/sɛ lə mwɛ̃ kɔ̃ pɥis/", "Confirms a major understatement in conversation."),
                        StudyCard("Force est d'avouer que la discrétion n'est pas son fort.", "Admittedly, discretion isn't his strong suit.", "/nɛ pa sɔ̃ fɔʁ/", "Polite ironic critique ('Ce n'est pas son fort')."),
                        StudyCard("Loin de s'en excuser, il en a rajouté une couche.", "Far from apologizing, he doubled down / piled it on.", "/ɑ̃.n‿a ʁa.ʒu.te/", "En rajouter une couche = make matters worse / exaggerate further."),
                        StudyCard("Autant dire que l'affaire est loin d'être réglée.", "Suffice it to say the matter is far from settled.", "/o.tɑ̃ diʁ kə/", "Autant dire que = in other words / practically speaking.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u4_l1_q1", QuestionKind.MULTIPLE_CHOICE, "What is the speaker truly communicating with « Ce n'est pas un mince exploit »?", null, listOf("It is a remarkable, impressive achievement", "It was a minor failure", "Nobody helped", "It took two minutes"), 0, "Litotes understatement intensifies praise."),
                        AssessmentQuestion("c1_u4_l1_q2", QuestionKind.LISTENING_CHOICE, "Listen carefully for irony:", "Quelle organisation remarquable ! Nous n'avons attendu nos badges que trois heures sous la pluie.", listOf("Sarcastic criticism of dreadful organization and a 3-hour delay.", "Genuine delight at fast badge pickup.", "Gratitude for rainy weather.", "Neutral description of a 3-minute wait."), 0, "Contrast positive opening with absurdly negative fact."),
                        AssessmentQuestion("c1_u4_l1_q3", QuestionKind.MULTIPLE_CHOICE, "What does « Il s'en faut de peu que... » mean?", null, listOf("It came very close to / fell just short of...", "It was way off target", "It succeeded completely", "Nothing was missing"), 0, "De peu = narrowly / almost; de beaucoup = far from."),
                        AssessmentQuestion("c1_u4_l1_q4", QuestionKind.FILL_BLANK, "Understatement reply: « Cette décision fut controversée ? — C'est le ___ qu'on puisse dire ! »", null, listOf("moins", "plus", "pire", "mieux"), 0, "C'est le moins qu'on puisse dire = that's putting it mildly!"),
                        AssessmentQuestion("c1_u4_l1_q5", QuestionKind.MULTIPLE_CHOICE, "If someone says « La patience n'est pas son fort », they mean:", null, listOf("He/she is noticeably impatient", "He/she is extraordinarily patient", "He/she is physically weak", "He/she loves waiting"), 0, "Litotic polite way to point out a flaw."),
                        AssessmentQuestion("c1_u4_l1_q6", QuestionKind.LISTENING_CHOICE, "Listen to the nuance:", "Autant dire que sans financement d'ici lundi, le festival tombera à l'eau.", listOf("Practically speaking, without funding by Monday the festival will fall through.", "Funding arrived yesterday.", "We will hold the festival on a lake.", "Everyone expects full funding easily."), 0, "Autant dire que = suffice it to say; tomber à l'eau = fall through."),
                        AssessmentQuestion("c1_u4_l1_q7", QuestionKind.FILL_BLANK, "Complete: « Il ___ faut de beaucoup pour que le budget soit équilibré. »", null, listOf("s'en", "en", "y", "le"), 0, "Impersonal idiom: Il s'en faut de beaucoup."),
                        AssessmentQuestion("c1_u4_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Meaning of « en rajouter une couche »:", null, listOf("To lay it on even thicker / aggravate a tense remark", "To put on a coat", "To apologize gracefully", "To stay completely silent"), 0, "Colloquial-to-journalistic idiom for doubling down.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u4_l2",
                    unitId = "c1_u4",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Nuances of Modality & Doubt",
                    subtitle = "Il se pourrait que, ne saurait, devoir épistémique",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Cette mesure ne saurait suffire à elle seule.", "This measure could not possibly suffice on its own.", "/nə so.ʁɛ sy.fiʁ/", "Conditional 'ne saurait + inf' (without 'pas'!) = literary 'cannot / could never'."),
                        StudyCard("Il se pourrait qu'un accord soit trouvé dès demain.", "It might well be that an agreement is reached tomorrow.", "/il sə pu.ʁɛ kə/", "Il se peut / se pourrait que + subjunctive hedges predictions diplomatically."),
                        StudyCard("Je ne saurais trop vous recommander cette lecture.", "I cannot recommend this reading highly enough.", "/ʒə nə so.ʁɛ tʁo/", "Note: 'ne saurais trop' = strongly urge/recommend (despite 'trop'!)."),
                        StudyCard("Le train a dû subir une avarie technique.", "The train must have suffered a technical fault.", "/a dy sy.biʁ/", "Epistemic 'devoir' = high probability ('must have'), NOT obligation!"),
                        StudyCard("Tout laisse à penser que les ventes rebondiront.", "Everything suggests / gives reason to believe sales will rebound.", "/tu lɛ.s‿a pɑ̃.se/", "Idiomatic academic hedging phrase."),
                        StudyCard("À supposer que ce scénario se vérifie, serions-nous prêts ?", "Assuming this scenario proves true, would we be ready?", "/a sy.po.ze kə/", "À supposer que + subjunctive = let's suppose/assuming that."),
                        StudyCard("Il va de soi que la sécurité reste prioritaire.", "It goes without saying that safety remains top priority.", "/il va də swa/", "Synonym of il va sans dire (+ indicative)."),
                        StudyCard("Ce résultat tiendrait du miracle sans préparation.", "This result would border on a miracle without preparation.", "/tjɛ̃.dʁɛ dy mi.ʁakl/", "Tenir de = partake of / resemble closely / border on.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u4_l2_q1", QuestionKind.MULTIPLE_CHOICE, "What does « Je ne saurais trop vous conseiller ce livre » mean?", null, listOf("I cannot recommend this book enough (very strong recommendation)", "I forbid you to read it", "I don't know much about books", "The book is way too long"), 0, "Ne saurais trop + inf = warmly/strongly urge."),
                        AssessmentQuestion("c1_u4_l2_q2", QuestionKind.FILL_BLANK, "Hedged possibility (+ subjunctive): « Il se ___ que la séance soit reportée. »", null, listOf("pourrait", "peut-être", "doit", "fait"), 0, "Il se peut / il se pourrait que + subjunctive."),
                        AssessmentQuestion("c1_u4_l2_q3", QuestionKind.MULTIPLE_CHOICE, "Epistemic probability: « Les lumières sont éteintes ; ils ___ sortir. » (must have gone out)", null, listOf("ont dû", "devaient", "devraient", "durent"), 0, "Passé composé of devoir (ont dû) expresses logical deduction about the past."),
                        AssessmentQuestion("c1_u4_l2_q4", QuestionKind.LISTENING_CHOICE, "Listen to the diplomat's firmness:", "La fin ne saurait en aucun cas justifier de tels moyens.", listOf("The end could under no circumstances justify such means.", "The end justifies everything.", "Nobody cares about means anymore.", "We don't know the ending."), 0, "Ne saurait + inf = cannot possibly."),
                        AssessmentQuestion("c1_u4_l2_q5", QuestionKind.FILL_BLANK, "Hypothetical assumption: « À ___ qu'il accepte, quel budget prévoyons-nous ? »", null, listOf("supposer", "supposant", "supposé", "voir"), 0, "À supposer que + subjunctive."),
                        AssessmentQuestion("c1_u4_l2_q6", QuestionKind.MULTIPLE_CHOICE, "What does « Tout laisse à penser que... » express?", null, listOf("All indications point to the conclusion that...", "Everyone stopped thinking", "No evidence exists", "Everything was forgotten"), 0, "Measured analytical inference."),
                        AssessmentQuestion("c1_u4_l2_q7", QuestionKind.FILL_BLANK, "No 'pas' needed: « Une seule réforme ne ___ résoudre des décennies de retard. »", null, listOf("saurait", "pourrait pas", "devrait pas", "doit"), 0, "Formal 'ne saurait' omits 'pas'."),
                        AssessmentQuestion("c1_u4_l2_q8", QuestionKind.LISTENING_CHOICE, "Listen to the cautious forecast:", "Sans réinvestissement massif, un redressement rapide tiendrait de la gageure.", listOf("Without massive reinvestment, a rapid turnaround would be nearly impossible.", "A turnaround is guaranteed easily.", "Investments aren't needed.", "Wait two days for recovery."), 0, "Tenir de la gageure = border on an impossible bet.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u4_l3",
                    unitId = "c1_u4",
                    cefr = CefrLevel.C1,
                    orderInUnit = 3,
                    title = "Spoken C1 Discourse Markers",
                    subtitle = "À vrai dire, toujours est-il, en fin de compte, à plus forte raison",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("À vrai dire, le problème est bien plus ancien qu'il n'y paraît.", "To tell the truth, the issue is much older than it appears.", "/a vʁɛ diʁ/", "Natural yet polished oral pivot to reframe a debate question."),
                        StudyCard("À plus forte raison si l'on tient compte de l'inflation.", "All the more so if one factors in inflation.", "/a ply fɔʁt ʁɛ.zɔ̃/", "À plus forte raison / d'autant plus que = strengthens your argument mid-speech!"),
                        StudyCard("D'un autre côté, il faut se garder de généraliser hâtivement.", "On the other hand, we must avoid hasty generalizations.", "/dœ̃.n‿otʁ ko.te/", "Smooth oral balance marker for DALF C1 / TCF EO Tâche 3."),
                        StudyCard("C'est précisément ce qui m'amène à mon second point.", "That is precisely what brings me to my second point.", "/sə ki ma.mɛn/", "Creates effortless spoken transitions under exam timing."),
                        StudyCard("Si je puis me permettre une nuance...", "If I may offer a slight qualification...", "/si ʒə pɥi mə pɛʁ.mɛtʁ/", "Uses archaic/literary 'je puis' (instead of peux) for graceful oral politeness!"),
                        StudyCard("Force m'est de constater que la réalité est plus complexe.", "I am compelled to observe that reality is more complex.", "/fɔʁs mɛ də/", "Inserting indirect object 'm'' adds personal weight gracefully."),
                        StudyCard("Soit dit en passant, cette donnée mérite vérification.", "By the way / Incidentally, this figure warrants verification.", "/swa di ɑ̃ pa.sɑ̃/", "Soit dit en passant = speaking in passing / incidentally."),
                        StudyCard("En fin de compte, tout revient à une question de priorités.", "In the end, it all comes down to a question of priorities.", "/ɑ̃ fɛ̃ də kɔ̃t/", "Crisp spoken conclusion marker.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u4_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Meaning of « À plus forte raison »:", null, listOf("All the more so / even more importantly", "Against strong logic", "For a weak excuse", "Without any reason"), 0, "Amplifies a point in oral debate."),
                        AssessmentQuestion("c1_u4_l3_q2", QuestionKind.FILL_BLANK, "Polite oral interjection: « Si je ___ me permettre, ce chiffre date de 2018. »", null, listOf("puis", "peut", "pouvais", "pourrai"), 0, "Fixed formal expression: Si je puis me permettre."),
                        AssessmentQuestion("c1_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the panelist's segue:", "Soit dit en passant, aucune étude longitudinale n'a encore confirmé cette hypothèse.", listOf("Incidentally, no longitudinal study has yet confirmed this hypothesis.", "Longitudinal studies proved it last year.", "Passing the test was effortless.", "The panel skipped studies."), 0, "Soit dit en passant = incidentally / by the way."),
                        AssessmentQuestion("c1_u4_l3_q4", QuestionKind.FILL_BLANK, "Reframe calmly: « À ___ dire, la question dépasse largement le cadre budgétaire. »", null, listOf("vrai", "bon", "juste", "haut"), 0, "À vrai dire = to tell the truth / strictly speaking."),
                        AssessmentQuestion("c1_u4_l3_q5", QuestionKind.MULTIPLE_CHOICE, "How do you transition smoothly to Part 2 of a formal talk?", null, listOf("C'est précisément ce qui m'amène à aborder mon second axe.", "Maintenant je parle du deuxième truc.", "Voilà c'est tout pour le un.", "Stop sur le premier point."), 0, "Cohesive spoken transition."),
                        AssessmentQuestion("c1_u4_l3_q6", QuestionKind.FILL_BLANK, "Avoid hasty conclusions: « Il faut se ___ de généraliser à partir d'un seul cas. »", null, listOf("garder", "mêler", "passer", "douter"), 0, "Se garder de + inf = be careful not to / avoid."),
                        AssessmentQuestion("c1_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the conclusion:", "En fin de compte, le succès d'une politique publique tient autant à sa pédagogie qu'à son budget.", listOf("Ultimately, a policy's success depends as much on communication as on budget.", "Only budget matters.", "Public policies always fail.", "Pedagogy has zero effect."), 0, "En fin de compte = ultimately; tenir à = stem from/depend on."),
                        AssessmentQuestion("c1_u4_l3_q8", QuestionKind.MULTIPLE_CHOICE, "What does « D'autant plus que... » signal?", null, listOf("An added intensifying reason ('especially since / all the more so because')", "A sudden contradiction", "An unrelated anecdote", "Past regret"), 0, "Reinforces the preceding argument.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u4_l4",
                    unitId = "c1_u4",
                    cefr = CefrLevel.C1,
                    orderInUnit = 4,
                    title = "C1→C2 Mastery Calibration",
                    subtitle = "Eliminating subtle interference & entering bilingual precision",
                    xpReward = 100,
                    plumeReward = 40,
                    studyCards = listOf(
                        StudyCard("Réparer l'erreur : 'Faire du sens' ❌ → 'Avoir du sens / Être cohérent' ✅", "Avoid anglicism calques ('faire du sens', 'faire une décision').", "/a.vwaʁ dy sɑ̃s/", "C2 raters spot literal English calques immediately—use 'prendre une décision', 'avoir du sens'!"),
                        StudyCard("Distinguer 'en fait' (actually) vs 'de fait' (in practice/effectively).", "Nuance: en fait (correction) vs de fait (as an established reality).", "/ɑ̃ fɛ/ • /də fɛ/", "De fait = effectively/by actual fact; en fait = actually."),
                        StudyCard("Précision lexicale : 'impliquer' (implicate/entail) ≠ 'concerner' (involve/affect).", "Don't overuse 'impliquer' where 'concerner' or 'supposer' fits!", "/kɔ̃.sɛʁ.ne/", "Ex: 'Ce projet concerne tout le service' (not implique)."),
                        StudyCard("Accord piégé : 'Ci-joint les pièces' (before noun = invariable) vs 'Les pièces ci-jointes'.", "Position governs agreement of ci-joint, ci-inclus, étant donné!", "/si ʒwɛ̃t/", "Invariable at head/before article; agrees when placed after the noun!"),
                        StudyCard("Accord du collectif : 'La majorité des gens pensent' (plural focus) vs 'La foule s'est tue'.", "Collectives with 'des + plural' allow plural verb agreement by sense!", "/la ma.ʒɔ.ʁi.te/", "Think whether emphasis is on the whole group or the individuals."),
                        StudyCard("Évitez les pléonasmes : 'monter en haut', 'prévoir à l'avance', 'collaborer ensemble'.", "Cut redundancies: prévoir (not à l'avance), collaborer (not ensemble)!", "/ple.ɔ.nasm/", "Stylistic purity marks true C2 prose."),
                        StudyCard("Distinguez 'davantage' (more, NO 'de'+noun!) vs 'plus de' (+ noun).", "Davantage modifies verbs or ends a clause—never 'davantage de gens' in strict prose!", "/da.vɑ̃.taʒ/", "Strict Academy preference: 'Il travaille davantage' vs 'plus d'efforts'."),
                        StudyCard("Bienvenue en C2 : rhétorique fine, francophonie vivante & maîtrise absolue.", "Welcome to C2: classical rhetoric, living Francophonie & near-native mastery!", "/mɛ.tʁiz ap.sɔ.ly/", "Complete Unit 22 to unlock the 4 C2 Maîtrise units (600–699 / NCLC 11–12)!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u4_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Spot the anglicism calque to eliminate at C1/C2:", null, listOf("Cette proposition ne fait aucun sens.", "Cette proposition n'a aucun sens.", "Le comité a pris une décision éclairée.", "Ces remarques demeurent pertinentes."), 0, "French says 'avoir du sens', NEVER 'faire du sens'."),
                        AssessmentQuestion("c1_u4_l4_q2", QuestionKind.MULTIPLE_CHOICE, "Identify the pleonasm (redundancy) to trim:", null, listOf("Nous avons prévu cette réunion à l'avance.", "Nous avons organisé cette réunion mardi.", "Le projet exige une collaboration étroite.", "La synthèse paraîtra demain."), 0, "Prévoir already contains 'avant' → just say 'prévu cette réunion'."),
                        AssessmentQuestion("c1_u4_l4_q3", QuestionKind.FILL_BLANK, "Agreement by position: « Vous trouverez ___ les factures demandées. »", null, listOf("ci-joint", "ci-jointes", "ci-jointe", "ci-joints"), 0, "Before noun with article ('les factures'), ci-joint stays invariable!"),
                        AssessmentQuestion("c1_u4_l4_q4", QuestionKind.MULTIPLE_CHOICE, "Strict usage of « davantage »:", null, listOf("Nous devons écouter davantage.", "Nous avons davantage des problèmes.", "Davantage que dix personnes.", "C'est davantage mieux."), 0, "Davantage works adverbially with verbs (avoid davantage + noun in C2 exams)."),
                        AssessmentQuestion("c1_u4_l4_q5", QuestionKind.LISTENING_CHOICE, "Listen to the crisp C2-ready fix:", "Bien qu'il y ait eu des réticences, de fait, le nouveau protocole fonctionne déjà.", listOf("Despite initial reluctance, in practice the new protocol is already working.", "Nothing is working in reality.", "Nobody had any doubts.", "The protocol was never tested."), 0, "De fait = in reality / effectively."),
                        AssessmentQuestion("c1_u4_l4_q6", QuestionKind.FILL_BLANK, "Select the accurate verb for 'This law affects/involves all citizens': « Cette loi ___ tous les citoyens. »", null, listOf("concerne", "fait du sens à", "supporte", "assiste"), 0, "Concerner = affect/involve."),
                        AssessmentQuestion("c1_u4_l4_q7", QuestionKind.MULTIPLE_CHOICE, "Which phrase avoids the pleonasm in 'collaborer ensemble'?", null, listOf("collaborer étroitement / coopérer activement", "collaborer ensemble mutuellement", "s'entraider ensemble", "ajouter en plus de nouveau"), 0, "Collaborer already means 'work together'."),
                        AssessmentQuestion("c1_u4_l4_q8", QuestionKind.FILL_BLANK, "Agreement AFTER the noun: « Les pièces ___ devront être signées avant vendredi. »", null, listOf("ci-jointes", "ci-joint", "ci-joints", "ci-jointe"), 0, "Placed directly after feminine plural 'pièces' → ci-jointes.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u4_rev_1", QuestionKind.MULTIPLE_CHOICE, "What does « Il s'en faut de peu que nous ayons fini » mean?", null, listOf("We came very close to finishing", "We are nowhere near finished", "We finished hours ago", "We shouldn't finish"), 0, "Il s'en faut de peu = falls just short of."),
                AssessmentQuestion("c1_u4_rev_2", QuestionKind.FILL_BLANK, "Literary modal negation: « Cette initiative ne ___ être réduite à un simple slogan. »", null, listOf("saurait", "pourra pas", "devra pas", "doit"), 0, "Ne saurait + inf = cannot possibly (no 'pas')."),
                AssessmentQuestion("c1_u4_rev_3", QuestionKind.MULTIPLE_CHOICE, "Fix the anglicism calque in « Ce choix fait du sens »:", null, listOf("Ce choix a du sens / est censé.", "Ce choix fait beaucoup de sens.", "Ce choix prend du sens.", "Ce choix donne un sens."), 0, "Avoir du sens."),
                AssessmentQuestion("c1_u4_rev_4", QuestionKind.LISTENING_CHOICE, "Listen to the understated praise:", "Réunir cinquante chercheurs en trois semaines, avouons-le, ce n'est pas rien !", listOf("Gathering fifty researchers in three weeks is truly impressive (litotes).", "It was trivial and unimportant.", "Fifty researchers refused to attend.", "Three weeks wasn't enough."), 0, "Ce n'est pas rien = quite an achievement!"),
                AssessmentQuestion("c1_u4_rev_5", QuestionKind.FILL_BLANK, "Polite oral C1 expression: « Si je ___ me permettre, cette hypothèse mérite nuance. »", null, listOf("puis", "peut", "sois", "vaille"), 0, "Si je puis me permettre."),
                AssessmentQuestion("c1_u4_rev_6", QuestionKind.MULTIPLE_CHOICE, "Identify the pleonasm-free sentence:", null, listOf("Nous avions prévu ce scénario depuis mars.", "Nous avions prévu à l'avance ce scénario.", "Ils ont collaboré ensemble sur ce rapport.", "Veuillez monter en haut au premier étage."), 0, "Prévoir already carries 'in advance'."),
                AssessmentQuestion("c1_u4_rev_7", QuestionKind.FILL_BLANK, "Post-noun agreement: « Veuillez renvoyer les attestations ___. »", null, listOf("ci-jointes", "ci-joint", "ci-joints", "ci-jointe"), 0, "After feminine plural 'attestations' → ci-jointes."),
                AssessmentQuestion("c1_u4_rev_8", QuestionKind.LISTENING_CHOICE, "Listen to the oral argument:", "À plus forte raison lorsque les résultats confirment la tendance sur cinq ans.", listOf("All the more so when results confirm the five-year trend.", "Results contradicted the trend completely.", "No five-year data exists.", "Nothing strengthens this point."), 0, "À plus forte raison = all the more so.")
            )
        )
    )
}
