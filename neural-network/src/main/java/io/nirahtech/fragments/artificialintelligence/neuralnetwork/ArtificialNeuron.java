package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.Softmax;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers.Optimizer;

/**
 * Représente un neurone dans un réseau de neurones artificiel.
 * Cette classe modélise le comportement d'un neurone biologique en utilisant des poids synaptiques,
 * des entrées, une fonction d'activation et des mécanismes d'apprentissage automatique.
 * Elle est compatible avec plusieurs architectures comme les MLP, CNN, RNN et Transformer.
 */
public class ArtificialNeuron implements ComputationalNeuron {

    private static final long serialVersionUID = 1L;
    
    /**
     * Identifiant unique du neurone.
     * Cet identifiant est utilisé pour la traçabilité, le débogage et l'organisation
     * des différents neurones dans le réseau.
     */
    private long identifier;
    
    /**
     * Index du neurone dans sa couche.
     * Indique la position du neurone dans la couche actuelle du réseau,
     * ce qui peut être utile pour certains algorithmes de propagation.
     */
    private int index;
    
    /**
     * Type du neurone.
     * Peut prendre des valeurs comme "Entrée", "Caché" ou "Sortie" pour
     * définir son rôle dans le réseau de neurones.
     */
    private NeuronType neuronType;
    
    /**
     * Indique si la fonction d'activation est activée pour ce neurone.
     * Si cette valeur est "false", le neurone n'applique pas de transformation
     * non linéaire à sa sortie.
     */
    private boolean isActivationFunctionEnabled;

    /**
     * Valeurs d'entrée reçues par le neurone.
     * Représente les signaux entrants en provenance des neurones précédents
     * ou des données d'entrée du modèle.
     */
    private double[] inputs;
    
    /**
     * Historique des dernières entrées reçues.
     * Utile pour la mise à jour des poids dans certains algorithmes de
     * rétropropagation et pour l'analyse des données traitées.
     */
    private double[] lastInputs;
    
    /**
     * Poids synaptiques du neurone.
     * Chaque poids est associé à une connexion entrante et détermine
     * l'importance du signal d'entrée correspondant.
     */
    private double[] synapticWeights;
    
    /**
     * Biais du neurone.
     * Un terme constant ajouté à la somme pondérée des entrées avant
     * l'application de la fonction d'activation, permettant de décaler
     * la sortie du neurone.
     */
    private double bias;
    
    /**
     * Somme pondérée des entrées avant activation.
     * Cette valeur est calculée en multipliant chaque entrée par son poids
     * synaptique et en additionnant le biais du neurone.
     */
    private double netInput;
    
    /**
     * Sortie du neurone après activation.
     * C'est la valeur transmise aux neurones suivants dans le réseau.
     */
    private double output;
    
    /**
     * Historique des sorties précédentes.
     * Utilisé pour certaines optimisations comme le momentum ou pour
     * observer éventuelles fluctuations.
     */
    private double[] lastOutputs;
    
    /**
     * Fonction d'activation appliquée au neurone.
     * Peut être ReLU, Sigmoïde, Tanh, Softmax ou toute autre fonction
     * influençant le résultat du neurone.
     */
    private ActivationFunction activationFunction;
    
    /**
     * Taux d'apprentissage du neurone.
     * Contrôle la vitesse d'ajustement des poids synaptiques à chaque
     * itération d'entraînement.
     */
    private double learningRate;
    
    /**
     * Valeur delta utilisée pour la rétropropagation du gradient.
     * Représente l'erreur propagée par le neurone vers la couche précédente.
     */
    private double delta;
    
    /**
     * Stocke les valeurs de delta précédentes.
     * Utilisé dans les algorithmes d'optimisation comme le momentum.
     */
    private double[] previousDeltas;
    
    /**
     * Facteur de régularisation.
     * Permet d'éviter le sur-ajustement en appliquant une pénalité aux poids.
     * Peut correspondre à la régularisation L1 ou L2.
     */
    private double regularizationFactor;
    
    /**
     * Coefficient de momentum.
     * Accélère l'apprentissage en influençant la vitesse de mise à jour
     * des poids synaptiques.
     */
    private double momentum;
    
    private Optimizer optimizer;
    
    /**
     * Valeur brute calculée avant l'application de Softmax.
     * Utilisée pour convertir les activations en probabilités dans les
     * réseaux de classification.
     */
    private double rawSoftmaxOutput;
    
    /**
     * Historique des mises à jour des poids (utilisé pour le momentum).
     * Permet de conserver une trace des corrections appliquées aux poids
     * pour améliorer la convergence de l'apprentissage.
     */
    private double[] weightUpdatesHistory;

