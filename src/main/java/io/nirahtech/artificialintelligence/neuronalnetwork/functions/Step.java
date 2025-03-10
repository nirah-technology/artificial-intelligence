package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class Step implements ActivationFunction<Double> {

    @Override
    public double apply(Double x) {
        return x > 0 ? 1 : 0;
    }

    @Override
    public double derivate(Double x) {
        return 0;
    }
    
}
