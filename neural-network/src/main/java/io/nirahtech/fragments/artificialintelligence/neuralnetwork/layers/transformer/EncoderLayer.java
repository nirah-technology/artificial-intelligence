package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Partie du réseau d'auto-encodeur qui comprime l'entrée dans une forme de faible dimensionnalité.

 */
public class EncoderLayer extends AbstractNeuralLayer {
    private EncoderLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static EncoderLayer of(final LayerParameters parameters) {
        return new EncoderLayer(parameters);
    }
}
