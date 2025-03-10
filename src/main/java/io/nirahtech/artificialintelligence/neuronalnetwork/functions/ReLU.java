package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class ReLU implements ActivationFunction<Double> {

    @Override
    public double apply(Double x) {
        return Math.max(0, x);
    }

    @Override
    public double derivate(Double x) {
        return x > 0 ? 1 : 0;
    }
    
}
