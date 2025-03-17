package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.Tensor;

public interface Layer {

    /**
     * Effectue la propagation avant (forward propagation) de la couche.
     * Cette méthode prend en entrée les données d'entrée et produit les résultats de la couche.
     *
     * @param input Les données d'entrée pour cette couche.
     * @return Les résultats produits par cette couche après propagation.
     */
    Tensor forward(Tensor input);

    /**
     * Effectue la rétropropagation (backward propagation) pour cette couche.
     * Cette méthode est appelée pour calculer les gradients par rapport aux poids et aux entrées.
     *
     * @param gradOutput Le gradient reçu de la couche suivante.
     * @return Le gradient de cette couche à envoyer à la couche précédente.
     */
    Tensor backward(Tensor gradOutput);

    /**
     * Met à jour les paramètres internes de la couche (par exemple, les poids et les biais).
     * Cela est généralement effectué après la rétropropagation.
     *
     * @param learningRate Le taux d'apprentissage utilisé pour mettre à jour les paramètres.
     */
    void updateParameters(double learningRate);

    /**
     * Initialisation des paramètres de la couche.
     * Cette méthode configure les paramètres internes (poids, biais, etc.) avant d'entraîner le modèle.
     */
    void initializeParameters();

    /**
     * Récupère les paramètres de la couche, tels que les poids et les biais.
     *
     * @return Les paramètres de la couche sous forme d'un objet.
     */
    LayerParameters getParameters();

    /**
     * Récupère la sortie de cette couche. 
     * Cette méthode peut être utilisée pour accéder aux activations ou aux résultats de la couche après propagation.
     *
     * @return La sortie de la couche.
     */
    Tensor getOutput();

    /**
     * Récupère l'entrée de cette couche (souvent utilisée pour la rétropropagation).
     *
     * @return L'entrée de la couche.
     */
    Tensor getInput();

    /**
     * Récupère le nombre de neurones ou d'unités dans cette couche.
     *
     * @return Le nombre d'unités dans la couche.
     */
    int getUnitsCount();

    /**
     * Permet de savoir si la couche est en mode d'entraînement ou de test.
     * Certaines couches, comme le Dropout, se comportent différemment en fonction du mode.
     *
     * @return true si la couche est en mode entraînement, false si elle est en mode test.
     */
    boolean isTrainingMode();

    /**
     * Permet de définir si la couche est en mode d'entraînement ou de test.
     *
     * @param isTrainingMode true pour passer en mode entraînement, false pour passer en mode test.
     */
    void setTrainingMode(boolean isTrainingMode);

    /**
     * Retourne le nom de la couche.
     *
     * @return Le nom de la couche.
     */
    String getLayerName();

    /**
     * Effectue la sauvegarde de l'état actuel de la couche (paramètres, états internes, etc.).
     * Cela est utile pour la reprise de l'entraînement ou la sauvegarde du modèle.
     */
    void saveLayerState();

    /**
     * Charge l'état de la couche (paramètres, états internes, etc.) depuis une source externe, 
     * comme un fichier de sauvegarde.
     */
    void loadLayerState();

    /**
     * Permet de nettoyer les ressources ou l'état interne de la couche.
     * Utilisé notamment pour la gestion de la mémoire ou lors de la fin d'une passe.
     */
    void reset();
}
