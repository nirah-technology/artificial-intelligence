package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * La couche de sortie, qui donne les résultats finaux du modèle (comme les classes dans une tâche de classification)
 */
public class OutputLayer extends AbstractNeuralLayer {
    
    private OutputLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static OutputLayer of(final LayerParameters parameters) {
        return new OutputLayer(parameters);
    }
}
