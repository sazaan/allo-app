package com.example.data

enum class FrenchTense(val label: String, val cefr: String, val usageTip: String) {
    PRESENT("Présent", "A1", "Facts, habits, and actions happening right now."),
    PASSE_COMPOSE("Passé composé", "A2", "Completed past actions: auxiliary (avoir/être) + past participle."),
    IMPARFAIT("Imparfait", "A2", "Ongoing past descriptions, habits, and background scenes (nous-stem + -ais/-ait/-ions/-iez/-aient)."),
    FUTUR_SIMPLE("Futur simple", "B1", "Future plans and formal predictions: infinitive stem + -ai/-as/-a/-ons/-ez/-ont."),
    CONDITIONNEL("Conditionnel", "B1", "Polite requests, hypotheses, and wishes: future stem + imparfait endings."),
    SUBJONCTIF("Subjonctif présent", "B2", "Necessity, emotion, doubt, or conjunctions like bien que / il faut que.")
}

data class VerbConjugationEntry(
    val id: String,
    val infinitive: String,
    val english: String,
    val groupLabel: String,
    val auxiliary: String,
    val usageNote: String,
    val formsByTense: Map<FrenchTense, List<String>>
)

data class ConjugationDrillItem(
    val verb: VerbConjugationEntry,
    val tense: FrenchTense,
    val pronounIndex: Int,
    val pronounLabel: String,
    val expectedForm: String,
    val ruleExplanation: String
)

object VerbConjugationCatalog {

    val pronounLabels = listOf("je / j'", "tu", "il / elle / on", "nous", "vous", "ils / elles")
    val pronounPrompts = listOf("je", "tu", "il / elle", "nous", "vous", "ils / elles")

