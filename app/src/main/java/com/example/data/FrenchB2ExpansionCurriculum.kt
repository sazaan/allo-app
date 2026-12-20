package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchB2ExpansionCurriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b2_u3",
            cefr = CefrLevel.B2,
            orderInLevel = 3,
            title = "Unit 17 • NCLC 7+ Persuasion & Exam Mastery (NCLC 8)",
            description = "Master TEF Section B, TCF Tâche 3, business correspondence & logical connectors.",
            trophyTitle = "IRCC NCLC 7+ Gold Laurel",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u3_l1",
                    unitId = "b2_u3",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Argumentation: Certes... Mais",
                    subtitle = "Conceding a point before refuting persuasively",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Certes, cette réforme coûte cher ; néanmoins, elle est indispensable.", "Admittedly this reform is costly; nevertheless, it is essential.", "/sɛʁt... ne.ɑ̃.mwɛ̃/", "Concession + refutation ('Certes... mais/néanmoins') is gold for B2–C1 scores!"),
                        StudyCard("Il convient toutefois de nuancer ce constat.", "However, it is appropriate to qualify this observation.", "/il kɔ̃.vjɛ̃/", "Il convient de + infinitive = polite formal recommendation."),
                        StudyCard("En premier lieu... Par ailleurs... En définitive...", "First... Furthermore... Ultimately...", "/ɑ̃ de.fi.ni.tiv/", "Clean paragraph signposts raise your Coherence rubric score."),
                        StudyCard("De surcroît, cette solution réduit les coûts de maintenance.", "Moreover, this solution cuts maintenance costs.", "/də syʁ.kʁwa/", "De surcroît = furthermore/on top of that (stronger than 'en plus')."),
                        StudyCard("Force est d'admettre que l'alternative comporte des risques.", "One must admit that the alternative carries risks.", "/fɔʁs ɛ dad.mɛtʁ/", "Balanced opener before proving why your thesis still wins."),
                        StudyCard("Je vous prie d'agréer, Madame, mes salutations distinguées.", "Yours faithfully/sincerely (formal letter closing).", "/ʒə vu pʁi da.ɡʁe.e/", "Essential closing formula for TEF Section B formal letters."),
                        StudyCard("À cet égard, l'exemple de Montréal est révélateur.", "In this respect, Montreal's example is revealing.", "/a sɛ.t‿e.ɡaʁ/", "Transition neatly from an abstract claim to a concrete example."),
                        StudyCard("Loin de résoudre la crise, cette hausse l'aggrave.", "Far from solving the crisis, this hike worsens it.", "/lwɛ̃ də/", "Sharp rebuttal structure: Loin de + infinitive.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l1_q1", QuestionKind.FILL_BLANK, "Concession-then-rebuttal: « ___, le projet exige du temps ; toutefois, il rapportera gros. »", null, listOf("Certes", "C'est pourquoi", "Par conséquent", "En effet"), 0, "Certes concedes a partial truth before toutefois/mais counters it."),
                        AssessmentQuestion("b2_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Which signpost introduces an additional supporting argument?", null, listOf("Par ailleurs / De surcroît", "En revanche", "Malgré tout", "À moins que"), 0, "Par ailleurs / de plus / de surcroît add arguments."),
                        AssessmentQuestion("b2_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the debate defense:", "Je comprends votre inquiétude ; cependant, les données montrent l'efficacité du système.", listOf("Acknowledging concern before citing data to counter it.", "Agreeing completely and dropping the topic.", "Refusing to listen to data.", "Changing the subject to weather."), 0, "Classic persuasive concession + evidence pattern."),
                        AssessmentQuestion("b2_u3_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which closing sentence suits TEF Section B formal letters?", null, listOf("En espérant que vous tiendrez compte de ces observations, je vous prie d'agréer...", "Merci bye !", "Bon, faites ce que vous voulez.", "À bientôt mon pote !"), 0, "Formal letter closing formula boosts task & register score."),
                        AssessmentQuestion("b2_u3_l1_q5", QuestionKind.FILL_BLANK, "Pivot to an example: « À ___ égard, les chiffres de 2025 sont éclairants. »", null, listOf("cet", "ce", "cette", "ces"), 0, "Égard is masculine starting with vowel → cet égard."),
                        AssessmentQuestion("b2_u3_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Best formal phrase to wrap up an argument:", null, listOf("En définitive, il s'avère indispensable de...", "Bon ben voilà.", "C'est tout pour moi.", "Au final salut."), 0, "En définitive elevates essay conclusions."),
                        AssessmentQuestion("b2_u3_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the rebuttal:", "Loin de nuire au commerce local, les rues piétonnes augmentent la fréquentation.", listOf("Far from harming local shops, pedestrian streets increase foot traffic.", "Pedestrian streets hurt all businesses.", "Nobody walks downtown anymore.", "Shops closed due to parking bans."), 0, "Loin de nuire = far from harming."),
                        AssessmentQuestion("b2_u3_l1_q8", QuestionKind.FILL_BLANK, "Choose the formal modal expression: « Il ___ toutefois de rester prudent. »", null, listOf("convient", "faut que", "veut", "peut que"), 0, "Il convient de + infinitive = it is advisable/appropriate to.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u3_l2",
                    unitId = "b2_u3",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "TEF Section A & B Oral Fluency",
                    subtitle = "10 rapid questions + overcoming objections live",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Pourriez-vous me préciser si le tarif comprend l'assurance ?", "Could you clarify whether the rate includes insurance?", "/pu.ʁje vu mə pʁe.si.ze si/", "TEF EO Section A rewards varied polite question starters in 5 minutes."),
                        StudyCard("Justement, c'est là tout l'intérêt de cette solution !", "Precisely, that is the whole benefit of this solution!", "/ʒys.tə.mɑ̃/", "Great reactive bridge when the examiner raises an objection in TEF Section B!"),
                        StudyCard("Je comprends ton point de vue, mais as-tu pensé au long terme ?", "I see your point, but have you thought about the long term?", "/o lɔ̃ tɛʁm/", "Keep a collaborative tone while persuading an unwilling friend (tu)."),
                        StudyCard("Quelles sont les modalités d'inscription et d'annulation ?", "What are the registration and cancellation terms?", "/mɔ.da.li.te/", "Modalités = terms/procedures (high-yield TEF Section A noun!)."),
                        StudyCard("Y a-t-il des frais cachés ou une caution à verser ?", "Are there hidden fees or a deposit to pay?", "/fʁɛ ka.ʃe/", "Ready-to-use closing question for any rental/job/trip Section A prompt."),
                        StudyCard("Tu crains de manquer de temps ? Détrompe-toi !", "Afraid you'll lack time? Think again!", "/de.tʁɔ̃p twa/", "Natural persuasive turn before presenting your strongest counter-fact."),
                        StudyCard("On pourrait très bien commencer par un essai d'un mois.", "We could easily start with a one-month trial.", "/œ̃.n‿e.sɛ/", "Offering a low-risk compromise wins reluctant examiners over!"),
                        StudyCard("Je vous remercie vivement pour tous ces éclaircissements.", "Thank you very much for all these clarifications.", "/e.klɛʁ.sis.mɑ̃/", "Polite Section A wrap-up.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "In TEF Speaking Section A, which pronoun register is expected when calling an organization?", null, listOf("Vous (polite formal)", "Tu (casual)", "On only", "Imperative without greeting"), 0, "Always greet formally and use vous in Section A information calls."),
                        AssessmentQuestion("b2_u3_l2_q2", QuestionKind.LISTENING_CHOICE, "Listen to how the speaker handles an objection:", "Tu crains de perdre du temps ? Détrompe-toi, ce trajet ne prend que vingt minutes.", listOf("Turning the friend's fear around calmly with a concrete fact.", "Getting angry at the friend.", "Giving up on persuading.", "Asking about train tickets."), 0, "Détrompe-toi ('think again') + fact is persuasive."),
                        AssessmentQuestion("b2_u3_l2_q3", QuestionKind.FILL_BLANK, "Ask politely in Section A: « Savez-vous ___ les cours débuteront ? » (when)", null, listOf("quand", "quel", "qui", "dont"), 0, "Indirect question with quand."),
                        AssessmentQuestion("b2_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "In TEF Section B (roleplay with a friend), what happens if the examiner refuses your first argument?", null, listOf("Pivot smoothly with a counter-argument or compromise", "Stop speaking", "Switch to English", "Repeat the exact same sentence"), 0, "Section B tests interactive persuasion and adaptability."),
                        AssessmentQuestion("b2_u3_l2_q5", QuestionKind.FILL_BLANK, "Ask about terms politely: « Quelles sont les ___ d'annulation en cas d'imprévu ? »", null, listOf("modalités", "échelles", "pénuries", "dérives"), 0, "Modalités = terms/conditions."),
                        AssessmentQuestion("b2_u3_l2_q6", QuestionKind.MULTIPLE_CHOICE, "In TEF Speaking Section B, what register should you use with the friend?", null, listOf("Tu (warm conversational register)", "Vous throughout", "Archaic royal plural", "Silent gestures"), 0, "Section B is usually a friend/close colleague → natural 'tu'."),
                        AssessmentQuestion("b2_u3_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the compromise proposal:", "Si le tarif te semble élevé, on pourrait partager les frais à deux !", listOf("Offering to split the cost as a compromise.", "Cancelling the activity.", "Demanding a full refund.", "Insulting the venue."), 0, "Partager les frais = split expenses."),
                        AssessmentQuestion("b2_u3_l2_q8", QuestionKind.FILL_BLANK, "Signpost agreement + pivot: « ___, c'est exactement pour cela que je t'en parle ! »", null, listOf("Justement", "Malgré", "Quoique", "Hélas"), 0, "Justement = precisely / that's the exact point!")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u3_l3",
                    unitId = "b2_u3",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "TCF Tâche 3 Synthesis Blueprint",
                    subtitle = "Compare 2 viewpoints objectively + defend yours",
                    xpReward = 80,
                    plumeReward = 30,
                    studyCards = listOf(
                        StudyCard("Ces deux documents traitent d'un enjeu majeur : ...", "Both documents address a major issue: ...", "/œ̃.n‿ɑ̃.ʒø ma.ʒœʁ/", "Start TCF EE Tâche 3 by naming the shared theme cleanly."),
                        StudyCard("Tandis que le premier souligne..., le second met en garde contre...", "Whereas the first highlights..., the second warns against...", "/tɑ̃.di kə/", "Tandis que / alors que contrast two positions without copying text verbatim!"),
                        StudyCard("Quant à moi, j'estime qu'une approche hybride s'impose.", "As for me, I consider that a hybrid approach is needed.", "/kɑ̃.t‿a mwa/", "Paraphrase the 2 texts in part 1, then give your personal stance in part 2."),
                        StudyCard("Selon le premier auteur, cette tendance s'avère bénéfique.", "According to the first author, this trend proves beneficial.", "/sa.vɛʁ be.ne.fik/", "S'avérer = turn out to be (clean paraphrase verb)."),
                        StudyCard("À l'inverse, le second texte pointe du doigt les risques sociaux.", "Conversely, the second text points out social risks.", "/a lɛ̃.vɛʁs/", "À l'inverse / au contraire introduces the opposing document cleanly."),
                        StudyCard("En somme, les avis divergent quant aux solutions à adopter.", "In summary, opinions diverge on the solutions to adopt.", "/di.vɛʁʒ/", "Diverger quant à = differ regarding."),
                        StudyCard("Pour ma part, je nuancerais ce propos en rappelant que...", "For my part, I would qualify this claim by recalling that...", "/puʁ ma paʁ/", "Nuancer un propos = show mature B2–C1 analytical thinking."),
                        StudyCard("Plutôt que d'opposer les deux modèles, il faudrait les combiner.", "Rather than pitting both models against each other, we should combine them.", "/ply.to kə dɔ.po.ze/", "Plutôt que de + infinitive creates persuasive synthesis conclusions.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "What is a major scoring mistake in TCF EE Tâche 3?", null, listOf("Copying entire sentences verbatim from the two source texts", "Paraphrasing both texts objectively", "Using connectors like tandis que", "Stating a clear personal opinion at the end"), 0, "Examiners penalize copying; always reformulate in your own words."),
                        AssessmentQuestion("b2_u3_l3_q2", QuestionKind.FILL_BLANK, "Contrast two articles: « ___ le texte A loue cette innovation, le texte B s'inquiète de ses dérives. »", null, listOf("Tandis que", "Grâce à", "Par conséquent", "C'est pourquoi"), 0, "Tandis que = whereas."),
                        AssessmentQuestion("b2_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the TCF Tâche 3 oral conclusion:", "En somme, tout dépend de l'encadrement pédagogique offert aux élèves.", listOf("In summary, everything depends on the educational guidance given to students.", "Technology must be banned everywhere.", "Students prefer paper dictionaries.", "Parents refuse to help."), 0, "Nuanced conditional summary fits B2–C1."),
                        AssessmentQuestion("b2_u3_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What score/band unlocks Canada Express Entry (IRCC) bilingual points?", null, listOf("NCLC 7+ (CEFR B2 across all 4 skills)", "NCLC 3 (A2)", "NCLC 4 only", "Reading only"), 0, "NCLC 7 across CE, CO, EE, and EO is the key B2 benchmark."),
                        AssessmentQuestion("b2_u3_l3_q5", QuestionKind.FILL_BLANK, "Introduce opposing camp: « ___ l'inverse, le second auteur redoute une perte d'autonomie. »", null, listOf("À", "De", "En", "Par"), 0, "Fixed phrase: À l'inverse = conversely."),
                        AssessmentQuestion("b2_u3_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Translate « pointer du doigt » in an essay:", null, listOf("To pinpoint / highlight critically", "To touch a screen", "To sign a contract", "To agree enthusiastically"), 0, "Pointer du doigt = point out / criticize."),
                        AssessmentQuestion("b2_u3_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the synthesis opening:", "Les deux articles abordent la question du travail hybride sous des angles opposés.", listOf("Both articles tackle hybrid work from opposing perspectives.", "Both authors agree 100% on remote work.", "Neither article mentions jobs.", "Hybrid work is illegal."), 0, "Sous des angles opposés = from opposite angles."),
                        AssessmentQuestion("b2_u3_l3_q8", QuestionKind.FILL_BLANK, "Avoid false binary: « ___ que d'interdire ces outils, formons le public à leur usage. »", null, listOf("Plutôt", "Mieux", "Autant", "Certes"), 0, "Plutôt que de + infinitive = rather than.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u3_l4",
                    unitId = "b2_u3",
                    cefr = CefrLevel.B2,
                    orderInUnit = 4,
                    title = "Business Negotiation & Formal Letters",
                    subtitle = "Devis, délai, réclamation, suite à notre entretien",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Suite à notre entretien, veuillez trouver ci-joint le devis.", "Following our meeting, please find attached the quote.", "/vø.je tʁu.ve si ʒwɛ̃/", "Veuillez trouver ci-joint = please find attached (standard business email)."),
                        StudyCard("Le fournisseur s'est engagé à respecter les délais convenus.", "The supplier committed to meeting agreed deadlines.", "/de.lɛ kɔ̃.və.ny/", "Respecter les délais = meet deadlines; proroger = extend."),
                        StudyCard("Nous sollicitons un dédommagement pour ce préjudice.", "We request compensation for this loss/harm.", "/de.dɔ.maʒ.mɑ̃/", "Polite formal claims use solliciter / dédommagement / préjudice."),
                        StudyCard("Dans l'attente de votre retour, je reste à votre disposition.", "Awaiting your reply, I remain at your disposal.", "/ɑ̃ lɑ.tɑ̃t də/", "Polite closing before the final 'Je vous prie d'agréer...'."),
                        StudyCard("Pourriez-vous reconsidérer votre proposition tarifaire ?", "Could you reconsider your pricing proposal?", "/tʁa.ʁi.fɛʁ/", "Conditionnel politesse softens tough price negotiations."),
                        StudyCard("Faute de réponse sous huitaine, nous saisirons le médiateur.", "Failing a reply within 8 days, we will contact the ombudsman.", "/su ɥi.tɛn/", "Sous huitaine = within one week/8 days (classic administrative phrasing)."),
                        StudyCard("L'accord a été conclu à l'amiable entre les partenaires.", "The agreement was reached amicably between partners.", "/a la.mjabl/", "Régler un litige à l'amiable = settle a dispute out of court."),
                        StudyCard("Veuillez noter le changement de calendrier ci-dessous.", "Please note the schedule change below.", "/si də.su/", "Ci-joint (attached), ci-dessus (above), ci-dessous (below).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l4_q1", QuestionKind.FILL_BLANK, "Standard attachment phrase: « Veuillez trouver ___ mon CV actualisé. »", null, listOf("ci-joint", "dedans", "avec ici", "à côté"), 0, "Ci-joint = enclosed/attached."),
                        AssessmentQuestion("b2_u3_l4_q2", QuestionKind.MULTIPLE_CHOICE, "What is « un devis » in a service request?", null, listOf("An itemized price quote / estimate", "A refund check", "A warning notice", "A resume"), 0, "Demander un devis = request an estimate."),
                        AssessmentQuestion("b2_u3_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal voicemail:", "Suite à notre échange téléphonique, je vous confirme notre accord sur les nouveaux délais de livraison.", listOf("Following our call, confirming agreement on the new delivery timelines.", "Cancelling the order immediately.", "Refusing the delivery address.", "Asking for a job interview."), 0, "Suite à notre échange = following our conversation."),
                        AssessmentQuestion("b2_u3_l4_q4", QuestionKind.MULTIPLE_CHOICE, "What does « à l'amiable » mean?", null, listOf("Amicably / out-of-court settlement", "Expensively", "Publicly in the press", "Aggressively"), 0, "Régler à l'amiable = resolve amicably."),
                        AssessmentQuestion("b2_u3_l4_q5", QuestionKind.FILL_BLANK, "Polite escalation: « Je ___ un remboursement partiel compte tenu du retard. »", null, listOf("sollicite", "exige violemment", "crie", "laisse"), 0, "Solliciter = respectfully request."),
                        AssessmentQuestion("b2_u3_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « sous huitaine » in formal letters:", null, listOf("Within about a week (8 days)", "Under eight euros", "At 8 PM tonight", "In eight months"), 0, "Formal deadline expression."),
                        AssessmentQuestion("b2_u3_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the negotiation counter-offer:", "Nous sommes prêts à consentir une remise de dix pour cent si le contrat porte sur deux ans.", listOf("Offering a 10% discount in exchange for a two-year contract.", "Raising prices by 10%.", "Shortening the contract to two months.", "Ending the partnership."), 0, "Consentir une remise = grant a discount."),
                        AssessmentQuestion("b2_u3_l4_q8", QuestionKind.FILL_BLANK, "Complete the closing: « Dans l'___ de votre réponse, je vous prie d'agréer mes salutations. »", null, listOf("attente", "urgence", "absence", "suite"), 0, "Dans l'attente de votre réponse = looking forward to your reply.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u3_l5",
                    unitId = "b2_u3",
                    cefr = CefrLevel.B2,
                    orderInUnit = 5,
                    title = "Complex Logical Connectors",
                    subtitle = "Dès lors, faute de, de ce fait, en dépit de",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Faute de moyens financiers, le chantier a été reporté.", "For lack of financial means, construction was postponed.", "/fot də/", "Faute de + noun (no article!) = due to a lack of."),
                        StudyCard("Les données manquent ; dès lors, toute conclusion serait hâtive.", "Data are lacking; therefore, any conclusion would be premature.", "/dɛ lɔʁ/", "Dès lors = consequently / from then on (polished B2/C1 connector)."),
                        StudyCard("En dépit des obstacles, la chercheuse a poursuivi ses travaux.", "In spite of obstacles, the researcher continued her work.", "/ɑ̃ de.pi de/", "En dépit de + noun = formal synonym of malgré."),
                        StudyCard("De ce fait, la fréquentation des musées a bondi.", "As a result, museum attendance surged.", "/də sə fɛ/", "De ce fait = consequently / because of this fact."),
                        StudyCard("Étant donné la conjoncture, restons prudents.", "Given the economic climate, let's stay cautious.", "/e.tɑ̃ dɔ.ne/", "Étant donné + noun = given (remains invariable before the noun)."),
                        StudyCard("Autrement dit, il s'agit d'un changement structurel.", "In other words, it is a structural shift.", "/o.tʁə.mɑ̃ di/", "Autrement dit / c'est-à-dire clarifies complex arguments smoothly."),
                        StudyCard("À défaut d'un accord écrit, la clause reste caduque.", "In the absence of a written agreement, the clause is void.", "/a de.fo dœ̃/", "À défaut de = failing / in the absence of."),
                        StudyCard("Si bien que le projet a dû être entièrement repensé.", "With the result that the project had to be completely redesigned.", "/si bjɛ̃ kə/", "Si bien que + indicative introduces a concrete consequence.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l5_q1", QuestionKind.FILL_BLANK, "No article after faute de: « ___ temps, je n'ai pu achever la lecture. »", null, listOf("Faute de", "Faute du", "Grâce de", "En dépit du"), 0, "Faute de + bare noun = for lack of."),
                        AssessmentQuestion("b2_u3_l5_q2", QuestionKind.MULTIPLE_CHOICE, "Which connector means 'In spite of' (+ noun)?", null, listOf("En dépit de", "De ce fait", "Dès lors", "Autrement dit"), 0, "En dépit de = malgré (formal)."),
                        AssessmentQuestion("b2_u3_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the causal chain:", "Les subventions ont chuté ; de ce fait, plusieurs festivals ont réduit leur programmation.", listOf("Subsidies fell; as a result, several festivals cut their lineups.", "Festivals expanded despite zero funding.", "Subsidies doubled this summer.", "Audiences cancelled festivals."), 0, "De ce fait = consequently / as a result."),
                        AssessmentQuestion("b2_u3_l5_q4", QuestionKind.FILL_BLANK, "Meaning 'In other words': « ___, cette réforme demande du temps. »", null, listOf("Autrement dit", "En dépit", "Faute de", "À défaut"), 0, "Autrement dit = in other words."),
                        AssessmentQuestion("b2_u3_l5_q5", QuestionKind.MULTIPLE_CHOICE, "What does « à défaut de » mean?", null, listOf("Failing / in the absence of", "Because of a flaw in", "In spite of everything", "According to"), 0, "À défaut de = for want of / failing X."),
                        AssessmentQuestion("b2_u3_l5_q6", QuestionKind.FILL_BLANK, "Consequence: « Le train avait une heure de retard, ___ nous avons raté la correspondance. »", null, listOf("si bien que", "bien que", "à moins que", "quoique"), 0, "Si bien que = with the result that (+ indicative)."),
                        AssessmentQuestion("b2_u3_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to the opening premise:", "Étant donné la baisse démographique, certaines écoles fusionnent.", listOf("Given the demographic decline, some schools are merging.", "Schools are expanding rapidly.", "Demographics are rising everywhere.", "No schools closed."), 0, "Étant donné = given."),
                        AssessmentQuestion("b2_u3_l5_q8", QuestionKind.MULTIPLE_CHOICE, "Choose the formal synonym for 'donc / par conséquent':", null, listOf("Dès lors / De ce fait", "En dépit de", "Malgré cela", "Tandis que"), 0, "Dès lors and de ce fait both express formal logical consequence.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u3_rev_1", QuestionKind.FILL_BLANK, "Concession: « ___, les coûts initiaux sont élevés ; ___, les économies à long terme sont réelles. »", null, listOf("Certes / néanmoins", "Donc / parce que", "Malgré / grâce", "Si / alors"), 0, "Certes ... néanmoins balances concession and rebuttal."),
                AssessmentQuestion("b2_u3_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which NCLC level unlocks Canada Express Entry (NCLC 7+)?", null, listOf("CEFR B2", "CEFR A1", "CEFR A2", "Only C2"), 0, "NCLC 7 maps to CEFR B2."),
                AssessmentQuestion("b2_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the TCF synthesis:", "Alors que certains redoutent une perte de lien social, d'autres y voient un gain d'autonomie.", listOf("Whereas some fear loss of social connection, others see a gain in autonomy.", "Everyone fears losing autonomy.", "Social media replaced workplaces.", "Autonomy decreased sharply."), 0, "Alors que contrasts the two camps cleanly."),
                AssessmentQuestion("b2_u3_rev_4", QuestionKind.FILL_BLANK, "Complete the polite TEF Section A opener: « Je vous appelle afin ___ des renseignements. »", null, listOf("d'obtenir", "que j'obtiens", "pour obtenir à", "d'obtenant"), 0, "Afin de + infinitive = in order to obtain."),
                AssessmentQuestion("b2_u3_rev_5", QuestionKind.MULTIPLE_CHOICE, "Best rule for TCF EE Tâche 3:", null, listOf("Reformulate both viewpoints neutrally, then argue your personal position", "Copy quotes word for word without opinion", "Write only 20 words", "Ignore Document 2"), 0, "Part 1 synthesis (rephrased) + Part 2 personal stance."),
                AssessmentQuestion("b2_u3_rev_6", QuestionKind.FILL_BLANK, "Complete: « ___ d'accord écrit, le devis initial fait foi. » (In absence of)", null, listOf("À défaut", "En dépit", "Faute", "De ce fait"), 0, "À défaut d'accord = lacking an agreement."),
                AssessmentQuestion("b2_u3_rev_7", QuestionKind.MULTIPLE_CHOICE, "Business email phrase meaning 'Please find attached':", null, listOf("Veuillez trouver ci-joint...", "Merci beaucoup ci-dedans...", "Prenez le papier...", "Voici mon texte là."), 0, "Veuillez trouver ci-joint."),
                AssessmentQuestion("b2_u3_rev_8", QuestionKind.FILL_BLANK, "Complete: « ___ preuve du contraire, la réunion est maintenue. » (Lacking)", null, listOf("Faute de", "De ce fait", "Tandis que", "Autrement dit"), 0, "Faute de preuve du contraire = absent proof to the contrary.")
            )
        ),
        CurriculumUnit(
            id = "b2_u4",
            cefr = CefrLevel.B2,
            orderInLevel = 4,
            title = "Unit 18 • Nuance, Verbal Forms & B2 Capstone (NCLC 8+)",
            description = "Master verb prepositions, participe présent vs adjectif verbal, idioms & trend analysis.",
            trophyTitle = "B2 Diplôme d'Honneur",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u4_l1",
                    unitId = "b2_u4",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Prepositional Verb Regimes",
                    subtitle = "Tenir à, songer à, douter de, se passer de",
                    xpReward = 78,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Je tiens à vous remercier pour votre diligence.", "I want/make a point to thank you for your diligence.", "/ʒə tjɛ̃.z‿a/", "Tenir à + noun/infinitive = care about / insist on (replaced by 'y')."),
                        StudyCard("Nous songeons à déménager en province.", "We are considering moving outside the capital.", "/nu sɔ̃.ʒɔ̃.z‿a/", "Songer à / envisager de (notice à vs de contrast!)."),
                        StudyCard("On peut difficilement se passer d'internet aujourd'hui.", "One can hardly do without the internet today.", "/sə pa.se də/", "Se passer de = do without (replaced by 'en': s'en passer)."),
                        StudyCard("Il s'agit d'un problème complexe. / Il s'agit de réagir.", "It is a question of a complex problem / We must act.", "/il sa.ʒi də/", "Il s'agit de + noun or infinitive—always impersonal 'il'."),
                        StudyCard("Elle doute de la fiabilité de cette source.", "She doubts the reliability of this source.", "/dut də/", "Douter de (doubt X) vs se douter de (suspect/have an inkling of X)!"),
                        StudyCard("Ce projet aboutira à une baisse des émissions.", "This project will lead to lower emissions.", "/a.bu.ti.ʁa a/", "Aboutir à = result in / culminate in."),
                        StudyCard("Nous avons réussi à convaincre le jury.", "We succeeded in convincing the jury.", "/ʁe.y.si a/", "Réussir À + infinitive (never 'réussir de'!)."),
                        StudyCard("Les syndicats renoncent à leur préavis de grève.", "Unions are dropping their strike notice.", "/ʁə.nɔ̃s a/", "Renoncer À = give up on / renounce.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u4_l1_q1", QuestionKind.FILL_BLANK, "Pick the right preposition: « Je tiens ___ souligner ce point essentiel. »", null, listOf("à", "de", "pour", "sur"), 0, "Tenir À + infinitive = make a point of."),
                        AssessmentQuestion("b2_u4_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Contrast « douter de » vs « se douter de »:", null, listOf("douter de = doubt; se douter de = suspect / expect", "They mean the exact opposite", "se douter takes à", "douter takes no preposition"), 0, "Je m'en doutais = I suspected as much!"),
                        AssessmentQuestion("b2_u4_l1_q3", QuestionKind.FILL_BLANK, "Pronoun test: « Le café ? Je ne peux pas m'___ passer le matin ! »", null, listOf("en", "y", "le", "lui"), 0, "Se passer DE → en."),
                        AssessmentQuestion("b2_u4_l1_q4", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Ces négociations ont fini par aboutir à un compromis historique.", listOf("These talks eventually resulted in a historic compromise.", "Negotiations collapsed without agreement.", "Talks haven't started yet.", "Only one side signed."), 0, "Aboutir à = lead to / culminate in."),
                        AssessmentQuestion("b2_u4_l1_q5", QuestionKind.FILL_BLANK, "Fix the classic error: « Nous avons enfin réussi ___ obtenir le contrat. »", null, listOf("à", "de", "pour", "en"), 0, "Réussir À + infinitive."),
                        AssessmentQuestion("b2_u4_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « renoncer à »:", null, listOf("To give up / abandon", "To restart eagerly", "To advertise", "To postpone briefly"), 0, "Renoncer à = give up on."),
                        AssessmentQuestion("b2_u4_l1_q7", QuestionKind.FILL_BLANK, "Impersonal structure: « Avant tout, il ___ de vérifier nos sources. »", null, listOf("s'agit", "est agi", "agit", "fait"), 0, "Il s'agit de + inf = it's a matter of."),
                        AssessmentQuestion("b2_u4_l1_q8", QuestionKind.LISTENING_CHOICE, "Listen to the plans:", "Depuis quelques mois, nous songeons sérieusement à ouvrir une succursale à Nantes.", listOf("For a few months, we've been seriously considering opening a branch in Nantes.", "We closed our Nantes branch last month.", "We refuse to expand outside Paris.", "Nantes rejected our permit."), 0, "Songer à = think about / consider.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u4_l2",
                    unitId = "b2_u4",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "Participe Présent vs Adjectif Verbal",
                    subtitle = "Fatiguant / fatigant, convainquant / convaincant",
                    xpReward = 78,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Le participe présent est INVARIABLE : Des arguments convainquant le jury.", "Present participle is invariable (takes a direct object!).", "/kɔ̃.vɛ̃.kɑ̃/", "Verb action + direct object → invariable participle (-quant, -guant)."),
                        StudyCard("L'adjectif verbal S'ACCORDE : Des arguments convaincants.", "Verbal adjective agrees in gender and number!", "/kɔ̃.vɛ̃.kɑ̃/", "Quality/state without object → spelling shifts: convaincant(s), fatigant(e), différent(e)!"),
                        StudyCard("Un travail fatiguant les yeux vs Un trajet fatigant.", "Work tiring the eyes vs A tiring commute.", "/fa.ti.ɡɑ̃/", "Fatiguant (participle, keeps 'u') vs fatigant (adjective, drops 'u')."),
                        StudyCard("Les étudiants parlant français sont prioritaires.", "Students speaking French have priority.", "/paʁ.lɑ̃/", "Replaces 'qui parlent français' cleanly in formal writing!"),
                        StudyCard("Étant donné son expérience, elle dirigera l'équipe.", "Given her experience, she will lead the team.", "/e.tɑ̃ dɔ.ne/", "Note: if placed AFTER the noun ('l'expérience étant donnée'), it agrees!"),
                        StudyCard("Négligeant les avis (participle) vs Une attitude négligente (adj).", "Neglecting advice vs A careless attitude.", "/ne.ɡli.ʒɑ̃/", "-geant (participle) vs -gent (adjective)!"),
                        StudyCard("Précédant la crise vs L'année précédente.", "Preceding the crisis vs The previous year.", "/pʁe.se.dɑ̃/", "-ant (participle) vs -ent (adjective)."),
                        StudyCard("Savoir / Être / Avoir irregulars: sachant, étant, ayant.", "Knowing, being, having.", "/sa.ʃɑ̃/", "Never *savant or *étayant for present participles!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u4_l2_q1", QuestionKind.FILL_BLANK, "Adjective agreement: « Ce fut une journée très ___. » (tiring)", null, listOf("fatigante", "fatiguante", "fatigant", "fatiguant"), 0, "Verbal adjective agrees feminine & drops u → fatigante."),
                        AssessmentQuestion("b2_u4_l2_q2", QuestionKind.FILL_BLANK, "Verb participle + object: « Ce sont des preuves ___ même les sceptiques. »", null, listOf("convainquant", "convaincantes", "convaincants", "convainquante"), 0, "Has direct object 'même les sceptiques' → invariable participe présent convainquant."),
                        AssessmentQuestion("b2_u4_l2_q3", QuestionKind.MULTIPLE_CHOICE, "Spot the verbal adjective:", null, listOf("Des résultats excellents", "Un élève excellant en maths", "Une équipe négligeant les règles", "Les voyageurs partant tôt"), 0, "Excellents agrees plural and ends in -ent."),
                        AssessmentQuestion("b2_u4_l2_q4", QuestionKind.FILL_BLANK, "Replace 'qui habitent à Lyon': « Les candidats ___ à Lyon recevront le colis. »", null, listOf("habitant", "habitants", "habitantes", "en habitant"), 0, "Replaces qui habitent → invariable participe présent habitant."),
                        AssessmentQuestion("b2_u4_l2_q5", QuestionKind.MULTIPLE_CHOICE, "Irregular present participle of 'savoir':", null, listOf("sachant", "savant", "sachant que pas", "su"), 0, "Savoir → sachant (as in 'sachant que...')."),
                        AssessmentQuestion("b2_u4_l2_q6", QuestionKind.LISTENING_CHOICE, "Listen to the formal hiring criteria:", "Nous recherchons une candidate parlant couramment trois langues et maîtrisant Excel.", listOf("Seeking a female candidate fluent in three languages and proficient in Excel.", "Seeking someone who speaks one language.", "Only men may apply.", "Excel isn't needed."), 0, "Parlant and maîtrisant remain invariable."),
                        AssessmentQuestion("b2_u4_l2_q7", QuestionKind.FILL_BLANK, "Contrast -ant vs -ent: « Nous avons eu des discussions ___ mais ___. » (different / enriching)", null, listOf("différentes / enrichissantes", "différant / enrichissant", "différente / enrichissante", "différant / enrichissantes"), 0, "Both are adjectives agreeing with discussions (f.pl)."),
                        AssessmentQuestion("b2_u4_l2_q8", QuestionKind.MULTIPLE_CHOICE, "Which spelling correctly pairs with 'une preuve' as an adjective?", null, listOf("une preuve convaincante", "une preuve convainquante", "une preuve convainquant", "une preuve convaincant"), 0, "Adjective drops 'u' and takes 'e' → convaincante.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u4_l3",
                    unitId = "b2_u4",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "Workplace & Persuasion Idioms",
                    subtitle = "Mettre la barre haut, faire d'une pierre deux coups",
                    xpReward = 78,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Le télétravail permet de faire d'une pierre deux coups.", "Remote work kills two birds with one stone.", "/fɛʁ dyn pjɛʁ dø ku/", "Lit. 'hit twice with one stone'—ideal for TEF Section B!"),
                        StudyCard("Nous avons mis les bouchées doubles pour respecter le délai.", "We worked twice as hard to meet the deadline.", "/bu.ʃe dubl/", "Mettre les bouchées doubles = double one's efforts."),
                        StudyCard("Cette entreprise part du bon pied en 2026.", "This company is getting off on the right foot.", "/paʁ dy bɔ̃ pje/", "Partir du bon pied = start off well."),
                        StudyCard("Il ne faut pas jeter l'éponge au premier obstacle.", "We mustn't throw in the towel at the first obstacle.", "/ʒə.te le.pɔ̃ʒ/", "Jeter l'éponge = give up (boxing metaphor)."),
                        StudyCard("On tourne en rond depuis une heure sans décider.", "We've been going in circles for an hour without deciding.", "/tuʁ.ne ɑ̃ ʁɔ̃/", "Tourner en rond = spin one's wheels."),
                        StudyCard("Gardons les pieds sur terre devant ces promesses.", "Let's stay grounded/realistic facing these promises.", "/le pje syʁ tɛʁ/", "Avoir les pieds sur terre = be realistic and practical."),
                        StudyCard("Ce projet tient vraiment la route.", "This project truly holds water / is solid.", "/tjen la ʁut/", "Tenir la route = be solid, well-argued, viable."),
                        StudyCard("Elle a su tirer son épingle du jeu lors de l'entretien.", "She managed to come out on top / shine during the interview.", "/ti.ʁe sɔ̃.n‿e.pɛ̃ɡl/", "Tirer son épingle du jeu = come through skillfully.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u4_l3_q1", QuestionKind.MULTIPLE_CHOICE, "What does « faire d'une pierre deux coups » mean?", null, listOf("Achieve two goals with one action", "Break two stones", "Fail twice in a row", "Delay a project"), 0, "Kill two birds with one stone."),
                        AssessmentQuestion("b2_u4_l3_q2", QuestionKind.FILL_BLANK, "Don't give up: « Malgré les critiques, il refuse de jeter ___ . »", null, listOf("l'éponge", "la pierre", "le pied", "la route"), 0, "Jeter l'éponge = throw in the towel."),
                        AssessmentQuestion("b2_u4_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the manager's praise:", "Grâce à son sang-froid, Nadia a su tirer son épingle du jeu face à un client difficile.", listOf("Thanks to her composure, Nadia handled the difficult client brilliantly.", "Nadia resigned after the meeting.", "The client complained loudly.", "Nadia lost her calm."), 0, "Tirer son épingle du jeu = handle a tricky situation with skill."),
                        AssessmentQuestion("b2_u4_l3_q4", QuestionKind.MULTIPLE_CHOICE, "If a proposal « tient la route », it:", null, listOf("Is solid, realistic, and well-reasoned", "Involves highway paving", "Is failing quickly", "Must be deleted"), 0, "Tenir la route = hold up well."),
                        AssessmentQuestion("b2_u4_l3_q5", QuestionKind.FILL_BLANK, "Work twice as hard: « Il va falloir mettre les ___ doubles cette semaine ! »", null, listOf("bouchées", "pierres", "épingles", "terres"), 0, "Mettre les bouchées doubles = double one's effort."),
                        AssessmentQuestion("b2_u4_l3_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « tourner en rond » in a meeting:", null, listOf("Making no progress / going in circles", "Dancing happily", "Taking turns smoothly", "Signing quickly"), 0, "Tourner en rond = go around in circles."),
                        AssessmentQuestion("b2_u4_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the advice:", "Ton idée est ambitieuse, mais gardons les pieds sur terre concernant le budget.", listOf("Your idea is ambitious, yet let's stay grounded regarding the budget.", "The budget is unlimited.", "Let's fly to a conference.", "Drop the project immediately."), 0, "Garder les pieds sur terre = stay realistic."),
                        AssessmentQuestion("b2_u4_l3_q8", QuestionKind.FILL_BLANK, "Start well: « Grâce à cette formation, vous partez ___ bon pied. »", null, listOf("du", "au", "par", "avec"), 0, "Partir du bon pied = start off on the right foot.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u4_l4",
                    unitId = "b2_u4",
                    cefr = CefrLevel.B2,
                    orderInUnit = 4,
                    title = "Analyzing Graphs, Trends & Stats",
                    subtitle = "En hausse, chuter, stagner, franchir un seuil",
                    xpReward = 78,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Le nombre d'abonnés a grimpé en flèche (+35 %).", "Subscriber numbers skyrocketed (+35%).", "/ɡʁɛ̃.pe ɑ̃ flɛʃ/", "Grimper en flèche / connaître une hausse fulgurante = spike sharply."),
                        StudyCard("Les ventes ont chuté brutalement au troisième trimestre.", "Sales plummeted sharply in the third quarter.", "/ʃy.te/", "Chuter / dégringoler / s'effondrer = drop steeply."),
                        StudyCard("La courbe a stagné autour de 12 % pendant cinq ans.", "The curve plateaued around 12% for five years.", "/staɡ.ne/", "Stagner / se stabiliser = remain flat/steady."),
                        StudyCard("Une légère embellie se dessine depuis janvier.", "A slight improvement/upturn has been emerging since January.", "/ɑ̃.be.li/", "Embellie = upturn/bright spell (economy & weather)."),
                        StudyCard("La part des énergies vertes a franchi le seuil des 40 %.", "Green energy's share crossed the 40% threshold.", "/fʁɑ̃.ʃiʁ lə sœj/", "Franchir un seuil / dépasser un plafond = pass a threshold."),
                        StudyCard("En moyenne, un foyer sur trois déclare trier ses déchets.", "On average, one in three households reports sorting waste.", "/œ̃ fwa.je syʁ tʁwa/", "Fractions in speech: la moitié (1/2), le tiers (1/3), le quart (1/4), trois quarts (3/4)."),
                        StudyCard("L'écart entre les deux tranches d'âge s'est creusé.", "The gap between the two age groups widened.", "/sɛ kʁø.ze/", "Un écart se creuse (widens) vs se réduit (narrows)."),
                        StudyCard("Ces chiffres témoignent d'une évolution contrastée.", "These figures reflect a mixed/contrasting evolution.", "/te.mwaɲ/", "Témoigner de / refléter = reflect/indicate (for DALF/DELF/TCF graph analysis!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u4_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Which verb describes a flat, unchanged graph line?", null, listOf("Stagner", "Bondir", "Chuter", "S'effondrer"), 0, "Stagner = stagnate/remain flat."),
                        AssessmentQuestion("b2_u4_l4_q2", QuestionKind.FILL_BLANK, "Sharp drop: « La fréquentation a ___ de moitié en hiver. »", null, listOf("chuté", "grimpé", "franchi", "creusé"), 0, "Chuter de moitié = drop by half."),
                        AssessmentQuestion("b2_u4_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the economic briefing:", "Après une baisse marquée en avril, le secteur touristique connaît une nette embellie cet été.", listOf("After a drop in April, tourism is seeing a clear upturn this summer.", "Tourism collapsed this summer.", "Prices stayed identical all year.", "Tourists stopped visiting in April forever."), 0, "Une nette embellie = a clear recovery/upturn."),
                        AssessmentQuestion("b2_u4_l4_q4", QuestionKind.FILL_BLANK, "Complete: « La ville a ___ le seuil symbolique du million d'habitants. »", null, listOf("franchi", "stagné", "chuté", "écarté"), 0, "Franchir un seuil = cross a threshold."),
                        AssessmentQuestion("b2_u4_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What does « l'écart s'est creusé » mean?", null, listOf("The gap has widened", "The gap disappeared", "Numbers stayed equal", "Charts were lost"), 0, "Creuser un écart = widen a gap."),
                        AssessmentQuestion("b2_u4_l4_q6", QuestionKind.FILL_BLANK, "Match the fraction: « Près des trois ___ des répondants (75 %) soutiennent le projet. »", null, listOf("quarts", "tiers", "moitiés", "dixièmes"), 0, "Trois quarts = 3/4 = 75%."),
                        AssessmentQuestion("b2_u4_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the data commentary:", "Les ventes de vélos électriques ont grimpé en flèche, tandis que celles des scooters reculaient.", listOf("E-bike sales skyrocketed while scooter sales declined.", "Both scooters and e-bikes declined.", "Sales stayed unchanged.", "E-bikes cost twice as much."), 0, "Grimper en flèche = shoot up; reculer = pull back/decline."),
                        AssessmentQuestion("b2_u4_l4_q8", QuestionKind.MULTIPLE_CHOICE, "Formal verb meaning 'These data reflect/demonstrate...':", null, listOf("Ces données témoignent d'une...", "Ces données crient une...", "Ces données dorment...", "Ces données cachent..."), 0, "Témoigner de = give evidence of / reflect.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u4_l5",
                    unitId = "b2_u4",
                    cefr = CefrLevel.B2,
                    orderInUnit = 5,
                    title = "NCLC 7+ Calibration & B2→C1 Bridge",
                    subtitle = "Timing, pitfall checks & upgrading syntax",
                    xpReward = 80,
                    plumeReward = 32,
                    studyCards = listOf(
                        StudyCard("Au TEF/TCF, ne laissez aucune question vide : pas de pénalité négative !", "Zero negative marking—never leave an item blank on CO/CE.", "/o.kyn kes.tjɔ̃/", "Current TEF Canada & TCF award 0 for wrong or blank answers—always guess smartly!"),
                        StudyCard("Remplacez « il y a beaucoup de gens qui » par « nombreux sont ceux qui ».", "Upgrade filler openings to crisp formal inversion/phrases.", "/nɔ̃.bʁø sɔ̃ sø ki/", "Simple C1 syntax upgrade for instant essay & oral polish!"),
                        StudyCard("Évitez les anglicismes : 'actuellement' ≠ 'en fait' ; 'supporter' ≠ 'soutenir'.", "Avoid faux amis like actuellement, supporter, éventuellement, assister.", "/ɑ̃ fɛ/ • /su.tə.niʁ/", "Supporter = put up with/tolerate; soutenir = support!"),
                        StudyCard("Relisez toujours 3 points : accords, pronoms relatifs (dont/où), subjonctif.", "Always proofread 3 traps: agreement, relatives, subjunctive.", "/a.kɔʁ/", "Three minutes of checking eliminates 70% of B2 grammar slips."),
                        StudyCard("Variez les verbes d'opinion : estimer, considérer, soutenir, déplorer.", "Replace repetitive 'je pense que' with varied B2–C1 verbs.", "/de.plɔ.ʁe/", "Estimer / considérer / déplorer showcase lexical richness."),
                        StudyCard("Structurez vos réponses orales : Thèse → 2 Arguments + Exemples → Synthèse.", "Structure oral arguments cleanly: Stance → 2 Proofs → Wrap-up.", "/tɛz/", "Signposting verbally guides the examiner cleanly through your reasoning."),
                        StudyCard("Vérifiez les faux amis : 'éventuellement' = possibly; 'en fin de compte' = eventually.", "False friend alert: éventuellement means possibly/if needed!", "/e.vɑ̃.tɥɛl.mɑ̃/", "Use 'finalement' or 'à terme' for 'eventually'."),
                        StudyCard("Cap sur le C1 : maîtrise stylistique, concession fine et lexique académique.", "Next stop C1: stylistic mastery, nuanced concession & academic lexis.", "/kap syʁ lə se œ̃/", "Passing Unit 18 proves readiness for DALF C1 & NCLC 9–12!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u4_l5_q1", QuestionKind.MULTIPLE_CHOICE, "Fix the faux ami: 'We support this community initiative.'", null, listOf("Nous soutenons cette initiative.", "Nous supportons cette initiative avec joie.", "Nous assistons cette initiative.", "Nous demandons cette initiative."), 0, "Soutenir = support/back; supporter = tolerate/endure."),
                        AssessmentQuestion("b2_u4_l5_q2", QuestionKind.FILL_BLANK, "Upgrade 'Il y a beaucoup de citoyens qui...' to formal B2/C1:", null, listOf("Nombreux sont les citoyens qui", "Beaucoup des citoyens qui", "Plein de gens qui", "Il y a énormément de personnes qui"), 0, "Nombreux sont + noun + qui elevates register immediately."),
                        AssessmentQuestion("b2_u4_l5_q3", QuestionKind.MULTIPLE_CHOICE, "What does « éventuellement » actually mean in French?", null, listOf("Possibly / if the occasion arises", "Finally / in the end", "Currently", "Obviously"), 0, "For 'eventually', say finalement / à terme."),
                        AssessmentQuestion("b2_u4_l5_q4", QuestionKind.LISTENING_CHOICE, "Listen to the C1-ready thesis:", "Nombreux sont les chercheurs qui estiment que cette transition demeure incontournable malgré son coût.", listOf("Many researchers believe this transition remains unavoidable despite its cost.", "No researchers agree on the cost.", "The transition was easily avoided.", "Researchers already abandoned the project."), 0, "Demeurer incontournable = remain indispensable/unavoidable."),
                        AssessmentQuestion("b2_u4_l5_q5", QuestionKind.FILL_BLANK, "Pick the precise relative: « Voici l'enjeu ___ je voulais vous entretenir. » (parler DE)", null, listOf("dont", "que", "lequel", "où"), 0, "S'entretenir DE quelque chose → dont."),
                        AssessmentQuestion("b2_u4_l5_q6", QuestionKind.MULTIPLE_CHOICE, "Which strategy is best if 20 seconds remain in TEF Reading/Listening?", null, listOf("Fill every unanswered item—blank answers earn the same 0 as wrong guesses", "Leave remaining items blank", "Restart from Question 1", "Only answer odd numbers"), 0, "Always ensure zero unanswered questions."),
                        AssessmentQuestion("b2_u4_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen for the faux ami fix:", "J'assisterai à la conférence demain, puis je soutiendrai le projet devant le conseil.", listOf("I will attend the conference tomorrow, then support the project before the board.", "I will help organize the conference.", "I will put up with the project.", "I missed the meeting."), 0, "Assister à = attend; soutenir = support."),
                        AssessmentQuestion("b2_u4_l5_q8", QuestionKind.FILL_BLANK, "Replace 'je trouve ça triste que': « Je ___ que les financements aient diminué. »", null, listOf("déplore", "supporte", "assiste", "stagnes"), 0, "Déplorer que + subjunctive = formally regret/lament.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u4_rev_1", QuestionKind.FILL_BLANK, "Preposition: « Je tiens vraiment ___ ce que chacun s'exprime. »", null, listOf("à", "de", "pour", "en"), 0, "Tenir à ce que + subjunctive."),
                AssessmentQuestion("b2_u4_rev_2", QuestionKind.FILL_BLANK, "Verbal adjective vs participle: « Elle a présenté des arguments très ___. »", null, listOf("convaincants", "convainquants", "convainquant", "convaincant"), 0, "Plural adjective drops u and adds s → convaincants."),
                AssessmentQuestion("b2_u4_rev_3", QuestionKind.MULTIPLE_CHOICE, "What does « mettre les bouchées doubles » mean?", null, listOf("To double one's effort to get things done", "To eat two sandwiches", "To double ticket prices", "To postpone a task"), 0, "Work twice as hard."),
                AssessmentQuestion("b2_u4_rev_4", QuestionKind.LISTENING_CHOICE, "Listen to the graph trend:", "Après avoir stagné durant deux ans, les exportations ont franchi un record historique.", listOf("After stagnating for two years, exports hit an all-time high.", "Exports dropped sharply for two years.", "Exports stayed flat yesterday.", "Exports vanished completely."), 0, "Stagner = stagnate; franchir un record = pass a record."),
                AssessmentQuestion("b2_u4_rev_5", QuestionKind.MULTIPLE_CHOICE, "Fix the faux ami: 'He attended the seminar and supported his colleague.'", null, listOf("Il a assisté au séminaire et a soutenu son collègue.", "Il a attendé le séminaire et supporté son collègue.", "Il a aidé le séminaire et éventuellement parlé.", "Il a présentement visité."), 0, "Assister à = attend; soutenir = support."),
                AssessmentQuestion("b2_u4_rev_6", QuestionKind.FILL_BLANK, "Irregular present participle: « ___ qu'il est déjà tard, abrégeons la séance. » (Knowing)", null, listOf("Sachant", "Savant", "Su", "Ayant su"), 0, "Savoir → sachant."),
                AssessmentQuestion("b2_u4_rev_7", QuestionKind.FILL_BLANK, "Verb preposition: « Ce produit est si utile que je ne peux m'___ passer. »", null, listOf("en", "y", "le", "lui"), 0, "Se passer DE → en."),
                AssessmentQuestion("b2_u4_rev_8", QuestionKind.MULTIPLE_CHOICE, "Which formal opening upgrades 'Il y a beaucoup de gens qui...'?", null, listOf("Nombreux sont ceux qui...", "Plein de gens...", "Y'a plein de monde...", "Beaucoup personne..."), 0, "Nombreux sont ceux qui... = B2/C1 syntactic polish.")
            )
        )
    )
}
