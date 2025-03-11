package io.nirahtech.artificialintelligence.neuralnetwork.transformers.bert;

/**
 * {@code BERTBuilder} est une classe permettant de construire une instance de {@code BidirectionalEncoderRepresentationsTransformer}
 * avec une configuration personnalisable. Elle suit le patron de conception "Builder" pour permettre une
 * initialisation fluide et modulaire des paramètres du modèle BERT.
 * <p>
 * Par défaut, le builder est initialisé avec des valeurs standards utilisées dans la version de base de BERT.
 * </p>
 * 
 * <h2>Exemple d'utilisation :</h2>
 * <pre>{@code
 * BidirectionalEncoderRepresentationsTransformer bert = new BERTBuilder()
 *     .numAttentionHeads(16)
 *     .hiddenSize(1024)
 *     .numLayers(24)
 *     .learningRate(0.0005)
 *     .build();
 * }</pre>
 * 
 * @author Nirah-Tech
 * @version 1.0
 * @since 2025
 */
public final class BERTBuilder {

    /**
     * Nombre de têtes d'attention utilisées dans chaque couche de l'encodeur Transformer.
     * <p>
     * Plus il y a de têtes, plus le modèle peut capturer différentes représentations des relations entre les tokens.
     * Cependant, cela augmente la complexité computationnelle.
     * </p>
     * <b>Condition recommandée :</b> {@code hiddenSize} doit être un multiple de {@code numAttentionHeads}.
     * <p>Valeur par défaut : 12</p>
     */
    private int numAttentionHeads = 12;

    /**
     * Taille de l'espace latent (dimension des vecteurs de représentation des tokens).
     * <p>
     * Chaque token est encodé sous forme de vecteur de cette dimension avant d'être traité par le modèle.
     * Un hidden size plus grand permet de capturer plus d'informations, mais augmente les besoins en mémoire.
     * </p>
     * <p>Valeur standard pour BERT : 768</p>
     */
    private int hiddenSize = 768;

    /**
     * Nombre de couches de l'encodeur Transformer.
     * <p>
     * Chaque couche applique des opérations d'attention et de normalisation sur les entrées.
     * Plus de couches permettent un meilleur apprentissage des relations complexes entre les tokens,
     * mais augmentent la latence et la complexité du modèle.
     * </p>
     * <p>Valeur par défaut pour BERT : 12</p>
     */
    private int numLayers = 12;

    /**
     * Taux d'apprentissage utilisé pour l'entraînement du modèle avec l'optimiseur Adam.
     * <p>
     * Un taux d'apprentissage trop élevé peut rendre l'entraînement instable, tandis qu'un taux trop bas
     * ralentit la convergence du modèle.
     * </p>
     * <p>Valeur typique : 0.001</p>
     */
    private double learningRate = 0.001;

    /**
     * Coefficient du premier moment pour l'optimiseur Adam.
     * <p>
     * Il contrôle la pondération du passé des gradients dans le calcul du moment d'ordre 1.
     * Une valeur proche de 1 favorise une mémoire longue, tandis qu'une valeur plus basse permet un réajustement rapide.
     * </p>
     * <p>Valeur par défaut : 0.9</p>
     */
    private double beta1 = 0.9;

    /**
     * Coefficient du second moment pour l'optimiseur Adam.
     * <p>
     * Il ajuste la correction de la variance des gradients. Une valeur proche de 1 réduit la variance et stabilise
     * l'entraînement, tandis qu'une valeur plus basse accélère l'adaptation.
     * </p>
     * <p>Valeur par défaut : 0.999</p>
     */
    private double beta2 = 0.999;

    /**
     * Terme de stabilité ajouté dans l'optimiseur Adam pour éviter les divisions par zéro.
     * <p>Valeur standard : 1e-8</p>
     */
    private double epsilon = 1e-8;

    /**
     * Constructeur par défaut du {@code BERTBuilder}.
     * <p>Il initialise les paramètres avec des valeurs par défaut.</p>
     */
    public BERTBuilder() {
    }

    /**
     * Définit le nombre de têtes d'attention dans chaque couche Transformer.
     *
     * @param numAttentionHeads Nombre de têtes d'attention (doit être un diviseur de {@code hiddenSize}).
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder numAttentionHeads(int numAttentionHeads) {
        this.numAttentionHeads = numAttentionHeads;
        return this;
    }

    /**
     * Définit la taille cachée (hidden size) des représentations des tokens.
     *
     * @param hiddenSize Taille des vecteurs de représentation des tokens.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder hiddenSize(int hiddenSize) {
        this.hiddenSize = hiddenSize;
        return this;
    }

    /**
     * Définit le nombre de couches du modèle.
     *
     * @param numLayers Nombre de couches d'encodeur Transformer.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder numLayers(int numLayers) {
        this.numLayers = numLayers;
        return this;
    }

    /**
     * Définit le taux d'apprentissage pour l'entraînement du modèle.
     *
     * @param learningRate Taux d'apprentissage pour l'optimiseur.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder learningRate(double learningRate) {
        this.learningRate = learningRate;
        return this;
    }

    /**
     * Définit le coefficient beta1 pour l'optimiseur Adam.
     *
     * @param beta1 Coefficient du premier moment.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder beta1(double beta1) {
        this.beta1 = beta1;
        return this;
    }

    /**
     * Définit le coefficient beta2 pour l'optimiseur Adam.
     *
     * @param beta2 Coefficient du second moment.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder beta2(double beta2) {
        this.beta2 = beta2;
        return this;
    }

    /**
     * Définit la valeur epsilon utilisée pour la stabilité numérique.
     *
     * @param epsilon Valeur epsilon ajoutée dans l'optimiseur Adam.
     * @return {@code this} pour un chaînage fluide.
     */
    public BERTBuilder epsilon(double epsilon) {
        this.epsilon = epsilon;
        return this;
    }

    /**
     * Construit une instance de {@code BidirectionalEncoderRepresentationsTransformer} avec les paramètres définis.
     *
     * @return Une nouvelle instance de {@code BidirectionalEncoderRepresentationsTransformer}.
     */
    public BidirectionalEncoderRepresentationsTransformer build() {
        return new BidirectionalEncoderRepresentationsTransformer(
            this.numAttentionHeads, 
            this.hiddenSize, 
            this.numLayers, 
            this.learningRate, 
            this.beta1, 
            this.beta2, 
            this.epsilon
        );
    }
}
