package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.recurrent;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AbstractNeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;

/**
 * Utilisée pour régulariser le modèle, cette couche désactive aléatoirement une fraction de neurones pendant l'entraînement pour éviter le sur-apprentissage (overfitting)
 * Pratique courante pour prévenir le sur-apprentissage, elle désactive des neurones aléatoirement durant l'entraînement
 */
public class DropoutLayer extends AbstractNeuralLayer {
    
    private DropoutLayer(LayerParameters parameters) {
        super(parameters);
    }

    public static DropoutLayer of(final LayerParameters parameters) {
        return new DropoutLayer(parameters);
    }
}
