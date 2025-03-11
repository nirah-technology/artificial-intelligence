package io.nirahtech.artificialintelligence.neuralnetwork.transformers.gpt;

/**
 * Constructeur de modèle GPT (Generative Pretrained Transformer) permettant de configurer et instancier un modèle.
 * Ce builder permet d'ajuster divers hyperparamètres afin d'optimiser l'entraînement et l'inférence.
 */
public final class GPTBuilder {
    
    /**
     * Nombre de têtes d'attention dans le modèle.
     * Une valeur plus élevée permet une meilleure compréhension du contexte.
     */
    private int numAttentionHeads = 16;
    
    /**
     * Taille de la représentation cachée (hidden size).
     * Une valeur plus grande améliore l'apprentissage des représentations.
     */
    private int hiddenSize = 1024;
    
    /**
     * Nombre de couches du transformeur.
     * Un plus grand nombre de couches permet une meilleure capacité d'apprentissage profond.
     */
    private int numLayers = 24;
    
    /**
     * Taux d'apprentissage du modèle.
     * Ajusté pour garantir une convergence stable.
     */
    private double learningRate = 0.0003;
    
    /**
     * Premier paramètre de la fonction d'optimisation Adam.
     * Définit la pondération du premier moment.
     */
    private double beta1 = 0.9;
    
    /**
     * Deuxième paramètre de la fonction d'optimisation Adam.
     * Légèrement réduit pour une meilleure adaptation du modèle.
     */
    private double beta2 = 0.98;
    
    /**
     * Valeur epsilon pour la stabilité numérique dans Adam.
     * Une valeur plus petite réduit les erreurs d'arrondi.
     */
    private double epsilon = 1e-9;

    /**
     * Constructeur par défaut de GPTBuilder.
     */
    public GPTBuilder() {
    }

    /**
     * Définit le nombre de têtes d'attention.
     * @param numAttentionHeads Nombre de têtes d'attention.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder numAttentionHeads(int numAttentionHeads) {
        this.numAttentionHeads = numAttentionHeads;
        return this;
    }

    /**
     * Définit la taille de la couche cachée.
     * @param hiddenSize Taille de la couche cachée.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder hiddenSize(int hiddenSize) {
        this.hiddenSize = hiddenSize;
        return this;
    }

    /**
     * Définit le nombre de couches du transformeur.
     * @param numLayers Nombre de couches.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder numLayers(int numLayers) {
        this.numLayers = numLayers;
        return this;
    }

    /**
     * Définit le taux d'apprentissage.
     * @param learningRate Taux d'apprentissage.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder learningRate(double learningRate) {
        this.learningRate = learningRate;
        return this;
    }

    /**
     * Définit la valeur du paramètre beta1 pour Adam.
     * @param beta1 Valeur de beta1.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder beta1(double beta1) {
        this.beta1 = beta1;
        return this;
    }

    /**
     * Définit la valeur du paramètre beta2 pour Adam.
     * @param beta2 Valeur de beta2.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder beta2(double beta2) {
        this.beta2 = beta2;
        return this;
    }

    /**
     * Définit la valeur epsilon pour Adam.
     * @param epsilon Valeur de epsilon.
     * @return L'instance actuelle de GPTBuilder.
     */
    public GPTBuilder epsilon(double epsilon) {
        this.epsilon = epsilon;
        return this;
    }

    /**
     * Construit et retourne une instance de GenerativePretrainedTransformer avec les paramètres spécifiés.
     * @return Une instance configurée de GenerativePretrainedTransformer.
     */
    public GenerativePretrainedTransformer build() {
        // return new GenerativePretrainedTransformer(
        //     numAttentionHeads,
        //     hiddenSize,
        //     numLayers,
        //     learningRate,
        //     beta1,
        //     beta2,
        //     epsilon
        // );

        return null;
    }
}