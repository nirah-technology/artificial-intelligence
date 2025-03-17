package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Variante de Dropout où des caractéristiques spatiales (plutôt que des neurones individuels) sont désactivées, souvent utilisée dans les CNN
 */
public class SpatialDropoutLayer extends ConvolutionalLayer {
    
    private SpatialDropoutLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static SpatialDropoutLayer of(final LayerParameters parameters) {
        return new SpatialDropoutLayer(parameters);
    }
}
