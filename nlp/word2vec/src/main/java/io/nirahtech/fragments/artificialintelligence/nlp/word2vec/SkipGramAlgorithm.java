package io.nirahtech.fragments.artificialintelligence.nlp.word2vec;

/**
 * Implémentation de l'algorithme Skip-Gram utilisé dans Word2Vec.
 * <p>
 * L'algorithme Skip-Gram est une approche d'apprentissage non supervisé permettant
 * de représenter les mots sous forme de vecteurs continus dans un espace multidimensionnel.
 * Il fonctionne en prédisant le contexte d'un mot donné dans une fenêtre définie autour de celui-ci.
 * </p>
 * <p>
 * Cette classe encapsule la logique de l'algorithme Skip-Gram en utilisant une instance de {@link Trainer}
 * pour l'entraînement du modèle et une instance de {@link Vocabulary} pour la gestion des mots et des indices.
 * </p>
 *
 * @see Algorithm
 * @see Trainer
 * @see Vocabulary
 */
public class SkipGramAlgorithm implements Algorithm {
    private final Trainer trainer;
    private final Vocabulary vocabulary;
    
    /**
     * Constructeur de la classe SkipGramAlgorithm.
     * <p>
     * Initialise le modèle Skip-Gram avec un vocabulaire donné et crée un entraîneur associé.
     * </p>
     *
     * @param vocabulary L'objet {@link Vocabulary} contenant les mots et leurs indices respectifs.
     *                   Il est utilisé pour encoder les mots en vecteurs.
     */
    public SkipGramAlgorithm(final Vocabulary vocabulary) {
        this.vocabulary = vocabulary;
        this.trainer = new Trainer(vocabulary);
    }
    
    /**
     * Prédit la représentation vectorielle d'un mot donné en utilisant le modèle entraîné.
     * <p>
     * Cette méthode encode le mot en une représentation one-hot vectorielle et la transmet au modèle
     * entraîné pour obtenir une représentation continue dans l'espace vectoriel.
     * </p>
     *
     * @param word Le mot pour lequel générer un vecteur de représentation.
     * @return Un tableau de doubles représentant le vecteur du mot dans l'espace d'embedding.
     *         Si le mot n'existe pas dans le vocabulaire, un tableau vide est retourné.
     */
    @Override
    public double[] predict(String word) {
        Integer index = this.vocabulary.getIndex(word);
        if (index == null) return new double[0];
        double[] inputVector = new double[this.vocabulary.size()];
        inputVector[index] = 1.0;
        return this.trainer.getModel().evaluate(inputVector);
    }
}
