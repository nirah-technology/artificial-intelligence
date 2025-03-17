package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.AttentionLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.FullyConnectedLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.Layer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base.LayerParameters;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution.Convolutional1DLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution.Convolutional2DLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.convolution.SpatialDropoutLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput.EmbeddingLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput.InputLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.inputoutput.OutputLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization.BatchNormalizationLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization.GroupNormalizationLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization.InstanceNormalizationLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.normalization.NormalizationLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.pooling.AveragePoolingLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.pooling.MaxPoolingLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.recurrent.DropoutLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.reshape.FlattenLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.reshape.ReshapeLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer.DecoderLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer.EncoderLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer.MultiHeadAttentionLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer.PositionalEncodingLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.transformer.SelfAttentionLayer;

public class LayerFactory {

    /**
     * Crée une couche basée sur le type spécifié.
     * 
     * @param layerType Le type de la couche à créer.
     * @return Une instance de la couche demandée.
     * @throws IllegalArgumentException Si le type de couche est invalide.
     */
    public static Layer createLayer(LayerType layerType, LayerParameters parameters) {
        switch (layerType) {
            case FULLY_CONNECTED:
                return FullyConnectedLayer.of(parameters);
            case INPUT:
                return InputLayer.of(parameters);
            case OUTPUT:
                return OutputLayer.of(parameters);
            case EMBEDDING:
                return EmbeddingLayer.of(parameters);
            case CONVOLUTIONAL_1D:
                return Convolutional1DLayer.of(parameters);
            case CONVOLUTIONAL_2D:
                return Convolutional2DLayer.of(parameters);
            // case LSTM:
            //     return LSTM.of(parameters);
            // case GRU:
            //     return GRU.of(parameters);
            // case RNN:
            //     return RNN.of(parameters);
            case ATTENTION:
                return AttentionLayer.of(parameters);
            case MULTI_HEAD_ATTENTION:
                return MultiHeadAttentionLayer.of(parameters);
            case SELF_ATTENTION:
                return SelfAttentionLayer.of(parameters);
            case AVERAGE_POOLING:
                return AveragePoolingLayer.of(parameters);
            case MAX_POOLING:
                return MaxPoolingLayer.of(parameters);
            case BATCH_NORMALIZATION:
                return BatchNormalizationLayer.of(parameters);
            case GROUP_NORMALIZATION:
                return GroupNormalizationLayer.of(parameters);
            case INSTANCE_NORMALIZATION:
                return InstanceNormalizationLayer.of(parameters);
            case LAYER_NORMALIZATION:
                return NormalizationLayer.of(parameters);
            case DROPOUT:
                return DropoutLayer.of(parameters);
            case SPATIAL_DROPOUT:
                return SpatialDropoutLayer.of(parameters);
            case RESHAPE:
                return ReshapeLayer.of(parameters);
            case FLATTEN:
                return FlattenLayer.of(parameters);
            case POSITIONAL_ENCODING:
                return PositionalEncodingLayer.of(parameters);
            case ENCODER:
                return EncoderLayer.of(parameters);
            case DECODER:
                return DecoderLayer.of(parameters);
            default:
                throw new IllegalArgumentException("Type de couche invalide: " + layerType);
        }
    }
}
