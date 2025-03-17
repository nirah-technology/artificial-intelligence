package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Utilisé pour transformer des entrées discrètes (comme des mots ou des IDs) en vecteurs denses, utilisé dans les tâches de NLP
 */
public class EmbeddingLayer extends AbstractNeuralLayer {
    
    private EmbeddingLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static EmbeddingLayer of(final LayerParameters parameters) {
        return new EmbeddingLayer(parameters);
    }
}
