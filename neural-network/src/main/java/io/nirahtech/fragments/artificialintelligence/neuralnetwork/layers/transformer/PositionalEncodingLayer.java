package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Ajouté pour que les modèles Transformers puissent prendre en compte l'ordre des éléments dans la séquence
 */
public class PositionalEncodingLayer extends AbstractNeuralLayer {
    private PositionalEncodingLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static PositionalEncodingLayer of(final LayerParameters parameters) {
        return new PositionalEncodingLayer(parameters);
    }
}
