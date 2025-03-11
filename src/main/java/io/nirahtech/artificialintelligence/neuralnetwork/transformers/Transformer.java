package io.nirahtech.artificialintelligence.neuralnetwork.transformers;

public interface Transformer {
    // Cette interface peut définir des méthodes génériques communes à tous les Transformers.
    double[] encode(double[] input);
    double[] decode(double[] input);
    void train(double[][] input, double[][] labels);
}
