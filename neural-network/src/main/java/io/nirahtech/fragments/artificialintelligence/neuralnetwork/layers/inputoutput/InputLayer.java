package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * La couche d'entrée, souvent utilisée pour définir la forme des données en entrée
 */
public class InputLayer extends AbstractNeuralLayer {
    
    private InputLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static InputLayer of(final LayerParameters parameters) {
        return new InputLayer(parameters);
    }
}
