package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.reshape;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Applatit les dimensions d'une sortie multidimensionnelle (comme une image) en un vecteur 1D, pour la connecter à une couche dense
 */
public class FlattenLayer extends AbstractNeuralLayer {
    
    private FlattenLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static FlattenLayer of(final LayerParameters parameters) {
        return new FlattenLayer(parameters);
    }
}
