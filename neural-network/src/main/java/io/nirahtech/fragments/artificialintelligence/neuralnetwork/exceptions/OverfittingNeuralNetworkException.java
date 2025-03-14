package io.nirahtech.fragments.artificialintelligence.neuralnetwork.exceptions;

/**
 * Exception spécifique utilisée pour signaler un cas de surapprentissage (overfitting) dans un réseau de neurones.
 * 
 * Cette exception étend {@link NeuralNetworkException} et est lancée lorsqu'un réseau de neurones présente des
 * signes de surapprentissage, c'est-à-dire lorsque le modèle apprend trop bien les détails des données d'entraînement
 * au point de ne pas généraliser correctement aux nouvelles données. Cela peut se manifester par une très faible erreur
 * sur les données d'entraînement, mais une erreur élevée sur les données de validation ou de test.
 * 
 * Cette exception peut être utilisée pour détecter et gérer les situations où le réseau de neurones doit être ajusté
 * (par exemple, en réduisant la complexité du modèle, en ajoutant de la régularisation ou en utilisant plus de données d'entraînement).
 * 
 * Exemple d'utilisation :
 * <pre>
 * try {
 *     // Code du réseau de neurones qui pourrait générer un surapprentissage
 * } catch (OverfittingNeuralNetworkException e) {
 *     // Gestion spécifique du surapprentissage
 *     System.out.println("Le réseau de neurones présente un surapprentissage.");
 * }
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class OverfittingNeuralNetworkException extends NeuralNetworkException {

    /**
     * Constructeur par défaut pour créer une nouvelle instance de {@link OverfittingNeuralNetworkException}.
     * Cette version ne prend pas de message d'erreur personnalisé.
     */
    public OverfittingNeuralNetworkException() {
        super();
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link OverfittingNeuralNetworkException} avec un message d'erreur.
     * 
     * @param message Le message détaillant la cause de l'exception (par exemple, description du surapprentissage).
     */
    public OverfittingNeuralNetworkException(String message) {
        super(message);
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link OverfittingNeuralNetworkException} avec un message d'erreur
     * et une cause spécifique.
     * 
     * @param message Le message détaillant la cause de l'exception.
     * @param cause La cause de l'exception, généralement une autre exception.
     */
    public OverfittingNeuralNetworkException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link OverfittingNeuralNetworkException} avec une cause spécifique.
     * 
     * @param cause La cause de l'exception, généralement une autre exception.
     */
    public OverfittingNeuralNetworkException(Throwable cause) {
        super(cause);
    }
}
