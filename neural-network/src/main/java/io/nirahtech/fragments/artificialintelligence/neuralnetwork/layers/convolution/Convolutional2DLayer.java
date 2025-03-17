package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Applique un filtre sur des images ou des matrices 2D
 */
public class Convolutional2DLayer extends ConvolutionalLayer {
    
    private Convolutional2DLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static Convolutional2DLayer of(final LayerParameters parameters) {
        return new Convolutional2DLayer(parameters);
    }
}