    val verbs: List<VerbConjugationEntry> = listOf(
        VerbConjugationEntry(
            id = "etre",
            infinitive = "être",
            english = "to be",
            groupLabel = "Irregular • Essential",
            auxiliary = "avoir",
            usageNote = "Also serves as auxiliary for 17 movement verbs & all reflexive verbs.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("suis", "es", "est", "sommes", "êtes", "sont"),
                FrenchTense.PASSE_COMPOSE to listOf("ai été", "as été", "a été", "avons été", "avez été", "ont été"),
                FrenchTense.IMPARFAIT to listOf("étais", "étais", "était", "étions", "étiez", "étaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("serai", "seras", "sera", "serons", "serez", "seront"),
                FrenchTense.CONDITIONNEL to listOf("serais", "serais", "serait", "serions", "seriez", "seraient"),
                FrenchTense.SUBJONCTIF to listOf("sois", "sois", "soit", "soyons", "soyez", "soient")
            )
        ),
        VerbConjugationEntry(
            id = "avoir",
            infinitive = "avoir",
            english = "to have",
            groupLabel = "Irregular • Essential",
            auxiliary = "avoir",
            usageNote = "Used in idioms like avoir faim, avoir soif, avoir besoin de, avoir raison.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("ai", "as", "a", "avons", "avez", "ont"),
                FrenchTense.PASSE_COMPOSE to listOf("ai eu", "as eu", "a eu", "avons eu", "avez eu", "ont eu"),
                FrenchTense.IMPARFAIT to listOf("avais", "avais", "avait", "avions", "aviez", "avaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("aurai", "auras", "aura", "aurons", "aurez", "auront"),
                FrenchTense.CONDITIONNEL to listOf("aurais", "aurais", "aurait", "aurions", "auriez", "auraient"),
                FrenchTense.SUBJONCTIF to listOf("aie", "aies", "ait", "ayons", "ayez", "aient")
            )
        ),
        VerbConjugationEntry(
            id = "aller",
            infinitive = "aller",
            english = "to go",
            groupLabel = "Irregular (-er)",
            auxiliary = "être",
            usageNote = "Forms the futur proche (je vais + infinitive) and takes être in past tenses.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("vais", "vas", "va", "allons", "allez", "vont"),
                FrenchTense.PASSE_COMPOSE to listOf("suis allé(e)", "es allé(e)", "est allé(e)", "sommes allé(e)s", "êtes allé(e)(s)", "sont allé(e)s"),
                FrenchTense.IMPARFAIT to listOf("allais", "allais", "allait", "allions", "alliez", "allaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("irai", "iras", "ira", "irons", "irez", "iront"),
                FrenchTense.CONDITIONNEL to listOf("irais", "irais", "irait", "irions", "iriez", "iraient"),
                FrenchTense.SUBJONCTIF to listOf("aille", "ailles", "aille", "allions", "alliez", "aillent")
            )
        ),
        VerbConjugationEntry(
            id = "faire",
            infinitive = "faire",
            english = "to do / make",
            groupLabel = "3e groupe irrégulier",
            auxiliary = "avoir",
            usageNote = "Watch « vous faites » (never faisez) and future stem « fer- ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("fais", "fais", "fait", "faisons", "faites", "font"),
                FrenchTense.PASSE_COMPOSE to listOf("ai fait", "as fait", "a fait", "avons fait", "avez fait", "ont fait"),
                FrenchTense.IMPARFAIT to listOf("faisais", "faisais", "faisait", "faisions", "faisiez", "faisaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("ferai", "feras", "fera", "ferons", "ferez", "feront"),
                FrenchTense.CONDITIONNEL to listOf("ferais", "ferais", "ferait", "ferions", "feriez", "feraient"),
                FrenchTense.SUBJONCTIF to listOf("fasse", "fasses", "fasse", "fassions", "fassiez", "fassent")
            )
        ),
        VerbConjugationEntry(
            id = "pouvoir",
            infinitive = "pouvoir",
            english = "to be able to / can",
            groupLabel = "3e groupe modal",
            auxiliary = "avoir",
            usageNote = "« Pourriez-vous... ? » is the gold standard for polite French requests.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("peux", "peux", "peut", "pouvons", "pouvez", "peuvent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai pu", "as pu", "a pu", "avons pu", "avez pu", "ont pu"),
                FrenchTense.IMPARFAIT to listOf("pouvais", "pouvais", "pouvait", "pouvions", "pouviez", "pouvaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("pourrai", "pourras", "pourra", "pourrons", "pourrez", "pourront"),
                FrenchTense.CONDITIONNEL to listOf("pourrais", "pourrais", "pourrait", "pourrions", "pourriez", "pourraient"),
                FrenchTense.SUBJONCTIF to listOf("puisse", "puisses", "puisse", "puissions", "puissiez", "puissent")
            )
        ),
        VerbConjugationEntry(
            id = "vouloir",
            infinitive = "vouloir",
            english = "to want",
            groupLabel = "3e groupe modal",
            auxiliary = "avoir",
            usageNote = "Use conditional « je voudrais » in shops & cafés rather than « je veux ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("veux", "veux", "veut", "voulons", "voulez", "veulent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai voulu", "as voulu", "a voulu", "avons voulu", "avez voulu", "ont voulu"),
                FrenchTense.IMPARFAIT to listOf("voulais", "voulais", "voulait", "voulions", "vouliez", "voulaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("voudrai", "voudras", "voudra", "voudrons", "voudrez", "voudront"),
                FrenchTense.CONDITIONNEL to listOf("voudrais", "voudrais", "voudrait", "voudrions", "voudriez", "voudraient"),
                FrenchTense.SUBJONCTIF to listOf("veuille", "veuilles", "veuille", "voulions", "vouliez", "veuillent")
            )
        ),
        VerbConjugationEntry(
            id = "devoir",
            infinitive = "devoir",
            english = "must / to have to / owe",
            groupLabel = "3e groupe modal",
            auxiliary = "avoir",
            usageNote = "Past participle « dû » takes a circumflex accent in masculine singular!",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("dois", "dois", "doit", "devons", "devez", "doivent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai dû", "as dû", "a dû", "avons dû", "avez dû", "ont dû"),
                FrenchTense.IMPARFAIT to listOf("devais", "devais", "devait", "devions", "deviez", "devaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("devrai", "devras", "devra", "devrons", "devrez", "devront"),
                FrenchTense.CONDITIONNEL to listOf("devrais", "devrais", "devrait", "devrions", "devriez", "devraient"),
                FrenchTense.SUBJONCTIF to listOf("doive", "doives", "doive", "devions", "deviez", "doivent")
            )
        ),
        VerbConjugationEntry(
            id = "savoir",
            infinitive = "savoir",
            english = "to know (facts / how to)",
            groupLabel = "3e groupe irrégulier",
            auxiliary = "avoir",
            usageNote = "Contrast with connaître (people/places); « j'ai su » can mean 'I found out'.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("sais", "sais", "sait", "savons", "savez", "savent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai su", "as su", "a su", "avons su", "avez su", "ont su"),
                FrenchTense.IMPARFAIT to listOf("savais", "savais", "savait", "savions", "saviez", "savaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("saurai", "sauras", "saura", "saurons", "saurez", "sauront"),
                FrenchTense.CONDITIONNEL to listOf("saurais", "saurais", "saurait", "saurions", "sauriez", "sauraient"),
                FrenchTense.SUBJONCTIF to listOf("sache", "saches", "sache", "sachions", "sachiez", "sachent")
            )
        ),
        VerbConjugationEntry(
            id = "prendre",
            infinitive = "prendre",
            english = "to take / order",
            groupLabel = "3e groupe (-dre)",
            auxiliary = "avoir",
            usageNote = "Same pattern for apprendre, comprendre, entreprendre, surprendre.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("prends", "prends", "prend", "prenons", "prenez", "prennent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai pris", "as pris", "a pris", "avons pris", "avez pris", "ont pris"),
                FrenchTense.IMPARFAIT to listOf("prenais", "prenais", "prenait", "prenions", "preniez", "prenaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("prendrai", "prendras", "prendra", "prendrons", "prendrez", "prendront"),
                FrenchTense.CONDITIONNEL to listOf("prendrais", "prendrais", "prendrait", "prendrions", "prendriez", "prendraient"),
                FrenchTense.SUBJONCTIF to listOf("prenne", "prennes", "prenne", "prenions", "preniez", "prennent")
            )
        ),
        VerbConjugationEntry(
            id = "venir",
            infinitive = "venir",
            english = "to come",
            groupLabel = "3e groupe (être)",
            auxiliary = "être",
            usageNote = "« Venir de + infinitive » expresses the recent past ('just did something').",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("viens", "viens", "vient", "venons", "venez", "viennent"),
                FrenchTense.PASSE_COMPOSE to listOf("suis venu(e)", "es venu(e)", "est venu(e)", "sommes venu(e)s", "êtes venu(e)(s)", "sont venu(e)s"),
                FrenchTense.IMPARFAIT to listOf("venais", "venais", "venait", "venions", "veniez", "venaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("viendrai", "viendras", "viendra", "viendrons", "viendrez", "viendront"),
                FrenchTense.CONDITIONNEL to listOf("viendrais", "viendrais", "viendrait", "viendrions", "viendriez", "viendraient"),
                FrenchTense.SUBJONCTIF to listOf("vienne", "viennes", "vienne", "venions", "veniez", "viennent")
            )
        ),
        VerbConjugationEntry(
            id = "parler",
            infinitive = "parler",
            english = "to speak / talk",
            groupLabel = "1er groupe (-er régulier)",
            auxiliary = "avoir",
            usageNote = "Model for ~90% of French verbs: endings -e, -es, -e, -ons, -ez, -ent.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("parle", "parles", "parle", "parlons", "parlez", "parlent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai parlé", "as parlé", "a parlé", "avons parlé", "avez parlé", "ont parlé"),
                FrenchTense.IMPARFAIT to listOf("parlais", "parlais", "parlait", "parlions", "parliez", "parlaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("parlerai", "parleras", "parlera", "parlerons", "parlerez", "parleront"),
                FrenchTense.CONDITIONNEL to listOf("parlerais", "parlerais", "parlerait", "parlerions", "parleriez", "parleraient"),
                FrenchTense.SUBJONCTIF to listOf("parle", "parles", "parle", "parlions", "parliez", "parlent")
            )
        ),
        VerbConjugationEntry(
            id = "finir",
            infinitive = "finir",
            english = "to finish",
            groupLabel = "2e groupe (-ir / -iss-)",
            auxiliary = "avoir",
            usageNote = "Regular -ir verbs insert -iss- in plural present, imparfait, and subjunctive.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("finis", "finis", "finit", "finissons", "finissez", "finissent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai fini", "as fini", "a fini", "avons fini", "avez fini", "ont fini"),
                FrenchTense.IMPARFAIT to listOf("finissais", "finissais", "finissait", "finissions", "finissiez", "finissaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("finirai", "finiras", "finira", "finirons", "finirez", "finiront"),
                FrenchTense.CONDITIONNEL to listOf("finirais", "finirais", "finirait", "finirions", "finiriez", "finiraient"),
                FrenchTense.SUBJONCTIF to listOf("finisse", "finisses", "finisse", "finissions", "finissiez", "finissent")
            )
        ),
        VerbConjugationEntry(
            id = "vendre",
            infinitive = "vendre",
            english = "to sell",
            groupLabel = "3e groupe (-re régulier)",
            auxiliary = "avoir",
            usageNote = "Model for attendre, entendre, répondre, perdre (no extra -t in il vend!).",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("vends", "vends", "vend", "vendons", "vendez", "vendent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai vendu", "as vendu", "a vendu", "avons vendu", "avez vendu", "ont vendu"),
                FrenchTense.IMPARFAIT to listOf("vendais", "vendais", "vendait", "vendions", "vendiez", "vendaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("vendrai", "vendras", "vendra", "vendrons", "vendrez", "vendront"),
                FrenchTense.CONDITIONNEL to listOf("vendrais", "vendrais", "vendrait", "vendrions", "vendriez", "vendraient"),
                FrenchTense.SUBJONCTIF to listOf("vende", "vendes", "vende", "vendions", "vendiez", "vendent")
            )
        ),
        VerbConjugationEntry(
            id = "se_lever",
            infinitive = "se lever",
            english = "to get up / stand up",
            groupLabel = "Pronominal (-er)",
            auxiliary = "être",
            usageNote = "Always conjugated with être in compound tenses; stem adds è before silent -e.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("me lève", "te lèves", "se lève", "nous levons", "vous levez", "se lèvent"),
                FrenchTense.PASSE_COMPOSE to listOf("me suis levé(e)", "t'es levé(e)", "s'est levé(e)", "nous sommes levé(e)s", "vous êtes levé(e)(s)", "se sont levé(e)s"),
                FrenchTense.IMPARFAIT to listOf("me levais", "te levais", "se levait", "nous levions", "vous leviez", "se levaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("me lèverai", "te lèveras", "se lèvera", "nous lèverons", "vous lèverez", "se lèveront"),
                FrenchTense.CONDITIONNEL to listOf("me lèverais", "te lèverais", "se lèverait", "nous lèverions", "vous lèveriez", "se lèveraient"),
                FrenchTense.SUBJONCTIF to listOf("me lève", "te lèves", "se lève", "nous levions", "vous leviez", "se lèvent")
            )
        ),
        VerbConjugationEntry(
            id = "boire",
            infinitive = "boire",
            english = "to drink",
            groupLabel = "3e groupe irrégulier",
            auxiliary = "avoir",
            usageNote = "Stem shifts to buv- in nous/vous present & imparfait, boiv- in ils & subjunctive.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("bois", "bois", "boit", "buvons", "buvez", "boivent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai bu", "as bu", "a bu", "avons bu", "avez bu", "ont bu"),
                FrenchTense.IMPARFAIT to listOf("buvais", "buvais", "buvait", "buvions", "buviez", "buvaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("boirai", "boiras", "boira", "boirons", "boirez", "boiront"),
                FrenchTense.CONDITIONNEL to listOf("boirais", "boirais", "boirait", "boirions", "boiriez", "boiraient"),
                FrenchTense.SUBJONCTIF to listOf("boive", "boives", "boive", "buvions", "buviez", "boivent")
            )
        ),
        VerbConjugationEntry(
            id = "voir",
            infinitive = "voir",
            english = "to see",
            groupLabel = "3e groupe irrégulier",
            auxiliary = "avoir",
            usageNote = "Notice double -rr- in future/conditional (verrai) and -y- in voyons/voyez.",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("vois", "vois", "voit", "voyons", "voyez", "voient"),
                FrenchTense.PASSE_COMPOSE to listOf("ai vu", "as vu", "a vu", "avons vu", "avez vu", "ont vu"),
                FrenchTense.IMPARFAIT to listOf("voyais", "voyais", "voyait", "voyions", "voyiez", "voyaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("verrai", "verras", "verra", "verrons", "verrez", "verront"),
                FrenchTense.CONDITIONNEL to listOf("verrais", "verrais", "verrait", "verrions", "verriez", "verraient"),
                FrenchTense.SUBJONCTIF to listOf("voie", "voies", "voie", "voyions", "voyiez", "voient")
            )
        ),
        VerbConjugationEntry(
            id = "lire",
            infinitive = "lire",
            english = "to read",
            groupLabel = "3e groupe (-re)",
            auxiliary = "avoir",
            usageNote = "Adds -s- between vowels (nous lisons, ils lisent); past participle is « lu ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("lis", "lis", "lit", "lisons", "lisez", "lisent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai lu", "as lu", "a lu", "avons lu", "avez lu", "ont lu"),
                FrenchTense.IMPARFAIT to listOf("lisais", "lisais", "lisait", "lisions", "lisiez", "lisaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("lirai", "liras", "lira", "lirons", "lirez", "liront"),
                FrenchTense.CONDITIONNEL to listOf("lirais", "lirais", "lirait", "lirions", "liriez", "liraient"),
                FrenchTense.SUBJONCTIF to listOf("lise", "lises", "lise", "lisions", "lisiez", "lisent")
            )
        ),
        VerbConjugationEntry(
            id = "ecrire",
            infinitive = "écrire",
            english = "to write",
            groupLabel = "3e groupe (-ire)",
            auxiliary = "avoir",
            usageNote = "Adds -v- in plural forms (nous écrivons); past participle is « écrit ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("écris", "écris", "écrit", "écrivons", "écrivez", "écrivent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai écrit", "as écrit", "a écrit", "avons écrit", "avez écrit", "ont écrit"),
                FrenchTense.IMPARFAIT to listOf("écrivais", "écrivais", "écrivait", "écrivions", "écriviez", "écrivaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("écrirai", "écriras", "écrira", "écrirons", "écrirez", "écriront"),
                FrenchTense.CONDITIONNEL to listOf("écrirais", "écrirais", "écrirait", "écririons", "écririez", "écriraient"),
                FrenchTense.SUBJONCTIF to listOf("écrive", "écrives", "écrive", "écrivions", "écriviez", "écrivent")
            )
        ),
        VerbConjugationEntry(
            id = "dire",
            infinitive = "dire",
            english = "to say / tell",
            groupLabel = "3e groupe irrégulier",
            auxiliary = "avoir",
            usageNote = "Watch « vous dites » (irregular!), unlike « nous disons / ils disent ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("dis", "dis", "dit", "disons", "dites", "disent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai dit", "as dit", "a dit", "avons dit", "avez dit", "ont dit"),
                FrenchTense.IMPARFAIT to listOf("disais", "disais", "disait", "disions", "disiez", "disaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("dirai", "diras", "dira", "dirons", "direz", "diront"),
                FrenchTense.CONDITIONNEL to listOf("dirais", "dirais", "dirait", "dirions", "diriez", "diraient"),
                FrenchTense.SUBJONCTIF to listOf("dise", "dises", "dise", "disions", "disiez", "disent")
            )
        ),
        VerbConjugationEntry(
            id = "connaitre",
            infinitive = "connaître",
            english = "to know (people / places)",
            groupLabel = "3e groupe (-aître)",
            auxiliary = "avoir",
            usageNote = "Traditional spelling keeps circumflex î before t (« il connaît »); past participle « connu ».",
            formsByTense = mapOf(
                FrenchTense.PRESENT to listOf("connais", "connais", "connaît", "connaissons", "connaissez", "connaissent"),
                FrenchTense.PASSE_COMPOSE to listOf("ai connu", "as connu", "a connu", "avons connu", "avez connu", "ont connu"),
                FrenchTense.IMPARFAIT to listOf("connaissais", "connaissais", "connaissait", "connaissions", "connaissiez", "connaissaient"),
                FrenchTense.FUTUR_SIMPLE to listOf("connaîtrai", "connaîtras", "connaîtra", "connaîtrons", "connaîtrez", "connaîtront"),
                FrenchTense.CONDITIONNEL to listOf("connaîtrais", "connaîtrais", "connaîtrait", "connaîtrions", "connaîtriez", "connaîtraient"),
                FrenchTense.SUBJONCTIF to listOf("connaisse", "connaisses", "connaisse", "connaissions", "connaissiez", "connaissent")
            )
        )
    )

    fun generateDrillItems(
        tenseFilter: FrenchTense? = null,
        count: Int = 8
    ): List<ConjugationDrillItem> {
        val tenses = if (tenseFilter != null) listOf(tenseFilter) else FrenchTense.entries
        val pool = mutableListOf<ConjugationDrillItem>()
        for (verb in verbs) {
            for (tense in tenses) {
                val forms = verb.formsByTense[tense] ?: continue
                forms.forEachIndexed { idx, rawForm ->
                    // Skip parenthesized optional agreements in drill target for clean exact typing
                    if ("(" !in rawForm) {
                        val pronoun = pronounPrompts[idx]
                        pool += ConjugationDrillItem(
                            verb = verb,
                            tense = tense,
                            pronounIndex = idx,
                            pronounLabel = pronoun,
                            expectedForm = rawForm,
                            ruleExplanation = "${verb.infinitive} (${tense.label}) • ${tense.usageTip}"
                        )
                    }
                }
            }
        }
        return pool.shuffled().take(count)
    }

    fun normalizeForm(input: String): String =
        input.trim().lowercase().replace(Regex("\\s+"), " ").replace('’', '\'')
}
