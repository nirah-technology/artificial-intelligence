package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

/**
 * Chaque neurone de cette couche est connecté à chaque neurone de la couche suivante.
 */
public class FullyConnectedLayer extends AbstractNeuralLayer {

    protected FullyConnectedLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static FullyConnectedLayer of(final LayerParameters parameters) {
        return new FullyConnectedLayer(parameters);
    }
    
}
