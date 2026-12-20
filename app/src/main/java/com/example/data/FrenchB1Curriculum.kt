package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard

/**
 * CEFR B1 Units 11–12 (b1_u1 & b1_u2): COI/Y/EN & Double Pronouns, Hypotheses Type 1 & 2,
 * Relative Pronouns (qui/que/où/dont/ce dont), Plus-que-parfait, Logical Connectors & Subjunctive Mastery.
 */
object FrenchB1Curriculum {

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            id = "b1_u1",
            cefr = CefrLevel.B1,
            orderInLevel = 1,
            title = "Unit 11 • Pronouns, Conditionals & Relatives (NCLC 5)",
            description = "Master COD/COI/Y/EN & pronoun order, Si-hypotheses (1 & 2), qui/que/où/dont, plus-que-parfait & connectors.",
            trophyTitle = "Place des Vosges Crest",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u1_l1",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Object Pronouns: COD, COI, Y & EN",
                    subtitle = "Me/te/le/la/les, lui/leur, y, en & double-pronoun order",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Je le connais ; je la regarde ; je les invite souvent.", "Direct object pronouns (COD): le, la, l', les (no preposition).", "/ʒə lə kɔ.nɛ/", "Direct verbs (voir, aimer, inviter, appeler, écouter) take le/la/les."),
                        StudyCard("Je lui téléphone ; nous leur écrivons une lettre.", "Indirect object pronouns (COI): lui (him/her), leur (them) for À + person.", "/ʒə lɥi te.le.fɔn/", "Verbs with À + person (parler à, donner à, répondre à, plaire à, manquer à) use lui/leur!"),
                        StudyCard("Tu vas au bureau ? — Oui, j'y vais en métro ; j'y travaille depuis 2 ans.", "Y replaces À / DANS / CHEZ / SUR + place or idea!", "/ʒi vɛ/", "Also replaces À + thing (Je pense à ce projet → J'y pense), NEVER À + person (use À lui)!"),
                        StudyCard("Tu veux du pain ? — Oui, j'en veux bien ; j'en prends deux baguettes.", "EN replaces DE + noun, partitives (du/de la/des), and quantities!", "/ʒɑ̃ pʁɑ̃ dø/", "CRITICAL: Repeat numbers/quantifiers at the END with EN: J'en ai trois ! J'en veux un peu."),
                        StudyCard("Elle a besoin de ce dossier → Elle en a besoin.", "Phrasal verbs with DE + thing (avoir besoin de, parler de) use EN!", "/ɛl ɑ̃.n‿a bə.zwɛ̃/", "For DE + person, use 'de lui / d'elle / d'eux' (Je parle d'eux)."),
                        StudyCard("DOUBLE ORDER: Il me le donne / Je le lui explique / Vas-y ! Prends-en !", "Order before verb: [me/te/se/nous/vous] → [le/la/les] → [lui/leur] → [y] → [en].", "/ʒə lə lɥi ɛks.plik/", "Add -s to -er imperatives (Va → Vas-y, Mange → Manges-en) before y/en!"),
                        StudyCard("Il y en a encore beaucoup dans le frigo !", "There is/are still plenty of it/them in the fridge!", "/il jɑ̃.n‿a/", "Il y en a combines Y + EN in exact fixed order (Y always precedes EN)."),
                        StudyCard("Ne lui en parle pas ; je ne m'y attendais pas.", "Negative double pronouns stay neatly before the verb.", "/nə lɥi ɑ̃ paʁl pa/", "S'attendre à = expect → Je m'y attendais (I expected it).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l1_q1", QuestionKind.FILL_BLANK, "Indirect person verb (répondre à): « Mes clients attendent ; je ___ réponds tout de suite. »", null, listOf("leur", "les", "eux", "y"), 0, "Répondre À des clients → indirect plural pronoun leur (no -s!)."),
                        AssessmentQuestion("b1_u1_l1_q2", QuestionKind.FILL_BLANK, "Verbal phrase with DE (s'occuper de): « Ce problème ? Je m'___ occupe tout de suite. »", null, listOf("en", "y", "le", "lui"), 0, "S'occuper DE quelque chose → EN (m'en occupe)."),
                        AssessmentQuestion("b1_u1_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the baker:", "Des croissants ? Il en reste seulement deux ; je vous les mets de côté ?", listOf("Only 2 croissants left; shall I set them aside for you?", "No croissants left today.", "Three croissants cost 2 euros.", "Put the bread in a bag."), 0, "Il en reste deux (EN + number) + je vous les mets (COI + COD)."),
                        AssessmentQuestion("b1_u1_l1_q4", QuestionKind.FILL_BLANK, "Place or à + abstract thing: « Tu as pensé à fermer le gaz ? — Oui, j'___ ai pensé ! »", null, listOf("y", "en", "le", "lui"), 0, "Penser À une chose/action → Y!"),
                        AssessmentQuestion("b1_u1_l1_q5", QuestionKind.FILL_BLANK, "Double pronoun order (it to him): « Ce livre ? Je ___ prête volontiers. »", null, listOf("le lui", "lui le", "y le", "en lui"), 0, "COD (le/la/les) precedes COI (lui/leur): le lui!"),
                        AssessmentQuestion("b1_u1_l1_q6", QuestionKind.MULTIPLE_CHOICE, "Imperative phonetic -s trap: translate 'Go there!' (tu form of aller + y):", null, listOf("Vas-y !", "Va-y !", "Vas-là !", "Y va !"), 0, "Keep the -s on tu-imperative -ER verbs before y/en for liaison: Vas-y / Manges-en!"),
                        AssessmentQuestion("b1_u1_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to the colleagues:", "Le nouveau contrat ? Le directeur nous l'a envoyé ce matin, mais personne n'y a encore répondu.", listOf("Director sent them the new contract this morning; nobody replied to it yet.", "Director cancelled the contract.", "Everyone signed it yesterday.", "They sent an invoice to Paris."), 0, "Nous l'a envoyé (COI + COD) + n'y a répondu (à ce contrat)."),
                        AssessmentQuestion("b1_u1_l1_q8", QuestionKind.MULTIPLE_CHOICE, "Why is « *J'y téléphone* » wrong for 'I call Paul'?", null, listOf("Téléphoner takes À + PERSON, which demands LUI (Je lui téléphone), not Y", "Téléphoner needs EN", "Y only works in past tense", "Téléphoner takes LE"), 0, "À + person uses lui/leur (or à lui after penser à); Y is for places & inanimate things!")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l2",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Si-Clauses: Hypotheses (Type 1 & 2)",
                    subtitle = "Si + Présent → Futur vs Si + Imparfait → Conditionnel Présent",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Type 1 (Real/Likely): Si j'ai le temps demain, je finirai ce rapport.", "If I have time tomorrow, I will finish this report.", "/si ʒɛ lə tɑ̃/", "Formula 1: SI + Présent → Futur Simple (or Présent / Impératif)."),
                        StudyCard("Si tu viens à Paris, appelle-moi !", "If you come to Paris, call me!", "/si ty vjɛ̃ a pa.ʁi/", "Imperative in the result clause works cleanly for real conditions."),
                        StudyCard("Type 2 (Imaginary/Hypothetical Now): Si j'avais plus d'argent, je voyagerais partout.", "If I had more money, I would travel everywhere.", "/si ʒa.vɛ ... ʒə vwa.jaʒ.ʁɛ/", "Formula 2: SI + Imparfait → Conditionnel Présent!"),
                        StudyCard("Si nous étions à Québec, nous irions voir le fleuve Saint-Laurent.", "If we were in Quebec, we would go see the St. Lawrence River.", "/si nu.z‿e.tjɔ̃/", "Remember être irregular stem: Si j'étais / Si nous étions!"),
                        StudyCard("IRON RULE: Never put -rais (Conditionnel) or -rai (Futur) right after SI (if)!", "NEVER *Si j'aurais* or *Si j'irai*! Always Si + Présent / Imparfait.", "/ʒa.mɛ d‿ʁɛ a.pʁɛ si/", "Only when SI means 'whether' in indirect questions can future follow (Je ne sais pas s'il viendra)."),
                        StudyCard("Si il → S'il / Si ils → S'ils (ONLY before il/ils!).", "Never elide SI before elle (si elle) or on (si on)!", "/sil ... si ɛl/", "Write s'il fait beau, BUT si elle vient (never *s'elle*!)."),
                        StudyCard("Si seulement j'habitais plus près du centre !", "If only I lived closer to downtown!", "/si sœl.mɑ̃/", "Si seulement + imparfait expresses a wistful present wish."),
                        StudyCard("Au cas où il pleuvrait, prends un imperméable.", "In case it should rain, take a raincoat.", "/o ka u il plø.vʁɛ/", "Au cas où ALWAYS takes Conditionnel (never indicative!).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l2_q1", QuestionKind.FILL_BLANK, "Hypothetical Type 2: « Si j'___ le choix, je travaillerais à mi-temps. »", null, listOf("avais", "aurais", "ai", "aurai"), 0, "Never put conditionnel after 'si'—use Imparfait (si j'avais) + Conditionnel!"),
                        AssessmentQuestion("b1_u1_l2_q2", QuestionKind.FILL_BLANK, "Real Condition Type 1: « S'il fait beau dimanche, nous ___ au lac. » (aller)", null, listOf("irons", "irions", "allions", "allés"), 0, "Si + présent pairs with Futur Simple (nous irons)."),
                        AssessmentQuestion("b1_u1_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the hypothetical wish:", "Si nous gagnions ce contrat, notre équipe pourrait recruter deux développeurs.", listOf("If they won this contract, the team could hire two developers.", "They already hired two developers last week.", "If they win tomorrow, they will celebrate.", "The team rejected the contract."), 0, "Si + imparfait (gagnions) → conditionnel (pourrait)."),
                        AssessmentQuestion("b1_u1_l2_q4", QuestionKind.MULTIPLE_CHOICE, "Spot the spelling trap for eliding 'si':", null, listOf("S'il pleut, reste chez moi ; si elle vient, appelle-moi !", "S'il pleut ; s'elle vient.", "Si il pleut ; s'elle vient.", "Si ils viennent ; s'on part."), 0, "Si elides ONLY before il/ils (s'il, s'ils), NEVER before elle/on!"),
                        AssessmentQuestion("b1_u1_l2_q5", QuestionKind.FILL_BLANK, "After 'au cas où' (always conditional): « Prends ton badge au cas où la porte ___ fermée. »", null, listOf("serait", "est", "sera", "soit"), 0, "Au cas où takes the Conditionnel (serait)."),
                        AssessmentQuestion("b1_u1_l2_q6", QuestionKind.FILL_BLANK, "Complete result clause Type 2: « Si tu parlais plus lentement, tout le monde ___ . » (comprendre)", null, listOf("comprendrait", "comprendra", "comprenait", "comprend"), 0, "Si + imparfait → conditionnel comprendrait."),
                        AssessmentQuestion("b1_u1_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the indirect 'whether':", "Je ne sais pas encore s'il pourra assister à la conférence vendredi.", listOf("Not sure yet whether he will be able to attend Friday's conference.", "If he attends, I will leave.", "He definitely attended last Friday.", "Nobody was invited."), 0, "Indirect 'si' (= whether) CAN take future (s'il pourra)!"),
                        AssessmentQuestion("b1_u1_l2_q8", QuestionKind.MULTIPLE_CHOICE, "Which sentence contains an error penalized in every B1/TEF exam?", null, listOf("Si j'aurais su, je serais venu.", "Si j'avais su, je serais venu.", "S'il vient, dis-le-moi.", "Si j'étais riche, j'achèterais un voilier."), 0, "'Les si n'aiment pas les -rais!' Never *Si j'aurais*!")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l3",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Relative Pronouns (Qui, Que, Où, Dont)",
                    subtitle = "Linking clauses smoothly + ce qui / ce que / ce dont",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("QUI = Subject of the following verb: L'homme qui parle est le directeur.", "Qui replaces a subject (person OR thing!) and NEVER elides!", "/lɔm ki paʁl/", "Think: QUI + VERB (even before a vowel: l'amie qui arrive!)."),
                        StudyCard("QUE / QU' = Direct Object: Le film que j'ai vu est passionnant.", "Que replaces a direct object (always followed by Subject + Verb).", "/lə film kə ʒɛ vy/", "Remember que elides to qu' before vowels: le livre qu'elle lit."),
                        StudyCard("OÙ = Place OR Time: La ville où j'habite ; le jour où il est arrivé.", "Où handles BOTH physical locations and time expressions!", "/lə ʒuʁ u/", "Never say *le jour que je suis né*—always 'le jour où je suis né'!"),
                        StudyCard("DONT = Replaces 'de + noun': Le projet dont je te parle est urgent.", "Use DONT whenever the second verb/adj takes DE (parler de, avoir besoin de, être fier de)!", "/lə pʁɔ.ʒɛ dɔ̃/", "Also expresses possession ('whose'): Une femme dont le talent impressionne."),
                        StudyCard("TRAP WITH DONT: NEVER keep 'en' or 'son/sa' after dont! Say 'l'ami dont le frère vit ici'.", "Do not double the 'de' relation!", "/dɔ̃ lə fʁɛʁ/", "Incorrect: *le livre dont j'en ai besoin* → Correct: le livre dont j'ai besoin."),
                        StudyCard("Ce qui (what — subject) vs Ce que (what — object): Ce qui compte, c'est ce que tu fais.", "'What' without a prior noun uses ce qui / ce que / ce dont!", "/sə ki kɔ̃t/", "Tout ce qui brille n'est pas d'or = All that glitters is not gold."),
                        StudyCard("Ce dont j'ai le plus besoin, c'est de vacances !", "'What' + DE-verb = CE DONT!", "/sə dɔ̃ ʒɛ bə.zwɛ̃/", "Avoir besoin de → Ce dont j'ai besoin."),
                        StudyCard("Preposition + QUI (people) / LEQUEL (things): La chaise sur laquelle je suis assis.", "After prepositions (avec, pour, sans, sur, dans), use qui (people) or lequel/laquelle (things).", "/syʁ la.kɛl/", "À + lequel contracts to auquel/auxquels; de + lequel contracts to duquel/desquels.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l3_q1", QuestionKind.FILL_BLANK, "Time relative pronoun: « Je me souviens du jour ___ nous sommes arrivés à Québec. »", null, listOf("où", "que", "qui", "dont"), 0, "Time nouns (le jour, l'année, le moment) take OÙ!"),
                        AssessmentQuestion("b1_u1_l3_q2", QuestionKind.FILL_BLANK, "Verb taking DE (avoir besoin de): « Voici les outils ___ j'ai besoin. »", null, listOf("dont", "que", "où", "qui"), 0, "Avoir besoin DE → dont (never *que* or *de quoi*!)."),
                        AssessmentQuestion("b1_u1_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the introduction:", "Je vous présente Claire, une collègue dont le sens de l'humour remonte le moral à toute l'équipe.", listOf("Introduces Claire, a colleague whose humor boosts the whole team's morale.", "Says Claire left the team last month.", "Explains why Claire dislikes jokes.", "Mentions Claire runs the accounting office."), 0, "Dont le = whose (possession)."),
                        AssessmentQuestion("b1_u1_l3_q4", QuestionKind.FILL_BLANK, "Never elide 'qui' + subject role: « C'est un logiciel ___ aide beaucoup les traducteurs. »", null, listOf("qui", "qu'", "que", "dont"), 0, "'Qui' acts as subject of 'aide' and never drops its -i."),
                        AssessmentQuestion("b1_u1_l3_q5", QuestionKind.FILL_BLANK, "Compound relative 'what' + DE: « Dis-moi ___ tu as envie pour dîner. » (avoir envie de)", null, listOf("ce dont", "ce que", "ce qui", "dont que"), 0, "Avoir envie DE → ce dont."),
                        AssessmentQuestion("b1_u1_l3_q6", QuestionKind.FILL_BLANK, "Preposition + masculine plural things: « Les sujets ___ nous pensons sont complexes. » (penser à)", null, listOf("auxquels", "à lesquels", "dont", "qui"), 0, "Penser À + les sujets (m.pl.) → à + lesquels = auxquels!"),
                        AssessmentQuestion("b1_u1_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen to the life lesson:", "Ce qui importe le plus dans une langue, c'est d'oser parler sans peur.", listOf("What matters most in a language is daring to speak without fear.", "Grammar rules matter more than speaking.", "Memorize 10,000 verbs before speaking.", "Never make mistakes aloud."), 0, "Ce qui (subject of importe) = what."),
                        AssessmentQuestion("b1_u1_l3_q8", QuestionKind.MULTIPLE_CHOICE, "Spot the double-pronoun mistake after 'dont':", null, listOf("C'est le livre dont je t'ai parlé. (CORRECT)", "C'est le livre dont je t'en ai parlé.", "C'est le livre dont sa fin est triste.", "C'est le livre que j'ai parlé."), 0, "DONT already contains the 'de'—never add 'en' or 'son/sa'!")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l4",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 4,
                    title = "Le Plus-Que-Parfait (Flashbacks in Past)",
                    subtitle = "Imparfait of Avoir/Être + Participle for 'had done'",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Quand je suis arrivé à la gare, le train était déjà parti.", "When I arrived at the station, the train had already left.", "/le.tɛ de.ʒa paʁ.ti/", "Plus-que-parfait shows an event that happened EARLIER than another past event!"),
                        StudyCard("Formula: Imparfait of AVOIR (avais/avions) or ÊTRE (étais/étions) + Past Participle.", "Same avoir/être choice & agreement rules as Passé Composé!", "/ʒa.vɛ fi.ni/", "J'avais mangé, elle était partie, nous nous étions levés tôt."),
                        StudyCard("Elle a réussi parce qu'elle avait beaucoup révisé.", "She passed because she had studied hard.", "/ɛl a.vɛ ʁe.vi.ze/", "Explains causes/backstory behind a passé composé outcome."),
                        StudyCard("Je ne l'avais jamais vue avant cette conférence !", "I had never seen her before that conference!", "/ʒə nə la.vɛ ʒa.mɛ vy/", "Preceding COD agreement works identically: l' (la) + vue!"),
                        StudyCard("Ils s'étaient déjà rencontrés à Lyon deux ans plus tôt.", "They had already met in Lyon two years earlier.", "/il se.tɛ ʁɑ̃.kɔ̃.tʁe/", "Reflexive verbs use être in imparfait (s'était / s'étaient)."),
                        StudyCard("Tu m'avais promis de m'aider !", "You had promised to help me!", "/ty ma.vɛ pʁɔ.mi/", "Common in everyday complaints and reminders."),
                        StudyCard("Comme il avait oublié son parapluie, il a été trempé.", "Since he had forgotten his umbrella, he got soaked.", "/il a.vɛ.t‿u.bli.je/", "Use 'comme' at the start of a sentence for 'since/as'."),
                        StudyCard("Une semaine auparavant / la veille / deux jours plus tôt.", "A week prior / the night before / two days earlier.", "/la vɛj/", "Time vocabulary for storytelling: la veille (the day before) vs le lendemain (the next day).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l4_q1", QuestionKind.FILL_BLANK, "Past-before-past (être + f.pl.): « Quand je suis rentré, mes sœurs ___ déjà ___. » (partir)", null, listOf("étaient / parties", "avaient / parties", "sont / parties", "étaient / parti"), 0, "Partir uses être in imparfait (étaient) + f.pl. agreement (parties)."),
                        AssessmentQuestion("b1_u1_l4_q2", QuestionKind.FILL_BLANK, "Backstory cause: « Paul a raté le vol car il ___ son passeport. » (oublier)", null, listOf("avait oublié", "a oublié", "était oublié", "oubliait"), 0, "Forgetting happened BEFORE missing the flight → plus-que-parfait avait oublié."),
                        AssessmentQuestion("b1_u1_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the anecdote:", "Heureusement, nous avions réservé nos places la veille, car la salle affichait complet.", listOf("Thankfully they had booked seats the day before, as the venue was sold out.", "They couldn't book seats yesterday.", "The concert was cancelled the day after.", "Seats were half price at the door."), 0, "La veille = the day before; afficher complet = be sold out."),
                        AssessmentQuestion("b1_u1_l4_q4", QuestionKind.FILL_BLANK, "Reflexive plus-que-parfait: « Elles ___ très tôt pour prendre le premier bus. » (se lever)", null, listOf("s'étaient levées", "s'avaient levées", "se sont levées", "s'étaient levé"), 0, "Reflexives take être imparfait + feminine plural -ées."),
                        AssessmentQuestion("b1_u1_l4_q5", QuestionKind.MULTIPLE_CHOICE, "What does « le lendemain » mean in a narrative?", null, listOf("The next day / following day", "The day before", "Last week", "At midnight"), 0, "La veille = the day before; le lendemain = the following day."),
                        AssessmentQuestion("b1_u1_l4_q6", QuestionKind.FILL_BLANK, "Preceding DO + plus-que-parfait: « La lettre que tu m'___ envoyée est arrivée ! » (avoir)", null, listOf("avais", "étais", "as", "avait"), 0, "Envoyer uses avoir → tu m'avais envoyée."),
                        AssessmentQuestion("b1_u1_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to Claire:", "Je n'avais jamais goûté de poutine avant de visiter Montréal l'hiver dernier.", listOf("Had never tasted poutine before visiting Montreal last winter.", "Ate poutine every week in Paris.", "Disliked poutine in Montreal.", "Is cooking poutine tomorrow."), 0, "N'avais jamais goûté = had never tasted."),
                        AssessmentQuestion("b1_u1_l4_q8", QuestionKind.MULTIPLE_CHOICE, "Which clause starter means 'Since / As' and usually sits at the beginning of a sentence?", null, listOf("Comme (Comme il pleuvait, nous sommes restés.)", "Car (cannot start a sentence)", "Donc", "Malgré"), 0, "Comme leads a sentence to explain cause; car joins two clauses mid-sentence.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u1_l5",
                    unitId = "b1_u1",
                    cefr = CefrLevel.B1,
                    orderInUnit = 5,
                    title = "Logical Connectors (Cause, Effect & Contrast)",
                    subtitle = "Puisque, car, en effet, par conséquent, en revanche, pourtant",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Parce que (answers why) vs Puisque (shared/obvious 'since') vs Car (written mid-clause 'for').", "Three shades of 'because'!", "/pɥis.kə ... kaʁ/", "Puisque vous êtes déjà là, commençons ! ('Seeing as you're already here...')"),
                        StudyCard("Grâce à (+ positive noun) vs À cause de (+ negative noun) vs En raison de (+ neutral/formal noun).", "Noun-phrase cause markers for TEF/TCF Reading & Writing!", "/ɑ̃ ʁɛ.zɔ̃ də/", "En raison de travaux = Due to roadwork (neutral official style!)."),
                        StudyCard("Donc / C'est pourquoi / Par conséquent / Ainsi (consequence).", "Therefore, that's why, consequently, thus.", "/paʁ kɔ̃.se.kɑ̃/", "Elevate essays by swapping plain 'donc' for 'c'est pourquoi' or 'par conséquent'."),
                        StudyCard("Mais / Cependant / Toutefois / Néanmoins / Pourtant (contrast).", "But / however / nevertheless / yet.", "/sə.pɑ̃.dɑ̃ tu.tə.fwa/", "Pourtant adds emotional surprise ('and yet...'); toutefois adds rational qualification."),
                        StudyCard("En revanche / Par contre (on the other hand).", "Contrast two distinct realities neutrally.", "/ɑ̃ ʁə.vɑ̃ʃ/", "EXAMS PREFER 'En revanche' over casual 'Par contre' in essays and DALF/TEF/TCF!"),
                        StudyCard("Tandis que / Alors que (whereas — contrast two subjects simultaneously).", "Mon frère adore le froid, tandis que moi je préfère l'été.", "/tɑ̃.di kə/", "Essential for comparing two viewpoints in TCF Tâche 3!"),
                        StudyCard("De plus / En outre / Par ailleurs (furthermore / moreover).", "Adding an extra supporting point cleanly.", "/paʁ a.jœʁ/", "Start paragraph #2 in B1–B2 essays with En outre or Par ailleurs."),
                        StudyCard("En effet, les statistiques confirment cette tendance.", "Indeed / In fact, statistics confirm this trend.", "/ɑ̃.n‿e.fɛ/", "CAUTION: En effet means 'indeed/as proof' (strengthening a claim)—NOT 'in effect/as a result'!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u1_l5_q1", QuestionKind.FILL_BLANK, "Official neutral notice: « Le musée est fermé ___ travaux de rénovation. »", null, listOf("en raison de", "grâce à", "puisque", "car de"), 0, "En raison de + noun is the standard neutral/official cause preposition."),
                        AssessmentQuestion("b1_u1_l5_q2", QuestionKind.MULTIPLE_CHOICE, "Which 'on the other hand' connector earns higher formal style marks than 'par contre'?", null, listOf("En revanche", "C'est pourquoi", "En effet", "Car"), 0, "En revanche is polished B1–C1 standard for 'on the other hand'."),
                        AssessmentQuestion("b1_u1_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the advisor:", "Puisque vous maîtrisez déjà l'espagnol, l'apprentissage du français sera plus rapide.", listOf("Since you already know Spanish (shared fact), learning French will be faster.", "Although you know Spanish, French is slow.", "Because of Spanish, you forgot French.", "Therefore, study only grammar."), 0, "Puisque = since/seeing as (fact already known to listener)."),
                        AssessmentQuestion("b1_u1_l5_q4", QuestionKind.MULTIPLE_CHOICE, "False friend alert: what does « En effet » mean at the start of a sentence?", null, listOf("Indeed / That's right (confirms the previous statement)", "As a consequence / therefore", "On the contrary", "Surprisingly"), 0, "En effet = indeed; consequence is 'par conséquent' or 'en conséquence'."),
                        AssessmentQuestion("b1_u1_l5_q5", QuestionKind.FILL_BLANK, "Consequence connector: « La demande a doublé ; ___, les délais se sont allongés. »", null, listOf("par conséquent", "pourtant", "car", "en revanche"), 0, "Cause → effect takes par conséquent / c'est pourquoi."),
                        AssessmentQuestion("b1_u1_l5_q6", QuestionKind.FILL_BLANK, "Compare two people: « Paul parle vite, ___ Lucie articule chaque syllabe. » (whereas)", null, listOf("tandis que", "parce que", "grâce à", "en effet"), 0, "Tandis que / alors que contrast two subjects cleanly."),
                        AssessmentQuestion("b1_u1_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Il avait pourtant révisé toute la semaine ; néanmoins, l'exercice oral l'a surpris.", listOf("Even though he studied all week, the oral task still surprised him.", "Because he studied, it was easy.", "He forgot to study all week.", "In addition, the written exam was easy."), 0, "Pourtant + néanmoins both signal contrast/unexpected outcome."),
                        AssessmentQuestion("b1_u1_l5_q8", QuestionKind.FILL_BLANK, "Add another formal point: « Ce quartier est calme. ___, il est proche du métro. »", null, listOf("Par ailleurs", "Malgré cela", "À cause de", "Pourtant"), 0, "Par ailleurs / De plus / En outre introduce additional arguments.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u1_rev_1", QuestionKind.FILL_BLANK, "Double pronoun (COI + COD): « Tu as la facture ? — Oui, je ___ envoie tout de suite. » (à lui)", null, listOf("la lui", "lui la", "l'y", "le leur"), 0, "La facture (f.) = la; lui follows la → la lui."),
                AssessmentQuestion("b1_u1_rev_2", QuestionKind.FILL_BLANK, "Verb taking DE + noun: « Tu as encore des questions ? — Oui, j'___ ai deux. »", null, listOf("en", "y", "les", "leur"), 0, "Partitive + number → en."),
                AssessmentQuestion("b1_u1_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the conditional:", "Si nous avions un train direct, nous économiserions deux heures par trajet.", listOf("If we had a direct train, we'd save two hours per trip.", "Because the train is direct, we saved 2 hours.", "When the train arrives, we will save time.", "Unless it rains, take the train."), 0, "Si + imparfait → conditionnel présent."),
                AssessmentQuestion("b1_u1_rev_4", QuestionKind.FILL_BLANK, "Relative pronoun for time/place: « C'est l'été ___ nous avons visité la Corse. »", null, listOf("où", "que", "dont", "qui"), 0, "Time noun (l'été) → où."),
                AssessmentQuestion("b1_u1_rev_5", QuestionKind.FILL_BLANK, "Relative with DE: « La chanson ___ je me souviens passe à la radio ! » (se souvenir de)", null, listOf("dont", "que", "qui", "où"), 0, "Se souvenir DE → dont."),
                AssessmentQuestion("b1_u1_rev_6", QuestionKind.FILL_BLANK, "Flashback past: « Quand le médecin est entré, le patient ___ déjà ___. » (se réveiller)", null, listOf("s'était / réveillé", "s'est / réveillé", "s'avait / réveillé", "était / réveillé"), 0, "Reflexive plus-que-parfait: s'était réveillé."),
                AssessmentQuestion("b1_u1_rev_7", QuestionKind.MULTIPLE_CHOICE, "Which sentence avoids the 'Si' tense error cleanly?", null, listOf("Si tu travailles régulièrement, tu réussiras au TEF.", "Si tu travailleras régulièrement, tu réussiras.", "Si j'aurais le temps, je viendrais.", "S'elle vient demain, appelle-moi."), 0, "Type 1: Si + Présent → Futur Simple."),
                AssessmentQuestion("b1_u1_rev_8", QuestionKind.FILL_BLANK, "Formal contrast connector: « Le coût est élevé ; ___, la qualité reste inégalée. »", null, listOf("en revanche", "à cause de", "par conséquent", "en effet"), 0, "En revanche balances positive vs negative.")
            )
        ),

