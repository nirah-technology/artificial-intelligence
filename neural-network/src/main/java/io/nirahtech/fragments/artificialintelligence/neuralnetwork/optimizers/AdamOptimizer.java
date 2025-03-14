package io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers;

/**
 * Implémentation de l'optimiseur Adam (Adaptive Moment Estimation).
 * <p>
 * Adam est un optimiseur qui combine les avantages de deux autres extensions de la descente de gradient : 
 * l'optimiseur RMSprop et l'optimiseur avec Momentum. Adam ajuste les poids en utilisant des moyennes mobiles
 * des gradients (premier moment) et des carrés des gradients (second moment), ce qui lui permet d'adapter
 * les taux d'apprentissage pour chaque poids, améliorant ainsi la vitesse de convergence.
 * </p>
 * Cette classe implémente l'optimiseur Adam avec la correction de biais pour les moments de premier et second ordre.
 */
public class AdamOptimizer extends AbstractOptimizer {
    
    /** Le paramètre beta1 pour la moyenne des gradients (moment de premier ordre) */
    private double beta1;

    /** Le paramètre beta2 pour la moyenne des carrés des gradients (moment de second ordre) */
    private double beta2;

    /** Un petit nombre ajouté pour éviter la division par zéro */
    private double epsilon;

    /** Le moment de premier ordre (moyenne des gradients) */
    private double[] m;

    /** Le moment de second ordre (moyenne des carrés des gradients) */
    private double[] v;

    /** Correction de biais pour le moment de premier ordre */
    private double beta1T;

    /** Correction de biais pour le moment de second ordre */
    private double beta2T;

    /**
     * Constructeur de l'optimiseur Adam.
     * <p>
     * Ce constructeur initialise un optimiseur Adam avec les paramètres donnés pour le taux d'apprentissage, 
     * les paramètres de correction de moment (beta1 et beta2), et la valeur epsilon pour éviter la division par zéro.
     * </p>
     *
     * @param learningRate Le taux d'apprentissage utilisé par l'optimiseur.
     * @param beta1 Le paramètre beta1 pour la moyenne des gradients.
     * @param beta2 Le paramètre beta2 pour la moyenne des carrés des gradients.
     * @param epsilon Un petit nombre ajouté pour éviter la division par zéro dans les calculs.
     */
    public AdamOptimizer(double learningRate, double beta1, double beta2, double epsilon) {
        super();
        if (learningRate <= 0) {
            throw new IllegalArgumentException("Le taux d'apprentissage doit être positif.");
        }
        if (beta1 <= 0 || beta1 >= 1) {
            throw new IllegalArgumentException("beta1 doit être compris entre 0 et 1.");
        }
        if (beta2 <= 0 || beta2 >= 1) {
            throw new IllegalArgumentException("beta2 doit être compris entre 0 et 1.");
        }
        if (epsilon <= 0) {
            throw new IllegalArgumentException("epsilon doit être un petit nombre positif.");
        }
    
        this.learningRate = learningRate;
        this.beta1 = beta1;
        this.beta2 = beta2;
        this.epsilon = epsilon;
        this.beta1T = 1.0;
        this.beta2T = 1.0;
    }
    
    

    /**
     * Initialise les moments pour l'optimiseur en fonction du nombre de poids à gérer.
     * <p>
     * Cette méthode est appelée pour initialiser les tableaux des moments de premier et second ordre
     * afin de les mettre à jour lors des itérations suivantes de l'optimisation.
     * </p>
     *
     * @param numWeights Le nombre de poids à gérer, utilisé pour initialiser la taille des moments.
     */
    @Override
    public void initialize(int numWeights) {
        m = new double[numWeights];
        v = new double[numWeights];
        // Initialiser correctement les corrections de biais
        beta1T = 1.0;
        beta2T = 1.0;
    }
    

    /**
     * Met à jour les poids du réseau neuronal en fonction des gradients fournis.
     * <p>
     * Cette méthode applique l'algorithme d'optimisation Adam. Les moments de premier et second ordre
     * sont mis à jour à chaque itération, puis les poids sont ajustés en fonction des gradients et des
     * moments corrigés pour chaque poids. Les moments sont également corrigés pour compenser le biais initial.
     * </p>
     *
     * @param weights Les poids du réseau de neurones à mettre à jour.
     * @param gradients Les gradients des poids calculés lors de la rétropropagation.
     */
    public void updateWeights(double[] weights, double[] gradients) {
        if (weights.length != gradients.length) {
            throw new IllegalArgumentException("Les tailles des poids et des gradients ne correspondent pas.");
        }
    
        // Calcul de la mise à jour des poids avec Adam
        for (int i = 0; i < weights.length; i++) {
            // Mettre à jour les moments de premier et second ordre
            m[i] = beta1 * m[i] + (1 - beta1) * gradients[i];  // Moment de premier ordre
            v[i] = beta2 * v[i] + (1 - beta2) * gradients[i] * gradients[i];  // Moment de second ordre

            // Correction de biais
            double mHat = m[i] / (1 - beta1T);
            double vHat = v[i] / (1 - beta2T);

            // Mise à jour des poids avec la correction de biais
            weights[i] -= learningRate * mHat / (Math.sqrt(vHat) + epsilon);
        }

        // Mettre à jour les moments pour la prochaine itération
        beta1T *= beta1;
        beta2T *= beta2;
    }

    
    @Override
    public void optimize(double[] weights, double[] gradients) {
        this.updateWeights(weights, gradients);
    }
}
