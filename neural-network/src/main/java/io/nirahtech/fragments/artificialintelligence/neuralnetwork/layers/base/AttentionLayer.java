package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

/**
 * Utilisée pour calculer l'attention entre les éléments d'une séquence dans un modèle Transformer
 */
public class AttentionLayer extends AbstractNeuralLayer {

    private AttentionLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static AttentionLayer of(final LayerParameters parameters) {
        return new AttentionLayer(parameters);
    }
    
}
