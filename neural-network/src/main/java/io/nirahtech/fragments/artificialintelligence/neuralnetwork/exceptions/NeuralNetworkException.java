package io.nirahtech.fragments.artificialintelligence.neuralnetwork.exceptions;

/**
 * Exception personnalisée utilisée dans le cadre de la gestion des erreurs au sein du réseau de neurones.
 * 
 * Cette classe étend {@link Exception} et permet de signaler des erreurs spécifiques liées au fonctionnement
 * d'un réseau de neurones. Elle est conçue pour être utilisée dans les situations où des conditions particulières
 * ou inattendues surviennent dans les algorithmes d'entraînement, de propagation ou de calcul des réseaux de neurones.
 * 
 * Les erreurs signalées par cette exception peuvent être liées, par exemple, à des problèmes dans les poids, les biais,
 * les fonctions d'activation, ou d'autres éléments du réseau de neurones.
 * 
 * Exemple d'utilisation :
 * <pre>
 * try {
 *     // Code du réseau de neurones qui pourrait générer une erreur
 * } catch (NeuralNetworkException e) {
 *     // Gestion spécifique de l'exception
 *     System.out.println("Erreur dans le réseau de neurones : " + e.getMessage());
 * }
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class NeuralNetworkException extends Exception {

    /**
     * Constructeur par défaut pour créer une nouvelle instance de {@link NeuralNetworkException}.
     * Cette version ne prend pas de message d'erreur personnalisé.
     */
    public NeuralNetworkException() {
        super();
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link NeuralNetworkException} avec un message d'erreur.
     * 
     * @param message Le message détaillant la cause de l'exception.
     */
    public NeuralNetworkException(String message) {
        super(message);
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link NeuralNetworkException} avec un message d'erreur
     * et une cause spécifique.
     * 
     * @param message Le message détaillant la cause de l'exception.
     * @param cause La cause de l'exception, généralement une autre exception.
     */
    public NeuralNetworkException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur pour créer une nouvelle instance de {@link NeuralNetworkException} avec une cause spécifique.
     * 
     * @param cause La cause de l'exception, généralement une autre exception.
     */
    public NeuralNetworkException(Throwable cause) {
        super(cause);
    }
}
