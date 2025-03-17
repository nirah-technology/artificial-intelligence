package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Normalisation appliquée à chaque instance (plutôt qu'à un lot de données), souvent utilisée dans les modèles récurrents
 */
public class NormalizationLayer extends AbstractNeuralLayer {
    
    private NormalizationLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static NormalizationLayer of(final LayerParameters parameters) {
        return new NormalizationLayer(parameters);
    }
}
