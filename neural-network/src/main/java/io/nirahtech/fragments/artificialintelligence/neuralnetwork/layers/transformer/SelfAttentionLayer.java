package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Permet à chaque élément d'une séquence d'attirer l'attention sur d'autres éléments de la même séquence
 */
public class SelfAttentionLayer extends AbstractNeuralLayer {
    protected SelfAttentionLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static SelfAttentionLayer of(final LayerParameters parameters) {
        return new SelfAttentionLayer(parameters);
    }
}
