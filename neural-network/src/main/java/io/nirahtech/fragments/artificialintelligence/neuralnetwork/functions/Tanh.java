package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

public class Tanh implements ActivationFunction {

    @Override
    public double apply(double x) {
        return Math.tanh(x);
    }

    @Override
    public double derivate(double x) {
        final double tanh = Math.tanh(x);
        return 1 - (tanh * tanh);
    }
    
}
