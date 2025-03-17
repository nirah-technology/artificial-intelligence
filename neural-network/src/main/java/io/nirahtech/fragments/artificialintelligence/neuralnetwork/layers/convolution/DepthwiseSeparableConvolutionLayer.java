package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Optimisation de la convolution pour les modèles légers, utilisée dans des architectures comme MobileNet
 */
public class DepthwiseSeparableConvolutionLayer extends ConvolutionalLayer {
    
    private DepthwiseSeparableConvolutionLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static DepthwiseSeparableConvolutionLayer of(final LayerParameters parameters) {
        return new DepthwiseSeparableConvolutionLayer(parameters);
    }
}
