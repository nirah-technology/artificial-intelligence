package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class Sigmoide implements ActivationFunction<Double> {

    @Override
    public double apply(Double x) {
        return 1 / (1 + Math.exp(-x));
    }

    @Override
    public double derivate(Double x) {
        return x * (1 - x);
    }
    
}
