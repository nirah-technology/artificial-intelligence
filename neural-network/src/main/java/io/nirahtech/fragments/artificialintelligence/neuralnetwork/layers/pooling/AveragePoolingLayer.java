package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.pooling;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Semblable à MaxPooling, mais utilise la moyenne des valeurs au lieu du maximum.
 */
public class AveragePoolingLayer extends AbstractNeuralLayer {
    
    private AveragePoolingLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static AveragePoolingLayer of(final LayerParameters parameters) {
        return new AveragePoolingLayer(parameters);
    }
}
