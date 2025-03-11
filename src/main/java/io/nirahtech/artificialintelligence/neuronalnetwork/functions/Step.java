package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class Step implements ActivationFunction {

    @Override
    public double apply(double x) {
        return x > 0 ? 1 : 0;
    }

    @Override
    public double derivate(double x) {
        return 0;
    }
    
}
