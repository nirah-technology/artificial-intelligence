package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class Tanh implements ActivationFunction<Double> {

    @Override
    public double apply(Double x) {
        return Math.tanh(x);
    }

    @Override
    public double derivate(Double x) {
        return 1 - x * x;
    }
    
}
