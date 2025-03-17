package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Utilisée pour augmenter la taille de l'image ou de la feature map, souvent dans les réseaux génératifs ou les auto-encodeurs
 */
public class TransposeConvolutionLayer extends ConvolutionalLayer {
    
    private TransposeConvolutionLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static TransposeConvolutionLayer of(final LayerParameters parameters) {
        return new TransposeConvolutionLayer(parameters);
    }
}
