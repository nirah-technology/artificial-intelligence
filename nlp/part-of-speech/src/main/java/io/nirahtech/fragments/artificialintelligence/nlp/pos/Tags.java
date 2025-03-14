package io.nirahtech.fragments.artificialintelligence.nlp.pos;

/**
 * Enumération représentant les différentes étiquettes grammaticales (tags) utilisées pour
 * marquer les rôles des mots dans une phrase. Ces étiquettes sont principalement utilisées
 * dans le cadre du traitement du langage naturel (NLP) pour effectuer des analyses syntaxiques
 * et grammaticales des phrases.
 * 
 * Chaque valeur de l'énumération correspond à une catégorie grammaticale spécifique, telle qu'un
 * nom, un verbe, un adjectif, un adverbe, etc. Ces tags sont utilisés pour étiqueter les tokens
 * (mots) d'une phrase afin de faciliter des analyses plus approfondies comme la détection de la
 * structure grammaticale ou la sémantique d'une phrase.
 * 
 * Exemple d'utilisation :
 * <pre>
 * Tags tag = Tags.VERB;
 * System.out.println(tag); // Affichera : VERB
 * </pre>
 */
public enum Tags {
    
    /**
     * Déterminant. (ex : "le", "un", "une")
     */
    DET,    // Déterminant

    /**
     * Nom. (ex : "chat", "chien", "voiture")
     */
    NOUN,   // Nom

    /**
     * Verbe. (ex : "mange", "court", "parle")
     */
    VERB,   // Verbe

    /**
     * Adverbe. (ex : "rapidement", "lentement")
     */
    ADV,    // Adverbe

    /**
     * Adjectif. (ex : "grand", "intéressant", "rouge")
     */
    ADJ,    // Adjectif

    /**
     * Pronom. (ex : "il", "elle", "nous")
     */
    PRON,   // Pronom

    /**
     * Numéral. (ex : "un", "deux", "trois")
     */
    NUM,    // Numéral

    /**
     * Préposition. (ex : "sur", "dans", "avec")
     */
    PREP,   // Préposition

    /**
     * Conjonction. (ex : "et", "mais", "ou")
     */
    CONJ,   // Conjonction

    /**
     * Interjection. (ex : "ah", "oh", "hein")
     */
    INTJ,   // Interjection

    /**
     * Verbe auxiliaire. (ex : "être", "avoir", "faire")
     */
    AUX,    // Verbe auxiliaire

    /**
     * Ponctuation. (ex : ".", ",", "!", "?")
     */
    PUNC,   // Ponctuation

    /**
     * Particule. (ex : "ne", "pas", "que")
     */
    PART,   // Particule

    /**
     * Autres catégories non définies explicitement. 
     * Utilisé pour les mots ou symboles qui ne peuvent pas être classifiés dans les autres catégories.
     */
    UNKN       // Autres
}
