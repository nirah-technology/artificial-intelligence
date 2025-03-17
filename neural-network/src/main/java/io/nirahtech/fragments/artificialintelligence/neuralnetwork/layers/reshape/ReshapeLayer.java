package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.reshape;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Permet de réorganiser les dimensions des données
 */
public class ReshapeLayer extends AbstractNeuralLayer {
    private ReshapeLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static ReshapeLayer of(final LayerParameters parameters) {
        return new ReshapeLayer(parameters);
    }
}
