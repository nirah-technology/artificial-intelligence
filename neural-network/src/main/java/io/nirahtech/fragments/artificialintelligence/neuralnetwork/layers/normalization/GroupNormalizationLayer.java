package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Variante de la normalisation de lots, divisant les canaux en groupes
 */
public class GroupNormalizationLayer extends AbstractNeuralLayer {
    
    private GroupNormalizationLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static GroupNormalizationLayer of(final LayerParameters parameters) {
        return new GroupNormalizationLayer(parameters);
    }
}