    /**
     * Gradient accumulé pour les optimiseurs comme RMSProp ou Adam.
     * Utilisé pour ajuster les poids en fonction des gradients passés.
     */
    private double[] accumulatedGradient;
    
    /**
     * Moment du second ordre (spécifique à Adam).
     * Sert à stabiliser les mises à jour des poids en prenant en compte
     * la variance des gradients.
     */
    private double[] secondMomentEstimate;
    
    /**
     * État d'activation pour réseaux récurrents.
     * Conserve la mémoire des activations précédentes.
     */
    private double activationState;
    
    /**
     * Mémoire à court terme pour LSTM.
     * Stocke des informations temporaires utiles aux traitements séquentiels.
     */
    private double shortTermMemory;
    
    /**
     * Valeurs des portes (oubli, entrée, sortie) pour LSTM.
     * Utilisées pour réguler les flux d'information dans les cellules de mémoire.
     */
    private double forgetGate;
    private double inputGate;
    private double outputGate;
    
    private double reinitializationGate;
    private double updateGate;

    /**
     * Facteur de dropout (pour régularisation).
     * Probabilité que ce neurone soit désactivé pendant l’entraînement.
     */
    private double dropoutRate;
    
    /**
     * Connexions de sauts (skip connections) pour architectures résiduelles.
     */
    private int[] skipConnections;
    
    /**
     * Facteur d'attention pour les mécanismes d'attention.
     */
    private double attentionFactor;
    
    /**
     * Historique des activations (utilisé pour visualisation ou récurrence).
     */
    private double[] activationHistory;
    
    /**
     * Seuil d'activation (pour neurones à impulsion).
     */
    private double activationThreshold;

    @Override
    public long getIdentifier() {
        return this.identifier;
    }

    @Override
    public int getIndex() {
        return this.index;
    }

    @Override
    public NeuronType getNeuronType() {
        return this.neuronType;
    }

    @Override
    public boolean isActivationFunctionEnabled() {
        return this.isActivationFunctionEnabled;
    }

    @Override
    public Optional<ActivationFunction> getActivationFunction() {
        return Optional.ofNullable(this.activationFunction);
    }

    @Override
    public double[] getInputs() {
        return this.inputs;
    }

    @Override
    public double[] getSynapticWeights() {
        return Arrays.copyOf(this.synapticWeights, this.synapticWeights.length);
    }

    @Override
    public double getBias() {
        return this.bias;
    }

    @Override
    public double getNetInput() {
        return this.netInput;
    }

    @Override
    public double getOutput() {
        return this.output;
    }

    @Override
    public double[] getLastOutputs() {
        return Arrays.copyOf(this.lastOutputs, this.lastOutputs.length);
    }

    @Override
    public double[] getLastInputs() {
        return Arrays.copyOf(this.lastInputs, this.lastInputs.length);
    }

    @Override
    public double getLearningRate() {
        return this.learningRate;
    }

    @Override
    public double getDelta() {
        return this.delta;
    }

    @Override
    public double[] getPreviousDeltas() {
        return Arrays.copyOf(this.previousDeltas, this.previousDeltas.length);
    }

    @Override
    public double getRegularizationFactor() {
        return this.regularizationFactor;
    }

    @Override
    public double getMomentum() {
        return this.momentum;
    }

    @Override
    public double[] getWeightUpdatesHistory() {
        return Arrays.copyOf(this.weightUpdatesHistory, this.weightUpdatesHistory.length);
    }

    @Override
    public double[] getAccumulatedGradient() {
        return Arrays.copyOf(this.accumulatedGradient, this.accumulatedGradient.length);
    }

    @Override
    public double[] getSecondMomentEstimate() {
        return Arrays.copyOf(this.secondMomentEstimate, this.secondMomentEstimate.length);
    }

    @Override
    public double getActivationState() {
        return this.activationState;
    }

    @Override
    public double getShortTermMemory() {
        return this.shortTermMemory;
    }

    @Override
    public double getForgetGate() {
        return this.forgetGate;
    }

    @Override
    public double getInputGate() {
        return this.inputGate;
    }

    @Override
    public double getOutputGate() {
        return this.outputGate;
    }

    @Override
    public boolean isSoftmax() {
        boolean isSoftmax = false;
        if (Objects.nonNull(this.activationFunction)) {
            isSoftmax = (this.activationFunction instanceof Softmax);
        }
        return isSoftmax;
    }

    @Override
    public double getRawSoftmaxOutput() {
        return this.rawSoftmaxOutput;
    }

    @Override
    public int[] getSkipConnections() {
        return Arrays.copyOf(this.skipConnections, this.skipConnections.length);
    }

