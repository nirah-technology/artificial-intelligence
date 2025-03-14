package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

public class ReLU implements ActivationFunction {

    @Override
    public double apply(double x) {
        return Math.max(0, x);
    }

    @Override
    public double derivate(double x) {
        return x > 0 ? 1 : 0;
    }
    
}
