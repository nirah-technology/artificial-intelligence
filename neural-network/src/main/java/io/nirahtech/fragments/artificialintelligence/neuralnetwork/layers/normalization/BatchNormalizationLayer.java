package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Normalise les activations des neurones pour stabiliser l'apprentissage et accélérer la convergence.

 */
public class BatchNormalizationLayer extends AbstractNeuralLayer {
    
    private BatchNormalizationLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static BatchNormalizationLayer of(final LayerParameters parameters) {
        return new BatchNormalizationLayer(parameters);
    }
}
