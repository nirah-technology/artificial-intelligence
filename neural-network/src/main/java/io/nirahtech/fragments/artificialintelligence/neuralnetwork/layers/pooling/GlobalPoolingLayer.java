package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.pooling;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Réduit une feature map à une seule valeur par canal, comme dans la Global Average Pooling utilisée dans les CNN
 */
public class GlobalPoolingLayer extends AbstractNeuralLayer {
    
    private GlobalPoolingLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static GlobalPoolingLayer of(final LayerParameters parameters) {
        return new GlobalPoolingLayer(parameters);
    }
}
