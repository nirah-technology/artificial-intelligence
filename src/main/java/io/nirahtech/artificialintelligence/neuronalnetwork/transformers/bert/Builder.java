package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

public final class Builder {
    Builder() {

    }

    public BidirectionalEncoderRepresentationsTransformer build() {
        int numAttentionHeads = 2;
        int hiddenSize = 64;
        int numLayers = 2;
        double learningRate = 0.001;
        double beta1 = 0.9;
        double beta2 = 0.999;
        double epsilon = 1e-8;
        return new BidirectionalEncoderRepresentationsTransformer(numAttentionHeads, hiddenSize, numLayers, learningRate, beta1, beta2, epsilon);
    }
}