        CurriculumUnit(
            id = "b1_u2",
            cefr = CefrLevel.B1,
            orderInLevel = 2,
            title = "Unit 12 • Subjunctive Mood & Argumentation (NCLC 5–6)",
            description = "Master Indicative vs Subjunctive triggers, irregular subjunctive stems, conjunctions (pour que/avant que/bien que) & nuance.",
            trophyTitle = "Sorbonne Debate Seal",
            lessons = listOf(
                CurriculumLesson(
                    id = "b1_u2_l1",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 1,
                    title = "Opinion Verbs: Indicative vs Subjunctive",
                    subtitle = "Penser/croire/trouver que (+ indicative) vs negated/inverted (+ subjunctive)",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Affirmative opinion takes INDICATIVE: Je pense qu'il a raison / Je crois qu'il viendra.", "Certainty or affirmative belief takes ordinary indicative!", "/ʒə pɑ̃s kil a ʁɛ.zɔ̃/", "Unlike Spanish, French affirmative penser/croire/trouver que do NOT trigger subjunctive!"),
                        StudyCard("Negative or Inverted opinion shifts to SUBJUNCTIVE: Je ne pense pas qu'il soit prêt.", "Doubt after negating/inverting penser or croire triggers SUBJUNCTIVE!", "/ʒə nə pɑ̃s pa kil swa/", "Pensez-vous qu'il ait raison ? / Je ne crois pas qu'il puisse venir."),
                        StudyCard("Impersonal certainty = INDICATIVE: Il est certain / évident / clair qu'elle réussira.", "Facts & high certainty keep indicative!", "/il ɛ sɛʁ.tɛ̃/", "Negate it ('Il n'est pas certain qu'elle...') → switches to subjunctive!"),
                        StudyCard("Impersonal possibility/necessity = SUBJUNCTIVE: Il est possible / important / essentiel qu'il vienne.", "Necessity, judgment, or mere possibility triggers subjunctive!", "/il ɛ pɔ.sibl/", "Watch out for 'Il est probable que' → usually indicative (more likely than possible!)."),
                        StudyCard("Espérer que ALWAYS takes INDICATIVE: J'espère que tu vas bien / qu'il fera beau.", "Wait: why? Hope in French looks forward with positive expectation!", "/ʒɛs.pɛʁ kə ty va bjɛ̃/", "Top exam favorite: espérer que = indicative; souhaiter que = subjunctive!"),
                        StudyCard("Je doute qu'il sache la vérité ; Il est douteux qu'ils arrivent à temps.", "Doubt always triggers subjunctive!", "/ʒə dut kil saʃ/", "Ne pas douter que ('not doubt') = certainty → indicative!"),
                        StudyCard("Same subject shortcut: Je veux partir (NOT *Je veux que je parte*!).", "If both verbs share the SAME subject, skip 'que + subjunctive' and use INFINITIVE!", "/ʒə vø paʁ.tiʁ/", "Never say *Je voudrais que je réussisse* → Je voudrais réussir!"),
                        StudyCard("Il me semble que (+ indicative: 'it seems to me') vs Il semble que (+ subjunctive).", "Subtle personal certainty vs unverified impression.", "/il mə sɑ̃bl kə/", "Adding 'me' grounds it as your observation → indicative!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l1_q1", QuestionKind.FILL_BLANK, "Affirmative 'penser que': « À mon avis, je pense que ce projet ___ utile. » (être)", null, listOf("est", "soit", "être", "sois"), 0, "Affirmative penser/croire que expresses belief → INDICATIVE (est)."),
                        AssessmentQuestion("b1_u2_l1_q2", QuestionKind.FILL_BLANK, "Negative 'croire que': « Je ne crois pas que Paul ___ venir ce soir. » (pouvoir)", null, listOf("puisse", "peut", "pourra", "pouvait"), 0, "Negated croire expresses doubt → SUBJUNCTIVE (puisse)!"),
                        AssessmentQuestion("b1_u2_l1_q3", QuestionKind.LISTENING_CHOICE, "Listen to the advisor:", "J'espère vraiment que vous obtiendrez votre visa avant le mois de septembre.", listOf("Truly hopes you will obtain your visa before September.", "Doubts the visa will arrive in time.", "Demands that you leave in September.", "Says visas are unnecessary."), 0, "Espérer que takes indicative future (obtiendrez)."),
                        AssessmentQuestion("b1_u2_l1_q4", QuestionKind.MULTIPLE_CHOICE, "Same-subject rule: how do you say 'I want to finish early' accurately?", null, listOf("Je veux finir tôt.", "Je veux que je finisse tôt.", "Je veux que je finis tôt.", "Il faut je finir tôt."), 0, "When subject doesn't change, use direct infinitive (never *que je*!)."),
                        AssessmentQuestion("b1_u2_l1_q5", QuestionKind.FILL_BLANK, "Impersonal possibility: « Il est fort possible qu'elle ___ en retard à cause de la neige. » (être)", null, listOf("soit", "est", "sera", "était"), 0, "Il est possible que triggers subjunctive (soit)."),
                        AssessmentQuestion("b1_u2_l1_q6", QuestionKind.FILL_BLANK, "Inverted opinion question: « Pensez-vous que cette loi ___ juste ? » (être)", null, listOf("soit", "est", "serez", "était"), 0, "Inverted questions with penser/croire trigger subjunctive (or indicate genuine doubt)."),
                        AssessmentQuestion("b1_u2_l1_q7", QuestionKind.LISTENING_CHOICE, "Listen to Marie:", "Il est évident que le français ouvre des portes, même si certains doutent que ce soit rapide.", listOf("Obviously French opens doors, though some doubt it's fast.", "French rarely helps careers.", "Everyone agrees learning takes 2 weeks.", "She dislikes grammar."), 0, "Il est évident que + indicative (ouvre) vs doutent que + subjunctive (soit)."),
                        AssessmentQuestion("b1_u2_l1_q8", QuestionKind.FILL_BLANK, "Wish verb comparison: « Je souhaite que vous ___ heureux ! » (être)", null, listOf("soyez", "êtes", "serez", "étiez"), 0, "Souhaiter que takes subjunctive (unlike espérer que).")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l2",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 2,
                    title = "Subjunctive Conjugation & Key Irregulars",
                    subtitle = "Ils-stem endings, 2-stem verbs & Top 7 irregulars",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Regular stem: take ils/elles present (ils parlent, ils finissent) + -e, -es, -e, -ions, -iez, -ent.", "Same pattern works for regular -ER, -IR, -RE!", "/kil paʁl kil fi.nis/", "Notice je/tu/il/ils sound identical; nous/vous look identical to imparfait (-ions, -iez)!"),
                        StudyCard("ÊTRE: que je sois, que tu sois, qu'il soit, que nous soyons, que vous soyez, qu'ils soient.", "Most tested irregular subjunctive in all TEF/TCF exams!", "/kə ʒə swa/", "Watch spelling: soyons / soyez (no extra i after y!)."),
                        StudyCard("AVOIR: que j'aie, que tu aies, qu'il ait, que nous ayons, que vous ayez, qu'ils aient.", "Keep the 't' in qu'il ait (NOT *qu'il aie*!).", "/kə ʒɛ kil ɛ/", "Notice ayons / ayez also omit extra 'i'."),
                        StudyCard("FAIRE: que je fasse, que nous fassions ; POUVOIR: que je puisse, que nous puissions.", "Single irregular stem throughout all 6 forms!", "/kə ʒə fas ... pɥis/", "Il faut que je fasse un effort ; Pour que vous puissiez venir."),
                        StudyCard("SAVOIR: que je sache, que nous sachions ; FALLOIR: qu'il faille ; VALOIR: qu'il vaille.", "Savoir → sach-, Falloir → faill-, Valoir → vaill-.", "/kə ʒə saʃ kil faj/", "Quoi qu'il faille faire = whatever must be done."),
                        StudyCard("2-STEM VERBS (aller, venir, vouloir, prendre, boire): use NOUS stem for nous/vous!", "Aller → j'aille vs nous allions ; Venir → il vienne vs nous venions!", "/kə ʒaj ... kə nu.z‿a.jɔ̃/", "Vouloir → qu'il veuille vs que nous voulions; Prendre → qu'il prenne vs que nous prenions!"),
                        StudyCard("Boire → qu'il boive vs que nous buvions ; Voir → qu'il voie vs que nous voyions.", "Keep both stems clear in 'nous/vous'!", "/kil bwav kə nu by.vjɔ̃/", "Pronounce 'il faut que nous voyions' with clear /j/ glide."),
                        StudyCard("Il vaut mieux que tu prennes le train ; Il est indispensable qu'on agisse.", "It is better that you take...; It is essential that we act.", "/il vo mjø kə/", "Il vaut mieux que = It is better that (+ subjunctive).")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l2_q1", QuestionKind.FILL_BLANK, "Subjunctive of faire: « Il faut que nous ___ attention aux détails. »", null, listOf("fassions", "faisons", "faisions", "fassons"), 0, "Faire subjunctive stem is fass- → que nous fassions."),
                        AssessmentQuestion("b1_u2_l2_q2", QuestionKind.FILL_BLANK, "2-stem trap (aller, nous): « Il est préférable que nous ___ ensemble. »", null, listOf("allions", "aillions", "allons", "aillons"), 0, "Nous/vous of aller use regular nous stem → allions (not *aillions*)."),
                        AssessmentQuestion("b1_u2_l2_q3", QuestionKind.LISTENING_CHOICE, "Listen to the manager:", "Il est essentiel que chacun sache ses responsabilités et puisse s'exprimer.", listOf("Essential that everyone knows their duties and can speak up.", "Everyone already knew the schedule.", "Nobody wants to speak during meetings.", "Someone forgot their password."), 0, "Sache (savoir) + puisse (pouvoir)."),
                        AssessmentQuestion("b1_u2_l2_q4", QuestionKind.FILL_BLANK, "Irregular avoir (il): « Je suis ravi qu'il ___ obtenu ce poste ! »", null, listOf("ait", "aie", "a", "est"), 0, "3rd-person singular of avoir in subjunctive ends in -t: qu'il ait!"),
                        AssessmentQuestion("b1_u2_l2_q5", QuestionKind.FILL_BLANK, "Irregular vouloir (ils): « Je doute qu'ils ___ accepter cette condition. »", null, listOf("veuillent", "voulent", "veulent", "voudraient"), 0, "Ils veulent → qu'ils veuillent."),
                        AssessmentQuestion("b1_u2_l2_q6", QuestionKind.FILL_BLANK, "2-stem verb (venir, vous): « Il faut que vous ___ à l'heure demain. »", null, listOf("veniez", "vienniez", "venez", "viendrez"), 0, "Vous uses the nous-stem ven- → que vous veniez."),
                        AssessmentQuestion("b1_u2_l2_q7", QuestionKind.LISTENING_CHOICE, "Listen to the parent:", "Il vaut mieux que tu prennes un manteau ; le vent risque de souffler fort.", listOf("Better you take a coat; the wind may blow hard.", "Don't wear a coat today.", "Buy a new umbrella.", "Stay indoors all day."), 0, "Il vaut mieux que + subjunctive (prennes)."),
                        AssessmentQuestion("b1_u2_l2_q8", QuestionKind.FILL_BLANK, "Irregular être (vous): « Merci d'être là, je souhaite que vous ___ à l'aise. »", null, listOf("soyez", "êtes", "soyiez", "seriez"), 0, "Être subjunctive vous = soyez (single y, no i).")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l3",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 3,
                    title = "Conjunctions: Purpose, Time & Condition",
                    subtitle = "Pour que, afin que, avant que, jusqu'à ce que, à condition que, sans que",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Pour que / Afin que (+ Subjunctive) vs Pour / Afin de (+ Infinitive).", "Use pour QUE when subjects DIFFER; use pour/afin DE when subjects MATCH!", "/puʁ kə ... a.fɛ̃ kə/", "Je parle fort pour que tu comprennes vs Je parle fort pour me faire comprendre!"),
                        StudyCard("Avant que (+ Subjunctive) vs Avant de (+ Infinitive).", "Before someone else acts vs before I act!", "/a.vɑ̃ kə ... a.vɑ̃ də/", "Appelez-moi avant qu'il ne parte ! (Note optional literary 'ne explétif' after avant que.)"),
                        StudyCard("APRÈS QUE takes INDICATIVE (NOT subjunctive!): Après qu'il est arrivé, nous avons dîné.", "Surprise rule: 'avant que' (hypothetical) = subjunctive; 'après que' (already happened!) = INDICATIVE!", "/a.pʁɛ kə/", "And same subject: Après avoir dîné (past infinitive: après + avoir/être + PP)!"),
                        StudyCard("En attendant que / Jusqu'à ce que (+ Subjunctive).", "Restez ici jusqu'à ce que le médecin arrive / en attendant qu'il revienne.", "/ʒys.ka sə kə/", "Until an uncertain future point is reached → subjunctive."),
                        StudyCard("À condition que / Pourvu que (+ Subjunctive).", "On condition that / provided that!", "/a kɔ̃.di.sjɔ̃ kə/", "Je t'aide à condition que tu fasses ta part."),
                        StudyCard("À moins que (+ Subjunctive, often with 'ne'): À moins qu'il ne pleuve.", "Unless it rains, we'll picnic!", "/a mwɛ̃ kə/", "Notice 'ne' inside 'à moins qu'il ne pleuve' is NOT negative—it's stylistic!"),
                        StudyCard("Sans que (+ Subjunctive, NO 'pas'!): Il est parti sans que personne ne le voie.", "Without anyone seeing him (never add 'pas' after sans que!).", "/sɑ̃ kə/", "Same subject → Sans + infinitive: Il est parti sans dire au revoir."),
                        StudyCard("De peur que / De crainte que (+ Subjunctive): Ferme la fenêtre de peur qu'il n'attrape froid.", "For fear that / lest.", "/də pœʁ kə/", "Same subject → de peur de + infinitive.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l3_q1", QuestionKind.FILL_BLANK, "Different subjects (purpose): « Je répète la règle ___ tout le monde comprenne. »", null, listOf("pour que", "pour", "afin de", "pour ce que"), 0, "Subjects differ (je vs tout le monde) → pour que / afin que + subjunctive."),
                        AssessmentQuestion("b1_u2_l3_q2", QuestionKind.FILL_BLANK, "Same subject (purpose): « Elle prend des notes ___ tout retenir. »", null, listOf("afin de", "afin que", "pour que", "à condition que"), 0, "Same subject (elle = elle) → afin de / pour + infinitive."),
                        AssessmentQuestion("b1_u2_l3_q3", QuestionKind.LISTENING_CHOICE, "Listen to the contract condition:", "L'entreprise accepte le télétravail à condition que vous assistiez aux réunions du lundi.", listOf("Company allows remote work provided you attend Monday meetings.", "Remote work is completely banned.", "Meetings happen every afternoon.", "You must resign on Monday."), 0, "À condition que + subjunctive (assistiez)."),
                        AssessmentQuestion("b1_u2_l3_q4", QuestionKind.FILL_BLANK, "Wait 'until': « Gardez votre calme ___ le train reparte. »", null, listOf("jusqu'à ce que", "jusqu'à", "après que", "avant de"), 0, "Full clause with subject + verb requires jusqu'à ce que."),
                        AssessmentQuestion("b1_u2_l3_q5", QuestionKind.MULTIPLE_CHOICE, "Spot the trap: why does « Après avoir mangé, je suis sorti » NOT use 'après manger'?", null, listOf("'Après' always requires a past infinitive (après avoir/être + PP), not plain infinitive!", "Après cannot begin a sentence", "Manger needs subjunctive", "Should be avant manger"), 0, "Never say *après manger*—always après avoir/être + participle!"),
                        AssessmentQuestion("b1_u2_l3_q6", QuestionKind.FILL_BLANK, "Condition 'unless': « Nous sortons ___ un orage éclate. »", null, listOf("à moins qu'", "à condition qu'", "pourvu qu'", "sans que"), 0, "À moins que = unless (+ subjunctive)."),
                        AssessmentQuestion("b1_u2_l3_q7", QuestionKind.LISTENING_CHOICE, "Listen carefully:", "Appelle-moi avant que ton vol ne décolle, et envoie-moi un message sans que je te le demande !", listOf("Call before takeoff, and text without me asking!", "Text after landing tomorrow.", "Don't call before midnight.", "Ask the airline to wait."), 0, "Avant que + subjunctive + sans que + subjunctive."),
                        AssessmentQuestion("b1_u2_l3_q8", QuestionKind.MULTIPLE_CHOICE, "True or False for exams: 'après que' classically takes the INDICATIVE while 'avant que' takes the SUBJUNCTIVE:", null, listOf("True — because the action after 'après que' has already occurred.", "False — both take subjunctive.", "False — both take infinitive.", "Only in Quebec."), 0, "Après que + indicative (fait accompli); avant que + subjunctive.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l4",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 4,
                    title = "Concession: Bien que vs Malgré vs Cependant",
                    subtitle = "Conceding cleanly without making the #1 B1/B2 grammar mistake",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("BIEN QUE / QUOIQUE (+ Subjunctive Clause): Bien qu'il soit tard, je continue.", "Although it is late, I continue.", "/bjɛ̃ kil swa taʁ/", "Always follow Bien que / Quoique with Subject + Subjunctive Verb!"),
                        StudyCard("MALGRÉ / EN DÉPIT DE (+ Noun Phrase): Malgré le retard, l'équipe a livré à temps.", "Despite the delay, the team delivered on time.", "/mal.ɡʁe lə ʁə.taʁ/", "#1 EXAM TABOO: NEVER say *malgré que + verb*! Pair Malgré strictly with a NOUN or pronoun!"),
                        StudyCard("MÊME SI (+ Indicative!): Même s'il pleut demain, nous marcherons.", "Even if it rains tomorrow, we'll walk.", "/mɛm sil plø/", "Notice: Bien que = subjunctive; Même si = INDICATIVE (present/imparfait, never future/cond)!"),
                        StudyCard("CEPENDANT / TOUTEFOIS / NÉANMOINS (Independent sentence / clause):", "Il fait froid ; néanmoins, la vue est magnifique.", "/ne.ɑ̃.mwɛ̃/", "Links two complete independent thoughts."),
                        StudyCard("Malgré tout = In spite of everything / Even so.", "Standalone adverbial phrase at start or after verb.", "/mal.ɡʁe tu/", "J'étais épuisé, mais j'ai réussi malgré tout."),
                        StudyCard("Quoi qu'il arrive / Quel que soit le problème (+ Subjunctive).", "No matter what happens / Whatever the problem may be.", "/kɛl kə swa/", "Notice agreement on Quel(le)(s) que + être subjunctive + noun!"),
                        StudyCard("Quels que soient vos diplômes, l'expérience compte.", "Whatever your diplomas may be, experience counts.", "/kɛl kə swa vo di.plom/", "High-value formal structure for TEF Section B letters & TCF Tâche 3!"),
                        StudyCard("Il a beau essayer, il n'y arrive pas (Avoir beau + infinitive = 'no matter how hard').", "No matter how hard he tries, he can't manage it.", "/il a bo ɛ.sɛ.je/", "Idiomatic gem: Subject + avoir beau + infinitive = try in vain / although.")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l4_q1", QuestionKind.MULTIPLE_CHOICE, "Spot the ONLY grammatically valid 'although / despite' sentence:", null, listOf("Bien qu'il fasse froid, nous sortons.", "Malgré qu'il fait froid, nous sortons.", "Bien qu'il fait froid, nous sortons.", "Malgré de froid, nous sortons."), 0, "Bien que + subjunctive (fasse); never *malgré que* or *bien que + indicatif*!"),
                        AssessmentQuestion("b1_u2_l4_q2", QuestionKind.FILL_BLANK, "Noun phrase 'despite': « ___ les difficultés techniques, le direct a continué. »", null, listOf("Malgré", "Bien que", "Quoique", "Même si"), 0, "Noun phrase 'les difficultés' demands malgré (no verb!)."),
                        AssessmentQuestion("b1_u2_l4_q3", QuestionKind.LISTENING_CHOICE, "Listen to the encouraging mentor:", "Quoi qu'il arrive et quelles que soient les critiques, gardez confiance en votre travail.", listOf("Whatever happens and whatever criticism arises, keep faith in your work.", "Stop working if anyone criticizes you.", "Avoid critics by working alone.", "Change careers immediately."), 0, "Quoi qu'il arrive + quelles que soient."),
                        AssessmentQuestion("b1_u2_l4_q4", QuestionKind.FILL_BLANK, "Agreement on 'whatever': « ___ soit votre décision, je la respecterai. » (fem. décision)", null, listOf("Quelle que", "Quel que", "Quelles que", "Quoi que"), 0, "Décision is feminine singular → Quelle que soit."),
                        AssessmentQuestion("b1_u2_l4_q5", QuestionKind.FILL_BLANK, "Mood after 'même si': « Même si ce cours ___ difficile, il est passionnant ! » (être)", null, listOf("est", "soit", "sera", "serait"), 0, "Même si takes Indicative (présent or imparfait)—never future or subjunctive!"),
                        AssessmentQuestion("b1_u2_l4_q6", QuestionKind.MULTIPLE_CHOICE, "Meaning of « J'ai beau lui expliquer, il ne comprend pas »:", null, listOf("No matter how much I explain to him, he doesn't understand.", "I love explaining things nicely.", "He understood easily.", "I already explained yesterday."), 0, "Avoir beau + infinitive = although / in vain."),
                        AssessmentQuestion("b1_u2_l4_q7", QuestionKind.LISTENING_CHOICE, "Listen to the business review:", "Certes les débuts ont été modestes ; néanmoins, le chiffre d'affaires progresse déjà.", listOf("While the start was modest, revenue is nevertheless already growing.", "Sales fell below modest forecasts.", "The company closed down.", "Everything succeeded immediately."), 0, "Néanmoins = nevertheless."),
                        AssessmentQuestion("b1_u2_l4_q8", QuestionKind.FILL_BLANK, "Concessive subjunctive: « ___ nous ayons peu de temps, prenons un café ! »", null, listOf("Bien que", "Malgré", "Même si", "En dépit de"), 0, "Full clause with subjunctive (ayons) → Bien que / Quoique.")
                    )
                ),
                CurriculumLesson(
                    id = "b1_u2_l5",
                    unitId = "b1_u2",
                    cefr = CefrLevel.B1,
                    orderInUnit = 5,
                    title = "Emotions, Fear, Wishes & Subjunctive Fluency",
                    subtitle = "Être ravi que, regretter que, craindre que, il est temps que",
                    xpReward = 55,
                    plumeReward = 20,
                    studyCards = listOf(
                        StudyCard("Je suis ravi(e) / content(e) / désolé(e) que vous soyez là !", "Emotions ALWAYS trigger Subjunctive when subjects differ.", "/ʒə sɥi ʁa.vi/", "Je suis content de vous voir (same subject = de + infinitive)!"),
                        StudyCard("Nous regrettons sincèrement que votre colis ait subi un retard.", "Formal apology phrasing using Subjunctive Past (ait + PP)!", "/nuz ʁə.ɡʁɛ.tɔ̃/", "Express past feelings now: regretter que + ait/soit + participle!"),
                        StudyCard("J'ai peur qu'il ne pleuve / Je crains qu'il n'ait oublié.", "Fear expressions trigger Subjunctive (plus optional 'ne explétif').", "/ʒə kʁɛ̃ kil nɛ/", "Notice 'ne' without 'pas' after craindre/avoir peur does NOT negate!"),
                        StudyCard("Il est dommage que tu ne puisses pas venir samedi.", "It's a pity that you can't come Saturday.", "/il ɛ dɔ.maʒ kə/", "C'est dommage que / Il est surprenant que / Il est normal que + subjunctive."),
                        StudyCard("Je cherche un studio qui ait un balcon (hypothetical/ideal!).", "Relative clause seeking a desired/unconfirmed thing takes SUBJUNCTIVE!", "/œ̃ sty.djo ki ɛ/", "Compare: J'ai trouvé un studio qui A un balcon (exists = indicatif) vs Je cherche un studio qui AIT... (hypothetical = subjonctif)!"),
                        StudyCard("C'est le meilleur livre que j'aie jamais lu !", "Superlatives (le plus / le meilleur / le seul / le premier) + que + SUBJUNCTIVE!", "/kə ʒɛ ʒa.mɛ ly/", "Adding 'jamais' inside this praise means 'ever' (not never!)."),
                        StudyCard("Il est temps que nous prenions une décision.", "It's high time we made a decision.", "/il ɛ tɑ̃ kə/", "Il est temps que + subjunctive."),
                        StudyCard("Pourvu qu'il fasse beau pendant les vacances !", "Let's hope / Fingers crossed the weather's nice on vacation!", "/puʁ.vy kil fas bo/", "Pourvu que + subjunctive expresses a heartfelt hope!")
                    ),
                    testQuestions = listOf(
                        AssessmentQuestion("b1_u2_l5_q1", QuestionKind.FILL_BLANK, "Superlative + subjunctive: « C'est la plus belle ville que je ___ ! » (connaître)", null, listOf("connaisse", "connais", "connaîtrai", "connaissais"), 0, "Superlative (la plus belle) triggers subjunctive: connaisse!"),
                        AssessmentQuestion("b1_u2_l5_q2", QuestionKind.FILL_BLANK, "Same-subject emotion check: « Je suis ravi ___ participer à cet atelier ! »", null, listOf("de", "que je", "à", "pour que"), 0, "Same subject (je) → adj + de + infinitive (never *que je*)."),
                        AssessmentQuestion("b1_u2_l5_q3", QuestionKind.LISTENING_CHOICE, "Listen to the heartfelt wish:", "Pourvu que le train arrive à l'heure et qu'on ne rate pas la correspondance !", listOf("Hopes the train arrives on time and they don't miss the transfer!", "Knows the train is already delayed.", "Complains about missing the last train.", "Prefers driving instead."), 0, "Pourvu que = let's hope (+ subjunctive)."),
                        AssessmentQuestion("b1_u2_l5_q4", QuestionKind.FILL_BLANK, "Seeking an unconfirmed ideal: « Nous cherchons une assistante qui ___ parler japonais. » (savoir)", null, listOf("sache", "sait", "saura", "savait"), 0, "Seeking someone who fulfills an ideal trait → subjunctive (sache)!"),
                        AssessmentQuestion("b1_u2_l5_q5", QuestionKind.FILL_BLANK, "Formal apology in Subjunctive Past: « Je regrette que vous ___ attendre. » (devoir)", null, listOf("ayez dû", "avez dû", "ayez du", "soyez dû"), 0, "Devoir uses avoir → que vous ayez dû."),
                        AssessmentQuestion("b1_u2_l5_q6", QuestionKind.MULTIPLE_CHOICE, "In « Je crains qu'il ne pleuve », why is there a lone 'ne' without 'pas'?", null, listOf("It's the traditional 'ne explétif' after fear verbs—meaning is still 'it might rain'", "It means 'doesn't rain'", "It's a grammar typo", "It replaces 'pas'"), 0, "Ne explétif follows craindre/avoir peur/avant que/à moins que cleanly."),
                        AssessmentQuestion("b1_u2_l5_q7", QuestionKind.LISTENING_CHOICE, "Listen to Paul:", "C'est dommage que Sophie soit malade ; elle aurait adoré ce spectacle.", listOf("It's a shame Sophie is sick; she would have loved this show.", "Sophie loved the show last night.", "Everyone is sick today.", "The show was postponed."), 0, "C'est dommage que + subjunctive (soit)."),
                        AssessmentQuestion("b1_u2_l5_q8", QuestionKind.FILL_BLANK, "Complete urgency: « Il est grand temps que tu ___ ton passeport ! » (renouveler)", null, listOf("renouvelles", "renouveleras", "renouvelais", "as renouvelé"), 0, "Il est temps que + subjunctive.")
                    )
                )
            ),
            revisionTestQuestions = listOf(
                AssessmentQuestion("b1_u2_rev_1", QuestionKind.FILL_BLANK, "Affirmative vs negative belief: « Je pense qu'elle ___ raison, mais je ne crois pas qu'il ___ prêt. »", null, listOf("a / soit", "ait / est", "a / est", "ait / soit"), 0, "Affirmative → indicatif (a); negative → subjonctif (soit)."),
                AssessmentQuestion("b1_u2_rev_2", QuestionKind.FILL_BLANK, "2-stem subjunctive (nous): « Il faut que nous ___ plus de patience. » (avoir)", null, listOf("ayons", "avons", "aiyons", "aurons"), 0, "Avoir subjunctive nous = ayons."),
                AssessmentQuestion("b1_u2_rev_3", QuestionKind.LISTENING_CHOICE, "Listen to the rule:", "Bien que le règlement soit strict, personne ne peut entrer sans qu'un agent vérifie son badge.", listOf("Although the rule is strict, no one enters without an agent checking their badge.", "Badges are optional after 6 PM.", "Rules were relaxed last week.", "Only managers carry badges."), 0, "Bien que (soit) + sans que (vérifie)."),
                AssessmentQuestion("b1_u2_rev_4", QuestionKind.FILL_BLANK, "Same-subject purpose: « Je travaille dur ___ obtenir NCLC 7 ! »", null, listOf("pour", "pour que", "afin que", "bien que"), 0, "Same subject → pour / afin de + infinitive."),
                AssessmentQuestion("b1_u2_rev_5", QuestionKind.MULTIPLE_CHOICE, "Pick the error-free concession:", null, listOf("Malgré la pluie, le concert a eu lieu.", "Malgré qu'il pleut, le concert a eu lieu.", "Bien qu'il pleut, le concert a eu lieu.", "Même s'il pleuvra, nous irons."), 0, "Malgré takes a noun phrase only."),
                AssessmentQuestion("b1_u2_rev_6", QuestionKind.FILL_BLANK, "Hope comparison: « J'espère que tout ___ bien, et je souhaite que vous ___ heureux. »", null, listOf("ira / soyez", "aille / êtes", "ira / êtes", "aille / soyez"), 0, "Espérer + indicative (ira); souhaiter + subjunctive (soyez)."),
                AssessmentQuestion("b1_u2_rev_7", QuestionKind.FILL_BLANK, "Superlative + subjunctive: « C'est le seul candidat qui ___ répondre à toutes les exigences. » (pouvoir)", null, listOf("puisse", "peut", "pourra", "pouvait"), 0, "Le seul / le meilleur / le premier + que + subjunctive."),
                AssessmentQuestion("b1_u2_rev_8", QuestionKind.FILL_BLANK, "Whatever agreement: « ___ soient les obstacles, nous continuerons. » (m.pl. obstacles)", null, listOf("Quels que", "Quel que", "Quelles que", "Quoi que"), 0, "Obstacles is masculine plural → Quels que soient.")
            )
        )
    )
}
