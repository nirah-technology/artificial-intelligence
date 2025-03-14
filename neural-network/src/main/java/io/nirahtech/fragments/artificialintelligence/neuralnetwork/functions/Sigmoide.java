package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

public class Sigmoide implements ActivationFunction {

    @Override
    public double apply(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    @Override
    public double derivate(double x) {
        final double sigmoid = this.apply(x);
        return sigmoid * (1 - sigmoid);
    }

    
}