    @Override
    public double getAttentionFactor() {
        return this.attentionFactor;
    }

    @Override
    public double[] getActivationHistory() {
        return Arrays.copyOf(this.activationHistory, this.activationHistory.length);
    }

    @Override
    public double getActivationThreshold() {
        return this.activationThreshold;
    }

    @Override
    public double getDropoutRate() {
        return this.dropoutRate;
    }

    

    public void setIdentifier(long identifier) {
        this.identifier = identifier;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setNeuronType(NeuronType neuronType) {
        this.neuronType = neuronType;
    }

    public void setActivationFunctionEnabled(boolean isActivationFunctionEnabled) {
        this.isActivationFunctionEnabled = isActivationFunctionEnabled;
    }

    public void setInputs(double[] inputs) {
        this.inputs = inputs;
    }

    public void setLastInputs(double[] lastInputs) {
        this.lastInputs = lastInputs;
    }

    public void setSynapticWeights(double[] synapticWeights) {
        this.synapticWeights = synapticWeights;
    }

    public void setBias(double bias) {
        this.bias = bias;
    }

    public void setNetInput(double netInput) {
        this.netInput = netInput;
    }

    public void setOutput(double output) {
        this.output = output;
    }

    public void setLastOutputs(double[] lastOutputs) {
        this.lastOutputs = lastOutputs;
    }

    public void setActivationFunction(ActivationFunction activationFunction) {
        this.activationFunction = activationFunction;
    }

    public void setLearningRate(double learningRate) {
        this.learningRate = learningRate;
    }

    public void setDelta(double delta) {
        this.delta = delta;
    }

    public void setPreviousDeltas(double[] previousDeltas) {
        this.previousDeltas = previousDeltas;
    }

    public void setRegularizationFactor(double regularizationFactor) {
        this.regularizationFactor = regularizationFactor;
    }

    public void setMomentum(double momentum) {
        this.momentum = momentum;
    }

    public Optimizer getOptimizer() {
        return optimizer;
    }

    public void setOptimizer(Optimizer optimizer) {
        this.optimizer = optimizer;
    }

    public void setRawSoftmaxOutput(double rawSoftmaxOutput) {
        this.rawSoftmaxOutput = rawSoftmaxOutput;
    }

    public void setWeightUpdatesHistory(double[] weightUpdatesHistory) {
        this.weightUpdatesHistory = weightUpdatesHistory;
    }

    public void setAccumulatedGradient(double[] accumulatedGradient) {
        this.accumulatedGradient = accumulatedGradient;
    }

    public void setSecondMomentEstimate(double[] secondMomentEstimate) {
        this.secondMomentEstimate = secondMomentEstimate;
    }

    public void setActivationState(double activationState) {
        this.activationState = activationState;
    }

    public void setShortTermMemory(double shortTermMemory) {
        this.shortTermMemory = shortTermMemory;
    }

    public void setForgetGate(double forgetGate) {
        this.forgetGate = forgetGate;
    }

    public void setInputGate(double inputGate) {
        this.inputGate = inputGate;
    }

    public void setOutputGate(double outputGate) {
        this.outputGate = outputGate;
    }

    public double getReinitializationGate() {
        return reinitializationGate;
    }

    public void setReinitializationGate(double reinitializationGate) {
        this.reinitializationGate = reinitializationGate;
    }

    public double getUpdateGate() {
        return updateGate;
    }

    public void setUpdateGate(double updateGate) {
        this.updateGate = updateGate;
    }

    public void setDropoutRate(double dropoutRate) {
        this.dropoutRate = dropoutRate;
    }

    public void setSkipConnections(int[] skipConnections) {
        this.skipConnections = skipConnections;
    }

    public void setAttentionFactor(double attentionFactor) {
        this.attentionFactor = attentionFactor;
    }

    public void setActivationHistory(double[] activationHistory) {
        this.activationHistory = activationHistory;
    }

    public void setActivationThreshold(double activationThreshold) {
        this.activationThreshold = activationThreshold;
    }

    @Override
    public void computeNetInput() {
        // On vérifie que les entrées et les poids sont bien définis et ont la même longueur
        if (inputs.length != synapticWeights.length) {
            throw new IllegalArgumentException("Le nombre d'entrées doit être égal au nombre de poids synaptiques.");
        }
        
        // Initialisation de l'entrée nette à 0
        double netInput = 0.0;
    
        // Calcul de l'entrée nette (somme pondérée des entrées + biais)
        for (int i = 0; i < inputs.length; i++) {
            netInput += inputs[i] * synapticWeights[i];
        }
        
        // Ajout du biais
        netInput += bias;
    
        // Stockage de l'entrée nette calculée dans l'attribut correspondant
        this.netInput = netInput;
    }
    

    @Override
    public void activate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'activate'");
    }

