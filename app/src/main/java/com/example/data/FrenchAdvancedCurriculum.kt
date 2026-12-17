package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

object FrenchAdvancedCurriculum {

    val b2Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b2_u1",
            cefr = CefrLevel.B2,
            orderInLevel = 1,
            title = "Unit 10 • Conditionals, Double Pronouns & Register (NCLC 7)",
            description = "Command 3rd conditionals, formal conjunctions, passive voice & double pronouns.",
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
                        StudyCard("À votre place, j'aurais accepté cette offre.", "In your shoes, I would have accepted that offer.", "/a vɔtʁ plas/", "Polite hypothetical advice using past conditional."),
                        StudyCard("Au cas où il y aurait un retard, prévenez-moi.", "In case there is a delay, let me know.", "/o ka u/", "Au cas où ALWAYS takes the conditional!")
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
                        StudyCard("À moins qu'il ne pleuve, la conférence aura lieu dehors.", "Unless it rains, the conference will take place outside.", "/a mwɛ̃ kil nə pløv/", "À moins que takes the subjunctive (and optional formal 'ne explétif')."),
                        StudyCard("Afin de réduire les coûts, l'entreprise innove.", "In order to reduce costs, the company innovates.", "/a.fɛ̃ də/", "Same subject → afin de + infinitive; different subject → afin que + subjunctive."),
                        StudyCard("Il va sans dire que cette réforme suscite le débat.", "It goes without saying that this reform sparks debate.", "/il va sɑ̃ diʁ/", "High-value B2/C1 opening phrase for TEF Section B essays."),
                        StudyCard("Bien que + subjonctif ≠ Malgré + nom", "Although (clause) vs Despite (noun)", "/bjɛ̃ kə/ • /mal.ɡʁe/", "Never write 'malgré que' in TEF/TCF exams—use bien que / quoique!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l2_q1", QuestionKind.FILL_BLANK, "Same subject in both clauses: « Elle étudie ___ obtenir le B2. »", null, listOf("afin d'", "afin qu'", "pour que", "à moins qu'"), 0, "When subject is the same (elle/elle), use afin de + infinitive."),
                        AssessmentQuestion("b2_u1_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « à moins que » mean?", null, listOf("Unless", "Provided that", "Even though", "Because"), 0, "À moins que = unless (+ subjunctive)."),
                        AssessmentQuestion("b2_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal statement:", "Pourvu que la météo reste favorable tout le week-end !", listOf("Provided that the weather stays favorable all weekend!", "Because the weather ruined the weekend.", "Unless it snows next week.", "In order to check the forecast."), 0, "Pourvu que = provided that / let's hope."),
                        AssessmentQuestion("b2_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Which phrase raises your essay register to B2?", null, listOf("Force est de constater que...", "C'est super cool que...", "Alors voilà...", "Ben je crois..."), 0, "Force est de constater que ('One must acknowledge that') is classic formal French.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u1_l3",
                    unitId = "b2_u1",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "Double Pronouns & Passive Voice",
                    subtitle = "Je le lui donne, il m'en parle & être + participe",
                    xpReward = 70,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Ce dossier ? Je le lui ai transmis hier.", "This file? I forwarded it to him/her yesterday.", "/ʒə lə lɥi ɛ tʁɑ̃s.mi/", "Order before verb: me/te/nous/vous → le/la/les → lui/leur → y → en."),
                        StudyCard("Le contrat a été signé par les deux parties.", "The contract was signed by both parties.", "/a e.te si.ɲe/", "Passive voice = conjugated être + past participle (agrees with subject!)."),
                        StudyCard("On a souvent recours au télétravail.", "Remote work is often used.", "/ɔ̃.n‿a ʁə.kuʁ/", "French often prefers active 'on' or pronominal 'se vendre / se faire' over heavy passives.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u1_l3_q1", QuestionKind.FILL_BLANK, "Replace 'la clé' + 'à Paul': « Je ___ ai rendue. »", null, listOf("la lui", "lui la", "le lui", "la y"), 0, "Direct object (la) comes BEFORE 3rd-person indirect object (lui) → la lui."),
                        AssessmentQuestion("b2_u1_l3_q2", QuestionKind.FILL_BLANK, "Passive agreement: « Ces lois ont été ___ en mars. » (adopter)", null, listOf("adoptées", "adopté", "adoptés", "adopter"), 0, "Lois is feminine plural → adoptées."),
                        AssessmentQuestion("b2_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the double pronoun:", "Il m'en a promis deux pour demain.", listOf("He promised me two of them for tomorrow.", "He gave them to him yesterday.", "He sent us there.", "He refused to share them."), 0, "m' (to me) comes before en (of them)."),
                        AssessmentQuestion("b2_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "Which is natural French for 'French is spoken here'?", null, listOf("Ici, on parle français / Le français se parle ici.", "Le français est parlé par ici personne.", "On est parlé français.", "Le français parle ici."), 0, "Active 'on' or pronominal passive 'se parler' is idiomatic.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « Si vous ___ attentivement, vous ___ évité cette erreur. »", null, listOf("aviez lu / auriez", "lisez / aurez", "avez lu / auriez", "lisiez / aviez"), 0, "Past unreal condition: Si + plus-que-parfait → conditionnel passé."),
                AssessmentQuestion("b2_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Different subjects: « J'explique clairement ___ chacun comprenne. »", null, listOf("pour que", "pour", "afin de", "de sorte à"), 0, "Different subjects (je / chacun) → pour que + subjunctive."),
                AssessmentQuestion("b2_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the commentary:", "Quoi qu'on en dise, la transition numérique transforme nos métiers.", listOf("Whatever people say, the digital transition is transforming our jobs.", "Because nobody noticed, nothing changed.", "If people agree, we will pause.", "I should have studied digital design."), 0, "Quoi qu'on en dise = whatever people may say about it."),
                AssessmentQuestion("b2_u1_rev_4", QuestionKind.FILL_BLANK, "Double pronoun: « Des conseils ? Mon mentor ___ a donnés beaucoup. » (to me)", null, listOf("m'en", "en me", "me les", "lui en"), 0, "me + en contracts to m'en."),
                AssessmentQuestion("b2_u1_rev_5", QuestionKind.FILL_BLANK, "Complete: « Il ___ fallu prévenir les participants plus tôt. »", null, listOf("aurait", "serait", "avait", "aura"), 0, "Falloir takes avoir → il aurait fallu (we should have).")
            )
        ),
        CurriculumUnit(
            id = "b2_u2",
            cefr = CefrLevel.B2,
            orderInLevel = 2,
            title = "Unit 11 • Media, Society & Exam Reading Precision (NCLC 7–8)",
            description = "Analyze editorials, tone, irony, fait divers narration, and urban/environmental debates.",
            trophyTitle = "Le Monde Analyst Trophy",
            lessons = listOf(
                CurriculumLesson(
                    id = "b2_u2_l1",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 1,
                    title = "Environment, Cities & Work Lexicon",
                    subtitle = "Transition écologique, pouvoir d'achat, essor",
                    xpReward = 75,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Le covoiturage réduit l'empreinte carbone.", "Carpooling reduces the carbon footprint.", "/lɑ̃.pʁɛ̃t kaʁ.bɔn/", "Core TEF/TCF B2 lexical field: empreinte carbone, mobilité douce, énergie renouvelable."),
                        StudyCard("L'essor du télétravail bouleverse l'immobilier.", "The rise of remote work is shaking up real estate.", "/lɛ.sɔʁ/", "Essor = boom/rapid growth; bouleverser = to disrupt profoundly."),
                        StudyCard("Il faut concilier vie professionnelle et vie privée.", "We must reconcile work and private life.", "/kɔ̃.si.lje/", "Concilier = to balance/reconcile two competing priorities.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l1_q1", QuestionKind.MULTIPLE_CHOICE, "In press articles, what does « l'essor » mean?", null, listOf("Rapid growth / boom", "Decline", "Regulation", "Lawsuit"), 0, "L'essor de = the rise/boom of."),
                        AssessmentQuestion("b2_u2_l1_q2", QuestionKind.FILL_BLANK, "Complete: « Les pistes cyclables favorisent la ___ douce. »", null, listOf("mobilité", "facture", "pénurie", "grève"), 0, "Mobilité douce = walking, cycling, low-carbon transit."),
                        AssessmentQuestion("b2_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the news summary:", "Face à la flambée des loyers, de nombreuses familles s'éloignent du centre-ville.", listOf("Faced with soaring rents, many families are moving farther from downtown.", "Rents have dropped dramatically downtown.", "The city banned new apartments.", "Families prefer smaller downtown studios."), 0, "Flambée = sharp surge/spike."),
                        AssessmentQuestion("b2_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "What is « une pénurie » in an economic article?", null, listOf("A shortage", "A surplus", "A tax cut", "A promotion"), 0, "Pénurie de = shortage of (e.g., pénurie de logements).")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l2",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 2,
                    title = "Editorial Tone & Implicit Meaning",
                    subtitle = "Sceptique, nuancé, critique, élogieux",
                    xpReward = 75,
                    plumeReward = 26,
                    studyCards = listOf(
                        StudyCard("Ce projet ambitieux risque de rester lettre morte.", "This ambitious project risks remaining unimplemented.", "/lɛtʁ mɔʁt/", "Rester lettre morte = become a dead letter / never enforced."),
                        StudyCard("Force est d'admettre que les résultats sont mitigés.", "One must admit the results are mixed.", "/mi.ti.ʒe/", "Mitigé = mixed (neither a clear success nor total failure). Very common in TCF B2!"),
                        StudyCard("L'auteur adopte un ton réservé voire critique.", "The author adopts a cautious or even critical tone.", "/vwaʁ kʁi.tik/", "Notice 'voire' means 'or even / indeed' (never confuse with voir = to see!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l2_q1", QuestionKind.MULTIPLE_CHOICE, "If a reviewer calls a policy « mitigée », their assessment is:", null, listOf("Mixed (has both pros and weaknesses)", "Unanimously enthusiastic", "Completely hostile", "Indifferent"), 0, "Mitigé = mixed/lukewarm."),
                        AssessmentQuestion("b2_u2_l2_q2", QuestionKind.FILL_BLANK, "Choose the word meaning 'or even': « C'est difficile, ___ impossible. »", null, listOf("voire", "voir", "vraiment", "donc"), 0, "Voire = or even."),
                        AssessmentQuestion("b2_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen for the speaker's attitude:", "Prétendre régler la crise en six mois relève de l'utopie.", listOf("Claiming to solve the crisis in six months is unrealistic / utopian.", "The crisis will end in six months.", "The plan was unanimously approved.", "More time isn't needed."), 0, "Relève de l'utopie = is wishful thinking (skeptical/critical)."),
                        AssessmentQuestion("b2_u2_l2_q4", QuestionKind.MULTIPLE_CHOICE, "What does « passer sous silence » mean in a critique?", null, listOf("To omit / gloss over intentionally", "To speak quietly", "To applaud silently", "To publish immediately"), 0, "Passer sous silence = to leave unmentioned.")
                    )
                ),
                CurriculumLesson(
                    id = "b2_u2_l3",
                    unitId = "b2_u2",
                    cefr = CefrLevel.B2,
                    orderInUnit = 3,
                    title = "TEF Section A Fait Divers Craft",
                    subtitle = "Journalistic suspense, PC vs imparfait & direct quotes",
                    xpReward = 75,
                    plumeReward = 28,
                    studyCards = listOf(
                        StudyCard("Alors que tout semblait calme, un cri a retenti.", "While everything seemed calm, a shout rang out.", "/a.lɔʁ kə/", "Pair 'Alors que + imparfait' with sudden 'passé composé' for vivid TEF Section A!"),
                        StudyCard("Selon les témoins, le suspect portait un manteau sombre.", "According to witnesses, the suspect wore a dark coat.", "/sə.lɔ̃ le te.mwɛ̃/", "Journalistic hedging: Selon + source + conditional (aurait pris la fuite = reportedly fled)."),
                        StudyCard("Plus de peur que de mal !", "More scared than hurt! (All's well)", "/ply də pœʁ kə də mal/", "Classic journalistic ending for an amusing neighborhood fait divers.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u2_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Why do French journalists write « Le voleur aurait agi seul » (conditional past)?", null, listOf("To report an unconfirmed allegation ('reportedly acted')", "To express regret", "To describe a habit", "To give polite advice"), 0, "Conditionnel journalistique signals unverified press information."),
                        AssessmentQuestion("b2_u2_l3_q2", QuestionKind.FILL_BLANK, "Combine scene + twist: « Les passants ___ quand la statue ___. »", null, listOf("discutaient / est tombée", "ont discuté / tombait", "discutent / est tombé", "discutaient / tombait"), 0, "Ongoing scene (imparfait) interrupted by event (passé composé)."),
                        AssessmentQuestion("b2_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the fait divers headline:", "Un perroquet égaré a retrouvé son maître grâce aux réseaux sociaux.", listOf("A lost parrot reunited with its owner thanks to social media.", "A parrot learned to use a smartphone.", "Social media banned pet photos.", "A zoo adopted an exotic bird."), 0, "Égaré = lost/strayed; retrouver = reunite/find again."),
                        AssessmentQuestion("b2_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "In TEF EE Section A, your main job is to:", null, listOf("Continue the unfinished news article plausibly in 80+ words", "Write a formal letter to the mayor", "Summarize two graphs", "List 10 vocabulary words"), 0, "TEF Section A is the narrative continuation of a fait divers.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u2_rev_1", QuestionKind.MULTIPLE_CHOICE, "Which phrase signals an unconfirmed rumor in French media?", null, listOf("Le projet aurait coûté deux millions.", "Le projet coûte deux millions.", "Le projet coûtera deux millions.", "Le projet coûtait deux millions."), 0, "Conditional past (aurait coûté) = 'reportedly cost'."),
                AssessmentQuestion("b2_u2_rev_2", QuestionKind.FILL_BLANK, "Complete: « Ce secteur connaît un ___ sans précédent. » (rapid boom)", null, listOf("essor", "retard", "pénurie", "silence"), 0, "Un essor = a boom/expansion."),
                AssessmentQuestion("b2_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the editorial:", "Si la mesure paraît séduisante sur le papier, son application demeure incertaine.", listOf("While attractive on paper, its implementation remains uncertain.", "It has already succeeded nationwide.", "Nobody liked the proposal on paper.", "It takes effect tomorrow morning."), 0, "Séduisante sur le papier... demeure incertaine."),
                AssessmentQuestion("b2_u2_rev_4", QuestionKind.MULTIPLE_CHOICE, "Accurate meaning of « mitigé »:", null, listOf("Mixed / uneven", "Unanimous", "Catastrophic", "Unnecessary"), 0, "Mitigé = mixed."),
                AssessmentQuestion("b2_u2_rev_5", QuestionKind.FILL_BLANK, "Complete: « ___ les riverains, le bruit a diminué depuis juin. » (According to)", null, listOf("Selon", "Malgré", "Grâce", "Voire"), 0, "Selon + noun = according to.")
            )
        ),
        CurriculumUnit(
            id = "b2_u3",
            cefr = CefrLevel.B2,
            orderInLevel = 3,
            title = "Unit 12 • NCLC 7+ Persuasion & Exam Mastery (NCLC 8)",
            description = "Master TEF Section B & TCF Tâche 3: thesis structuring, persuasion & oral debate.",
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
                        StudyCard("En premier lieu... Par ailleurs... En définitive...", "First... Furthermore... Ultimately...", "/ɑ̃ de.fi.ni.tiv/", "Clean paragraph signposts raise your Coherence rubric score.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l1_q1", QuestionKind.FILL_BLANK, "Concession-then-rebuttal: « ___, le projet exige du temps ; toutefois, il rapportera gros. »", null, listOf("Certes", "C'est pourquoi", "Par conséquent", "En effet"), 0, "Certes concedes a partial truth before toutefois/mais counters it."),
                        AssessmentQuestion("b2_u3_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Which signpost introduces an additional supporting argument?", null, listOf("Par ailleurs / De surcroît", "En revanche", "Malgré tout", "À moins que"), 0, "Par ailleurs / de plus / de surcroît add arguments."),
                        AssessmentQuestion("b2_u3_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the debate defense:", "Je comprends votre inquiétude ; cependant, les données montrent l'efficacité du système.", listOf("Acknowledging concern before citing data to counter it.", "Agreeing completely and dropping the topic.", "Refusing to listen to data.", "Changing the subject to weather."), 0, "Classic persuasive concession + evidence pattern."),
                        AssessmentQuestion("b2_u3_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Which closing sentence suits TEF Section B formal letters?", null, listOf("En espérant que vous tiendrez compte de ces observations, je vous prie d'agréer...", "Merci bye !", "Bon, faites ce que vous voulez.", "À bientôt mon pote !"), 0, "Formal letter closing formula boosts task & register score.")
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
                        StudyCard("Je comprends ton point de vue, mais as-tu pensé au long terme ?", "I see your point, but have you thought about the long term?", "/ɔ̃ lɔ̃ tɛʁm/", "Keep a collaborative tone while persuading an unwilling friend (tu) or colleague (vous).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l2_q1", QuestionKind.MULTIPLE_CHOICE, "In TEF Speaking Section A, which pronoun register is expected when calling an organization?", null, listOf("Vous (polite formal)", "Tu (casual)", "On only", "Imperative without greeting"), 0, "Always greet formally and use vous in Section A information calls."),
                        AssessmentQuestion("b2_u3_l2_q2", QuestionKind.LISTENING_CHOICE, "Listen to how the speaker handles an objection:", "Tu crains de perdre du temps ? Détrompe-toi, ce trajet ne prend que vingt minutes.", listOf("Turning the friend's fear around calmly with a concrete fact.", "Getting angry at the friend.", "Giving up on persuading.", "Asking about train tickets."), 0, "Détrompe-toi ('think again / actually no') + fact is persuasive."),
                        AssessmentQuestion("b2_u3_l2_q3", QuestionKind.FILL_BLANK, "Ask politely in Section A: « Savez-vous ___ les cours débuteront ? » (when)", null, listOf("quand", "quel", "qui", "dont"), 0, "Indirect question with quand."),
                        AssessmentQuestion("b2_u3_l2_q4", QuestionKind.MULTIPLE_CHOICE, "In TEF Section B (roleplay with a friend), what happens if the examiner refuses your first argument?", null, listOf("Pivot smoothly with a counter-argument or compromise", "Stop speaking", "Switch to English", "Repeat the exact same sentence"), 0, "Section B tests interactive persuasion and adaptability.")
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
                        StudyCard("Quant à moi, j'estime qu'une approche hybride s'impose.", "As for me, I consider that a hybrid approach is needed.", "/kɑ̃.t‿a mwa/", "Paraphrase the 2 texts in part 1, then give your personal stance in part 2.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b2_u3_l3_q1", QuestionKind.MULTIPLE_CHOICE, "What is a major scoring mistake in TCF EE Tâche 3?", null, listOf("Copying entire sentences verbatim from the two source texts", "Paraphrasing both texts objectively", "Using connectors like tandis que", "Stating a clear personal opinion at the end"), 0, "Examiners penalize copying; always reformulate in your own words."),
                        AssessmentQuestion("b2_u3_l3_q2", QuestionKind.FILL_BLANK, "Contrast two articles: « ___ le texte A loue cette innovation, le texte B s'inquiète de ses dérives. »", null, listOf("Tandis que", "Grâce à", "Par conséquent", "C'est pourquoi"), 0, "Tandis que = whereas."),
                        AssessmentQuestion("b2_u3_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the TCF Tâche 3 oral conclusion:", "En somme, tout dépend de l'encadrement pédagogique offert aux élèves.", listOf("In summary, everything depends on the educational guidance given to students.", "Technology must be banned everywhere.", "Students prefer paper dictionaries.", "Parents refuse to help."), 0, "Nuanced conditional summary fits B2–C1."),
                        AssessmentQuestion("b2_u3_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What score/band unlocks Canada Express Entry (IRCC) bilingual points?", null, listOf("NCLC 7+ (CEFR B2 across all 4 skills)", "NCLC 3 (A2)", "NCLC 4 only", "Reading only"), 0, "NCLC 7 across CE, CO, EE, and EO is the key B2 benchmark.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b2_u3_rev_1", QuestionKind.FILL_BLANK, "Concession: « ___, les coûts initiaux sont élevés ; ___, les économies à long terme sont réelles. »", null, listOf("Certes / néanmoins", "Donc / parce que", "Malgré / grâce", "Si / alors"), 0, "Certes ... néanmoins balances concession and rebuttal."),
                AssessmentQuestion("b2_u3_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which NCLC level unlocks Canada Express Entry (NCLC 7+)?", null, listOf("CEFR B2", "CEFR A1", "CEFR A2", "Only C2"), 0, "NCLC 7 maps to CEFR B2."),
                AssessmentQuestion("b2_u3_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the TCF synthesis:", "Alors que certains redoutent une perte de lien social, d'autres y voient un gain d'autonomie.", listOf("Whereas some fear loss of social connection, others see a gain in autonomy.", "Everyone fears losing autonomy.", "Social media replaced workplaces.", "Autonomy decreased sharply."), 0, "Alors que contrasts the two camps cleanly."),
                AssessmentQuestion("b2_u3_rev_4", QuestionKind.FILL_BLANK, "Complete the polite TEF Section A opener: « Je vous appelle afin ___ des renseignements. »", null, listOf("d'obtenir", "que j'obtiens", "pour obtenir à", "d'obtenant"), 0, "Afin de + infinitive = in order to obtain."),
                AssessmentQuestion("b2_u3_rev_5", QuestionKind.MULTIPLE_CHOICE, "Best rule for TCF EE Tâche 3:", null, listOf("Reformulate both viewpoints neutrally, then argue your personal position", "Copy quotes word for word without opinion", "Write only 20 words", "Ignore Document 2"), 0, "Part 1 synthesis (rephrased) + Part 2 personal stance.")
            )
        )
    )

    val c1Units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "c1_u1",
            cefr = CefrLevel.C1,
            orderInLevel = 1,
            title = "Unit 13 • C1 Rhetoric, Style & Precision (NCLC 9–10)",
            description = "Master concessive clauses, subjunctive past, nominalization & concise academic prose.",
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
                        StudyCard("Quoique cette solution soit coûteuse, elle demeure pérenne.", "Although this solution is costly, it remains sustainable.", "/kwa.kə/", "Quoique (1 word) = although (+ subjunctive); quoi que (2 words) = whatever."),
                        StudyCard("Quand bien même il refuserait, nous maintiendrions le cap.", "Even if he were to refuse, we would stay the course.", "/kɑ̃ bjɛ̃ mɛm/", "Quand bien même + conditional expresses strong hypothetical concession."),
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
                    subtitle = "Appeler un chat un chat, loin de + infinitif",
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
                        StudyCard("Sous réserve d'approbation par le conseil.", "Subject to approval by the board.", "/su ʁe.zɛʁv/", "Precision prepositional phrase valued in C1 administrative prose.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u1_l3_q1", QuestionKind.MULTIPLE_CHOICE, "Which nominalization concisely replaces 'Parce que la population vieillit...'?", null, listOf("En raison du vieillissement démographique...", "Parce que vieux les gens...", "Quand on devient vieux...", "Pour vieillir la population..."), 0, "Vieillir → le vieillissement."),
                        AssessmentQuestion("c1_u1_l3_q2", QuestionKind.FILL_BLANK, "Past participle clause: « ___ terminé sa présentation, elle a ouvert le débat. »", null, listOf("Ayant", "Étant", "Avoir", "En ayant"), 0, "Terminer takes avoir → Ayant terminé."),
                        AssessmentQuestion("c1_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the formal announcement:", "Sous réserve de modifications ultérieures, le calendrier est maintenu.", listOf("Subject to later changes, the schedule stands.", "The schedule has been cancelled.", "Changes are prohibited.", "Only preliminary figures exist."), 0, "Sous réserve de = subject to / barring."),
                        AssessmentQuestion("c1_u1_l3_q4", QuestionKind.MULTIPLE_CHOICE, "What is the noun form of 'résoudre' (to solve)?", null, listOf("la résolution", "le résolvage", "la résoudrance", "le résolut"), 0, "Résoudre → la résolution.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u1_rev_1", QuestionKind.FILL_BLANK, "Complete: « ___ ce bilan soit mitigé, les perspectives restent prometteuses. »", null, listOf("Quoique", "Quoi que", "Or", "Loin de"), 0, "Quoique (one word) + subjunctive = although."),
                AssessmentQuestion("c1_u1_rev_2", QuestionKind.MULTIPLE_CHOICE, "Which idiomatic expression means 'to speak candidly and directly'?", null, listOf("Appeler un chat un chat", "Ménager la chèvre et le chou", "Couper la poire en deux", "Tomber dans les pommes"), 0, "Appeler un chat un chat = call a spade a spade."),
                AssessmentQuestion("c1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 statement:", "Loin d'être anodin, ce choix engage l'avenir de l'institution.", listOf("Far from being trivial, this choice shapes the institution's future.", "Although it is trivial, nobody cares.", "Because it was easy, we agreed.", "Unless it changes, we will leave."), 0, "Anodin = trivial/harmless; loin d'être = far from being."),
                AssessmentQuestion("c1_u1_rev_4", QuestionKind.FILL_BLANK, "Complete: « ___ qu'il en soit, nous maintenons notre engagement. »", null, listOf("Quoi", "Quoique", "Quel", "Quand"), 0, "Fixed C1 expression: Quoi qu'il en soit.")
            )
        ),
        CurriculumUnit(
            id = "c1_u2",
            cefr = CefrLevel.C1,
            orderInLevel = 2,
            title = "Unit 14 • NCLC 9–12 Certification Capstone",
            description = "Master diplomatic disagreement, subtle register shifts, and C1/NCLC 10+ exam finish.",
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
                        StudyCard("Cette approche séduit, sans pour autant convaincre les experts.", "This approach appeals, without thereby convincing the experts.", "/sɑ̃ puʁ o.tɑ̃/", "Sans pour autant + infinitive nuances criticism with surgical elegance."),
                        StudyCard("Souscrire à une telle hypothèse reviendrait à nier les faits.", "Endorsing such a hypothesis would amount to denying the facts.", "/ʁə.vjɛ̃.dʁɛ a/", "Revenir à + infinitive = to amount to / be tantamount to.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l1_q1", QuestionKind.FILL_BLANK, "Subjunctive past: « Bien qu'elle ___ partie tôt, elle a manqué le vol. »", null, listOf("soit", "est", "ait", "était"), 0, "Partir uses être → subjunctive past: qu'elle soit partie."),
                        AssessmentQuestion("c1_u2_l1_q2", QuestionKind.MULTIPLE_CHOICE, "Meaning of « sans pour autant négliger »:", null, listOf("Without thereby neglecting", "In order to completely neglect", "Instead of choosing", "Because of neglecting"), 0, "Sans pour autant = without for all that / without thereby."),
                        AssessmentQuestion("c1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the diplomat's critique:", "Loin de moi l'idée de minimiser vos efforts ; il n'en reste pas moins que des ajustements s'imposent.", listOf("Not wishing to minimize efforts, yet adjustments are still necessary.", "Your efforts were pointless.", "No adjustments are needed.", "We should restart from scratch."), 0, "Il n'en reste pas moins que = the fact remains that."),
                        AssessmentQuestion("c1_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Translate « l'ampleur »:", null, listOf("Scale / magnitude / extent", "Salary", "Obstacle", "Detail"), 0, "L'ampleur d'un phénomène = magnitude/scale.")
                    )
                ),
                CurriculumLesson(
                    id = "c1_u2_l2",
                    unitId = "c1_u2",
                    cefr = CefrLevel.C1,
                    orderInUnit = 2,
                    title = "Nuance in Vocabulary & Synonyms",
                    subtitle = "Ambiguïté, pallier un manque, prôner",
                    xpReward = 90,
                    plumeReward = 35,
                    studyCards = listOf(
                        StudyCard("Il faut pallier ce manque de financement.", "We must make up for this lack of funding.", "/pa.lje sə mɑ̃k/", "Exam grammar trap: 'pallier' takes a DIRECT object—never 'pallier à'!"),
                        StudyCard("Le rapport prône une refonte complète du système.", "The report advocates a complete overhaul of the system.", "/pʁon yn ʁə.fɔ̃t/", "Prôner = to advocate/champion; une refonte = a comprehensive overhaul."),
                        StudyCard("Ce dispositif comporte des effets pervers insoupçonnés.", "This scheme entails unforeseen unintended consequences.", "/e.fɛ pɛʁ.vɛʁ/", "Effet pervers = counterproductive side effect (classic C1 policy vocabulary).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l2_q1", QuestionKind.MULTIPLE_CHOICE, "Which construction with 'pallier' is strictly accurate in C1 exams?", null, listOf("Pallier une difficulté", "Pallier à une difficulté", "Pallier de une difficulté", "Pallier sur une difficulté"), 0, "Pallier is directly transitive (no preposition à!)."),
                        AssessmentQuestion("c1_u2_l2_q2", QuestionKind.MULTIPLE_CHOICE, "What does « prôner » mean?", null, listOf("To advocate / champion", "To forbid", "To postpone", "To criticize harshly"), 0, "Prôner une réforme = advocate a reform."),
                        AssessmentQuestion("c1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the policy insight:", "Une régulation excessive risque d'engendrer des effets pervers sur l'emploi.", listOf("Excessive regulation risks causing counterproductive side effects on jobs.", "Regulation always boosts employment.", "Jobs are unaffected by rules.", "The policy was repealed."), 0, "Engendrer = generate/cause; effets pervers = unintended negative consequences."),
                        AssessmentQuestion("c1_u2_l2_q4", QuestionKind.FILL_BLANK, "Complete: « Une ___ complète de la formation est envisagée. » (overhaul)", null, listOf("refonte", "pénurie", "grève", "fuite"), 0, "Une refonte = a deep overhaul/redesign.")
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
                        StudyCard("Viser 546+ au TEF ou 550+ au TCF consacre le niveau C1 (NCLC 10).", "Reaching 546+ TEF or 550+ TCF certifies C1 (NCLC 10).", "/vi.ze/", "Ready now? Head to the Exams tab to complete your Full Certification Mock!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("c1_u2_l3_q1", QuestionKind.FILL_BLANK, "Symmetric C1 contrast: « ___ cette avancée fascine, ___ elle interroge sur l'éthique. »", null, listOf("Autant / autant", "Si / si", "Comme / comme", "Plus / moins"), 0, "Autant ..., autant ... expresses balanced contrast."),
                        AssessmentQuestion("c1_u2_l3_q2", QuestionKind.MULTIPLE_CHOICE, "What does « à bien des égards » mean?", null, listOf("In many respects", "At all costs", "Without hesitation", "Despite everything"), 0, "À bien des égards = in many respects."),
                        AssessmentQuestion("c1_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 oral capstone:", "S'il convient de saluer cette initiative, gardons-nous toutefois de tout angélisme.", listOf("While welcoming this initiative, let us avoid naive optimism.", "This initiative solved everything perfectly.", "Nobody supports the initiative.", "We must reject the proposal."), 0, "Se garder de tout angélisme = avoid naive optimism."),
                        AssessmentQuestion("c1_u2_l3_q4", QuestionKind.MULTIPLE_CHOICE, "On the TCF / TEF 699-point scale, CEFR C1 generally begins around:", null, listOf("500–546+ / 699", "200–299 / 699", "300–399 / 699", "100–199 / 699"), 0, "B1 ≈ 300–399, B2 ≈ 400–499, C1 ≈ 500–599, C2 ≈ 600–699.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("c1_u2_rev_1", QuestionKind.MULTIPLE_CHOICE, "Spot the error-free academic phrasing:", null, listOf("Ce programme vise à pallier les inégalités territoriales.", "Ce programme vise à pallier aux inégalités territoriales.", "Ce programme vise pallier des inégalités.", "Ce programme pallie contre les inégalités."), 0, "Pallier takes a direct object without à."),
                AssessmentQuestion("c1_u2_rev_2", QuestionKind.FILL_BLANK, "Subjunctive past: « Je suis ravi qu'ils ___ obtenu leur certification ! »", null, listOf("aient", "ont", "soient", "auront"), 0, "Obtenir takes avoir → subjunctive past qu'ils aient obtenu."),
                AssessmentQuestion("c1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the C1 critique:", "Autant la démarche est louable, autant les moyens alloués demeurent insuffisants.", listOf("While the approach is praiseworthy, the allocated resources remain insufficient.", "Both approach and budget are flawless.", "Neither the goal nor funding matters.", "The budget was doubled."), 0, "Autant..., autant... balances praise and critique."),
                AssessmentQuestion("c1_u2_rev_4", QuestionKind.FILL_BLANK, "Complete: « À ___ des égards, la maîtrise du français ouvre un horizon mondial. »", null, listOf("bien", "bon", "beaucoup", "peu"), 0, "Fixed idiom: À bien des égards.")
            )
        )
    )

    fun placementQuestionsFor(targetLevel: CefrLevel): List<AssessmentQuestion> = when (targetLevel) {
        CefrLevel.A2 -> listOf(
            AssessmentQuestion("pl_a2_1", QuestionKind.FILL_BLANK, "« J'___ très soif après la marche. »", null, listOf("ai", "suis", "voudrais", "fais"), 0, "Avoir soif = to be thirsty."),
            AssessmentQuestion("pl_a2_2", QuestionKind.MULTIPLE_CHOICE, "Choose the negative:", null, listOf("Nous ne travaillons pas le samedi.", "Nous pas travaillons le samedi.", "Nous travaillons ne pas.", "Nous ne travaillons le samedi."), 0, "ne...pas wraps the verb."),
            AssessmentQuestion("pl_a2_3", QuestionKind.LISTENING_CHOICE, "Listen to Pip:", "Allez tout droit, puis tournez à gauche.", listOf("Go straight, then turn left.", "Turn right at the café.", "Wait at the station.", "Pay by card."), 0, "Directions check."),
            AssessmentQuestion("pl_a2_4", QuestionKind.FILL_BLANK, "« Je ne mange pas ___ fromage. »", null, listOf("de", "du", "des", "de la"), 0, "Negative partitive uses de.")
        )
        CefrLevel.B1 -> listOf(
            AssessmentQuestion("pl_b1_1", QuestionKind.FILL_BLANK, "« Hier, Sophie ___ à Lyon en train. » (aller)", null, listOf("est allée", "a allé", "est allé", "allait"), 0, "Aller takes être + feminine agreement."),
            AssessmentQuestion("pl_b1_2", QuestionKind.MULTIPLE_CHOICE, "Translate: 'This book is better than the other.'", null, listOf("Ce livre est meilleur que l'autre.", "Ce livre est plus bon que l'autre.", "Ce livre est mieux que l'autre.", "Ce livre est moins bien."), 0, "Meilleur is the comparative adjective."),
            AssessmentQuestion("pl_b1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Il neigeait quand je suis sorti de chez moi.", listOf("It was snowing when I left home.", "It will snow tomorrow.", "I stayed home because of snow.", "I bought a warm coat."), 0, "Imparfait vs passé composé."),
            AssessmentQuestion("pl_b1_4", QuestionKind.FILL_BLANK, "« Depuis ___ habitez-vous ici ? »", null, listOf("quand", "quelles", "où", "qui"), 0, "Depuis quand asks how long.")
        )
        CefrLevel.B2 -> listOf(
            AssessmentQuestion("pl_b2_1", QuestionKind.FILL_BLANK, "« Tu as vu Paul ? Oui, je ___ ai parlé ce matin. »", null, listOf("lui", "le", "y", "en"), 0, "Parler à quelqu'un → lui."),
            AssessmentQuestion("pl_b2_2", QuestionKind.FILL_BLANK, "« Il faut que vous ___ prêts avant midi. » (être)", null, listOf("soyez", "êtes", "serez", "étiez"), 0, "Il faut que + subjunctive."),
            AssessmentQuestion("b2_pl_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Si j'ai le temps, je finirai le rapport ce soir.", listOf("If I have time, I will finish the report tonight.", "If I had time, I would finish.", "I finished the report yesterday.", "I don't have time."), 0, "Si + présent → futur simple."),
            AssessmentQuestion("pl_b2_4", QuestionKind.MULTIPLE_CHOICE, "Positive cause connector:", null, listOf("Grâce à", "À cause de", "Malgré", "Quoique"), 0, "Grâce à is for positive causes.")
        )
        CefrLevel.C1 -> listOf(
            AssessmentQuestion("pl_c1_1", QuestionKind.FILL_BLANK, "« Si elle ___ plus tôt, elle aurait vu le directeur. »", null, listOf("était arrivée", "est arrivée", "arrivait", "arrivera"), 0, "Si + plus-que-parfait → conditionnel passé."),
            AssessmentQuestion("pl_c1_2", QuestionKind.MULTIPLE_CHOICE, "Purpose phrase with same subject:", null, listOf("Il s'entraîne afin de réussir.", "Il s'entraîne afin qu'il réussisse.", "Il s'entraîne pour que réussir.", "Il s'entraîne à moins de réussir."), 0, "Afin de + infinitive when subject matches."),
            AssessmentQuestion("pl_c1_3", QuestionKind.LISTENING_CHOICE, "Listen:", "Quoi qu'on en dise, cette réforme était indispensable.", listOf("Whatever people say, this reform was essential.", "Because everyone agreed, it passed.", "Although it failed, we tried.", "I should have voted earlier."), 0, "C1 concessive nuance."),
            AssessmentQuestion("pl_c1_4", QuestionKind.FILL_BLANK, "« ___ ce retard soit regrettable, nous poursuivons. »", null, listOf("Bien que", "Parce que", "Puisque", "Afin que"), 0, "Bien que + subjunctive.")
        )
        CefrLevel.A1 -> emptyList()
    }
}
