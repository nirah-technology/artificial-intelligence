package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public class Linear implements ActivationFunction {

    @Override
    public double apply(double x) {
        return x;
    }

    @Override
    public double derivate(double x) {
        return 1;
    }
    
}