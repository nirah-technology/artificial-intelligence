package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Partie du réseau d'auto-encodeur qui reconstruit l'entrée à partir de la forme de faible dimensionnalité
 */
public class DecoderLayer extends AbstractNeuralLayer {
    private DecoderLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static DecoderLayer of(final LayerParameters parameters) {
        return new DecoderLayer(parameters);
    }
}
