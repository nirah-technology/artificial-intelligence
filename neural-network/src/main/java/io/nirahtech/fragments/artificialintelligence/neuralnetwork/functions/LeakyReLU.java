package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Classe représentant la fonction d'activation Leaky ReLU (Rectified Linear
 * Unit avec pente faible).
 * 
 * La fonction Leaky ReLU est une variante de la fonction ReLU qui permet
 * d'éviter les problèmes de "morts de neurones"
 * en attribuant une pente non nulle aux valeurs négatives. Cela permet aux
 * neurones d'avoir un petit gradient même
 * lorsque la sortie est inférieure ou égale à zéro, ce qui peut améliorer
 * l'apprentissage dans des réseaux de neurones profonds.
 * 
 * La formule de la fonction d'activation est la suivante :
 * 
 * <pre>
 * LeakyReLU(x) = x, si x &gt; 0
 * LeakyReLU(x) = alpha * x, si x &lt; = 0
 * </pre>
 * 
 * où alpha est un paramètre de pente qui détermine le gradient pour les valeurs
 * négatives.
 * 
 * Cette classe implémente l'interface {@link ActivationFunction} et fournit les
 * méthodes nécessaires pour appliquer
 * la fonction et calculer sa dérivée.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class LeakyReLU implements ActivationFunction {

    /**
     * Le paramètre alpha qui détermine la pente pour les valeurs négatives.
     * Par défaut, alpha est initialisé à 0.01, mais il peut être modifié via le
     * constructeur.
     */
    private final double alpha;

    /**
     * Constructeur permettant de spécifier la valeur de alpha.
     * 
     * @param alpha La pente pour les valeurs négatives de la fonction Leaky ReLU.
     */
    public LeakyReLU(double alpha) {
        this.alpha = alpha;
    }

    /**
     * Constructeur par défaut, initialisant alpha à 0.01.
     * 
     * Ce constructeur crée une instance de la fonction d'activation Leaky ReLU avec
     * une pente de 0.01 pour les valeurs négatives.
     */
    public LeakyReLU() {
        this(0.01);
    }

    /**
     * Applique la fonction d'activation Leaky ReLU sur la valeur d'entrée.
     * 
     * Si l'entrée est supérieure à 0, elle est retournée sans modification. Sinon,
     * la valeur d'entrée est multipliée par
     * alpha (la pente pour les valeurs négatives).
     * 
     * @param x La valeur d'entrée sur laquelle appliquer la fonction d'activation.
     * @return La valeur transformée par la fonction Leaky ReLU.
     * @throws ClassCastException Si l'objet passé en paramètre n'est pas un nombre
     *                            (double).
     */
    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return X > 0 ? X : alpha * X;
    }

    /**
     * Calcule la dérivée de la fonction d'activation Leaky ReLU en un point donné.
     * 
     * La dérivée est définie comme suit :
     * 
     * <pre>
     * Derivée(x) = 1, si x &gt; 0
     * Derivée(x) = alpha, si x &lt;= 0
     * </pre>
     * 
     * @param x La valeur d'entrée pour laquelle calculer la dérivée.
     * @return La dérivée de la fonction d'activation Leaky ReLU à l'entrée donnée.
     */
    @Override
    public double derivate(double x) {
        return x > 0 ? 1 : alpha;
    }
}
