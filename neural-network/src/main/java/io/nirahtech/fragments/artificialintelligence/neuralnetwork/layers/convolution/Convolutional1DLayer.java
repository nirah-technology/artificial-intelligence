package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Applique un filtre sur des données séquentielles, comme des séries temporelles.

 */
public class Convolutional1DLayer extends ConvolutionalLayer {
    
    private Convolutional1DLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static Convolutional1DLayer of(final LayerParameters parameters) {
        return new Convolutional1DLayer(parameters);
    }
}