    private void updateWeightsBase(double[] synapticWeights, double delta, double[] inputs, double regularizationFactor, double learningRate) {
        // Vérification de l'optimiseur
        if (this.optimizer == null) {
            throw new IllegalStateException("Optimiseur non défini pour la mise à jour des poids.");
        }
    
        // Calcul des gradients pour chaque poids
        double[] gradients = new double[synapticWeights.length];
        for (int i = 0; i < synapticWeights.length; i++) {
            gradients[i] = delta * inputs[i];  // Gradient standard
        }
    
        // Mise à jour des poids via l'optimiseur
        optimizer.optimize(synapticWeights, gradients);
    
        // Mise à jour du biais avec le gradient
        double biasGradient = delta;
        this.bias += -learningRate * biasGradient;
    
        // Régularisation si nécessaire
        if (regularizationFactor > 0) {
            for (int i = 0; i < synapticWeights.length; i++) {
                synapticWeights[i] -= learningRate * regularizationFactor * synapticWeights[i];
            }
        }
    }
    
    public void updateWeightsMLP() {
        // Calcul des gradients (standard pour un MLP)
        updateWeightsBase(synapticWeights, delta, inputs, regularizationFactor, optimizer.getLearningRate());
    }

    public void updateWeightsCNN() {
        // Calcul des gradients (spécifique au CNN)
        updateWeightsBase(synapticWeights, delta, inputs, regularizationFactor, optimizer.getLearningRate());
    }
    
    public void updateWeightsRNN() {
        // Récupérer les entrées et poids
        double[] gradients = new double[synapticWeights.length];
    
        // Calcul des gradients spécifiques à RNN, prenant en compte l'état caché
        for (int i = 0; i < synapticWeights.length; i++) {
            gradients[i] = delta * inputs[i];  // Calcul classique
            if (getNeuronType() == NeuronType.HIDDEN) {
                double[] lastOutputs = getLastOutputs();
                gradients[i] += delta * lastOutputs[i];  // Rétropropagation via les sorties précédentes
            }
        }
    
        // Mise à jour des poids
        optimizer.optimize(synapticWeights, gradients);
    
        // Mise à jour du biais et régularisation
        updateWeightsBase(synapticWeights, delta, inputs, regularizationFactor, optimizer.getLearningRate());
    }
    
    public void updateWeightsLSTM() {
        // Vérification de l'optimiseur
        if (optimizer == null) {
            throw new IllegalStateException("Optimiseur non défini pour la mise à jour des poids.");
        }
    
        // Calcul des gradients pour les poids LSTM (entrée, sortie, oubli)
        double[] gradients = new double[synapticWeights.length];
    
        // Calcul des gradients pour chaque porte (entrée, oubli, sortie)
        // Delta utilisé pour chaque porte (entrée, oubli, sortie)
        for (int i = 0; i < synapticWeights.length; i++) {
            double gradient = delta * inputs[i];  // Calcul standard des gradients
            if (i < synapticWeights.length / 3) {
                // Porte d'entrée : Application spécifique du gradient pour l'entrée
                gradients[i] = gradient * getInputGate();
            } else if (i < 2 * synapticWeights.length / 3) {
                // Porte d'oubli : Application spécifique du gradient pour l'oubli
                gradients[i] = gradient * getForgetGate();
            } else {
                // Porte de sortie : Application spécifique du gradient pour la sortie
                gradients[i] = gradient * getOutputGate();
            }
        }
    
        // Mise à jour des poids pour chaque porte LSTM via l'optimiseur
        optimizer.optimize(synapticWeights, gradients);
    
        // Mise à jour du biais avec son propre gradient
        double biasGradient = delta;
        this.bias += -optimizer.getLearningRate() * biasGradient;
    
        // Application de la régularisation si nécessaire
        if (regularizationFactor > 0) {
            for (int i = 0; i < synapticWeights.length; i++) {
                synapticWeights[i] -= optimizer.getLearningRate() * regularizationFactor * synapticWeights[i];
            }
        }
    
        // Application du taux de dropout pour éviter le sur-apprentissage
        if (dropoutRate > 0) {
            for (int i = 0; i < synapticWeights.length; i++) {
                if (Math.random() < dropoutRate) {
                    synapticWeights[i] = 0; // Simule l'activation "dropout"
                }
            }
        }
    }
    
