package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Implémentation de la fonction d'activation **Step** (ou fonction de seuil).
 * <p>
 * La fonction **Step** est une fonction d'activation binaire. Elle retourne 1 si l'entrée est supérieure à un seuil spécifié, sinon elle retourne 0.
 * Cette fonction est utilisée dans des réseaux de neurones pour activer ou désactiver des neurones en fonction d'un seuil.
 * Elle est souvent utilisée dans les réseaux de neurones à perceptron, bien que rarement utilisée dans les architectures modernes, 
 * en raison de sa dérivée nulle partout sauf au point de seuil.
 * </p>
 * 
 * <p>
 * La fonction de seuil est définie par :
 * </p>
 * 
 * <pre>
 *      f(x) = 1, si x &gt; seuil
 *      f(x) = 0, sinon
 * </pre>
 * 
 * <p>
 * Notez que la dérivée de cette fonction est nulle partout (en dehors du seuil), ce qui limite son utilisation dans les réseaux de neurones 
 * entraînés par la rétropropagation.
 * </p>
 * 
 * <p>
 * Cette classe permet de configurer le seuil et de calculer l'activation d'une entrée ainsi que sa dérivée (qui est toujours 0 pour la fonction Step).
 * </p>
 * 
 * @author VotreNom
 * @version 1.0
 */
public class Step implements ActivationFunction {

    /**
     * Le seuil de la fonction Step. Par défaut, il est initialisé à 0.5.
     * Les entrées supérieures à ce seuil produiront une activation de 1, sinon l'activation sera 0.
     */
    private double threshold = 0.5;

    /**
     * Constructeur par défaut de la classe {@code Step}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Pas (Step).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction Step ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public Step() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return X > this.threshold ? 1 : 0;
    }

    @Override
    public double derivate(double x) {
        return 0;
    }
    
}
