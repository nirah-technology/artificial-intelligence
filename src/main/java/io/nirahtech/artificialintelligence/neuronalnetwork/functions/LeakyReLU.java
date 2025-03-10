package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class LeakyReLU implements ActivationFunction<Double> {

    @Override
    public double apply(Double x) {
        return Math.max(0.01 * x, x);
    }

    @Override
    public double derivate(Double x) {
        return x > 0 ? 1 : 0.01;
    }
    
}