    public void updateWeightsGRU() {
        // Vérification de l'optimiseur
        if (optimizer == null) {
            throw new IllegalStateException("Optimiseur non défini pour la mise à jour des poids.");
        }
    
        // Calcul des gradients pour les poids GRU (porte de réinitialisation et porte de mise à jour)
        double[] gradientsReset = new double[synapticWeights.length];  // Pour la porte de réinitialisation (r)
        double[] gradientsUpdate = new double[synapticWeights.length];  // Pour la porte de mise à jour (z)
        
        // Calcul des gradients pour chaque porte
        for (int i = 0; i < synapticWeights.length; i++) {
            // Calcul du gradient pour la porte de réinitialisation
            gradientsReset[i] = delta * inputs[i] * this.reinitializationGate; // delta * entrée * activation de la porte de réinitialisation (r)
            
            // Calcul du gradient pour la porte de mise à jour
            gradientsUpdate[i] = delta * inputs[i] * this.updateGate; // delta * entrée * activation de la porte de mise à jour (z)
        }
        
        // Mise à jour des poids pour les portes de réinitialisation et de mise à jour
        optimizer.optimize(synapticWeights, gradientsReset); // Mise à jour des poids pour la porte de réinitialisation
        optimizer.optimize(synapticWeights, gradientsUpdate); // Mise à jour des poids pour la porte de mise à jour
    
        // Mise à jour du biais pour chaque porte
        double biasResetGradient = delta * this.reinitializationGate;
        double biasUpdateGradient = delta * this.reinitializationGate;
    
        // Mise à jour des biais via setBias()
        this.bias = (bias - optimizer.getLearningRate() * (biasResetGradient + biasUpdateGradient));  // Somme des gradients des biais
        
        // Régularisation si nécessaire
        if (regularizationFactor > 0) {
            for (int i = 0; i < synapticWeights.length; i++) {
                synapticWeights[i] -= optimizer.getLearningRate() * regularizationFactor * synapticWeights[i];
            }
        }
    }
    

    public void updateWeightsSkipConnections() {
        // Vérification de l'optimiseur
        if (optimizer == null) {
            throw new IllegalStateException("Optimiseur non défini pour la mise à jour des poids.");
        }
    
        // Calcul des gradients pour les poids avec skip connections
        double[] gradients = new double[synapticWeights.length];
    
        // Calcul des gradients pour les poids, y compris ceux des connexions de saut
        for (int i = 0; i < synapticWeights.length; i++) {
            gradients[i] = delta * inputs[i]; // Connexion de saut peut ajouter un effet direct
        }
    
        // Application de l'optimiseur pour la mise à jour des poids
        optimizer.optimize(synapticWeights, gradients);
    
        // Mise à jour du biais
        double biasGradient = delta;
        bias += -optimizer.getLearningRate() * biasGradient;
    
        // Régularisation si nécessaire
        if (regularizationFactor > 0) {
            for (int i = 0; i < synapticWeights.length; i++) {
                synapticWeights[i] -= optimizer.getLearningRate() * regularizationFactor * synapticWeights[i];
            }
        }
    }
                    

    @Override
    public void reset() {
        // Réinitialiser les sorties précédentes
        this.lastOutputs = new double[inputs.length]; // ou la taille appropriée pour votre réseau
    
        // Réinitialiser les entrées précédentes
        this.lastInputs = new double[inputs.length]; // ou la taille appropriée pour votre réseau
    
        // Réinitialiser les paramètres d'apprentissage (si nécessaire)
        this.delta = 0.0;
        this.previousDeltas = new double[inputs.length]; // ou la taille appropriée pour votre réseau
        this.weightUpdatesHistory = new double[inputs.length]; // ou la taille appropriée pour votre réseau
        this.accumulatedGradient = new double[inputs.length]; // ou la taille appropriée pour votre réseau
        this.secondMomentEstimate = new double[inputs.length]; // ou la taille appropriée pour votre réseau
    
        // Réinitialiser les états internes pour les architectures récurrentes (RNN, LSTM, GRU, etc.)
        this.activationState = 0.0;
        this.shortTermMemory = 0.0;
        this.forgetGate = 0.0;
        this.inputGate = 0.0;
        this.outputGate = 0.0;
    
        // Réinitialiser les historiques de l'activation et autres attributs avancés
        this.activationHistory = new double[inputs.length]; // ou la taille appropriée pour votre réseau
        this.activationThreshold = 0.0;
        this.dropoutRate = 0.0;
    
        // Si nécessaire, réinitialiser les poids synaptiques, par exemple :
        // this.synapticWeights = initialiserLesPoids(); // selon la logique d'initialisation que vous utilisez.
    }

    @Override
    public void updateWeights() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateWeights'");
    }
    
}
