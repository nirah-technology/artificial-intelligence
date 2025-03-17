package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Une version améliorée de Self-Attention qui permet au modèle de capturer différentes relations dans les données
 */
public class MultiHeadAttentionLayer extends SelfAttentionLayer {
    private MultiHeadAttentionLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static MultiHeadAttentionLayer of(final LayerParameters parameters) {
        return new MultiHeadAttentionLayer(parameters);
    }
}
