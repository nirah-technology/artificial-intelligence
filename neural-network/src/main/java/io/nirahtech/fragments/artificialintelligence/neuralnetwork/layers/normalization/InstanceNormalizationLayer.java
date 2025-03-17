package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Utilisée dans les réseaux de génération d'images, comme dans les GANs
 */
public class InstanceNormalizationLayer extends AbstractNeuralLayer {
    
    private InstanceNormalizationLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static InstanceNormalizationLayer of(final LayerParameters parameters) {
        return new InstanceNormalizationLayer(parameters);
    }
}
