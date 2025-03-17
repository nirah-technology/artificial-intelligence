package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.pooling;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Effectue une sous-échantillonnage en prenant la valeur maximale dans une fenêtre, souvent utilisé dans les CNN pour réduire la taille des feature maps
 */
public class MaxPoolingLayer extends AbstractNeuralLayer {
    
    private MaxPoolingLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static MaxPoolingLayer of(final LayerParameters parameters) {
        return new MaxPoolingLayer(parameters);
    }
}
