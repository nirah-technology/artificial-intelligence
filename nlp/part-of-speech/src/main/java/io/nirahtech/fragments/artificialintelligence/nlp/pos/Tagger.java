package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.expertsystem.ExpertSystem;

/**
 * Classe permettant de taguer (étiqueter) les mots d'une phrase en fonction de leur rôle grammatical
 * à l'aide d'un système expert et d'une cache de règles simples.
 * 
 * Cette classe contient un système d'étiquetage grammatical de mots basé sur un cache de mots
 * associés à leurs étiquettes grammaticales et sur un système expert qui peut être utilisé pour
 * ajouter des règles complexes de manière extensible.
 * 
 * Un tagger (étiqueteur) analyse une phrase et attribue une étiquette grammaticale à chaque mot
 * de la phrase, en utilisant des règles simples et la cache d'étiquettes pré-remplie.
 * 
 * Exemple d'utilisation :
 * 
 * <pre>
 * Tagger tagger = Tagger.getInstance();
 * String sentence = "Le chat mange rapidement.";
 * Token[] tokens = Tokenizer.tokenize(sentence);
 * for (int i = 0; i &lt; tokens.length; i++) {
 *     Tags tag = tagger.tagWord(tokens, i);
 *     System.out.println(tokens[i] + " -> " + tag);
 * }
 * </pre>
 */
public class Tagger {

    /**
     * Instance unique de la classe `Tagger` (implémentation du patron de conception Singleton).
     */
    private static Tagger instance = null;

    /**
     * Cache contenant les mots associés à leurs étiquettes grammaticales.
     * Les mots sont associés à des étiquettes grammaticales spécifiques.
     * Cette cache permet de donner des résultats rapides sans avoir à recalculer à chaque fois.
     */
    private static final Map<String, Tags> WORDS_TAGS_CACHE = new HashMap<>();

    // Initialisation de la cache avec des mots simples et leurs étiquettes correspondantes
    static {
        WORDS_TAGS_CACHE.put("le", Tags.DET);           // Déterminant
        WORDS_TAGS_CACHE.put("chat", Tags.NOUN);        // Nom
        WORDS_TAGS_CACHE.put("mange", Tags.VERB);       // Verbe
        WORDS_TAGS_CACHE.put("rapidement", Tags.ADV);   // Adverbe
    }

    /**
     * Retourne l'instance unique de `Tagger`.
     * Implémente le patron de conception Singleton pour assurer qu'il n'y a qu'une seule instance
     * de `Tagger` dans l'application.
     * 
     * @return L'instance unique de la classe `Tagger`.
     */
    public static Tagger getInstance() {
        if (Objects.isNull(instance)) {
            instance = new Tagger();
        }
        return instance;
    }

    /**
     * Système expert utilisé pour ajouter des règles plus complexes au processus de tagging.
     */
    private final ExpertSystem expertSystem;

    /**
     * Constructeur privé pour empêcher la création d'instances multiples (patron Singleton).
     * Initialise le système expert et charge les règles.
     */
    private Tagger() {
        this.expertSystem = new ExpertSystem(null);
        this.initializeExpertSystemWithRules();
    }

    /**
     * Initialise le système expert avec des règles spécifiques.
     * Cette méthode permet d'ajouter des règles pour affiner le processus de tagging,
     * mais pour l'instant, aucune règle spécifique n'est ajoutée.
     */
    private void initializeExpertSystemWithRules() {
        this.expertSystem.addRule(null);  // Ajouter une règle (null pour l'exemple)
        // Cette ligne peut être enrichie pour ajouter des règles plus complexes.
        this.expertSystem.resolve();     // Résoudre les règles définies
    }

    /**
     * Attribue une étiquette grammaticale à un mot dans une phrase.
     * Cette méthode applique des règles simples pour déterminer l'étiquette d'un mot.
     * Par exemple, si le mot précédent est "mange", le mot actuel est probablement un adverbe.
     * 
     * @param sentence La phrase tokenisée (un tableau de `Token`).
     * @param index L'indice du mot dans la phrase.
     * @return L'étiquette grammaticale associée au mot (par exemple, `Tags.DET`, `Tags.VERB`, etc.).
     */
    public static Tags tagWord(Token[] sentence, int index) {
        
        String word = sentence[index].value();

        // Règle simple : un mot après "mange" est probablement un adverbe
        if (index > 0 && sentence[index - 1].value().equalsIgnoreCase("mange")) {
            return Tags.ADV;
        }
        // Recherche dans la cache des mots et des étiquettes
        return WORDS_TAGS_CACHE.getOrDefault(word.toLowerCase(), Tags.UNKN);
    }

    /**
     * Méthode principale pour tester le tagger.
     * Cette méthode prend une phrase, la tokenize, puis affiche chaque mot avec son étiquette grammaticale.
     * 
     * @param args Les arguments de la ligne de commande (non utilisés dans cet exemple).
     */
    public static void main(String[] args) {
        String sentence = "Le chat mange rapidement.";
        Token[] tokens = Tokenizer.tokenize(sentence);

        for (int i = 0; i < tokens.length; i++) {
            Tags tag = tagWord(tokens, i);
            System.out.println(tokens[i] + " -> " + tag);
        }
    }
}
