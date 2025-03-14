package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

public class Step implements ActivationFunction {

    private double threshold = 0.5;

    @Override
    public double apply(double x) {
        return x > this.threshold ? 1 : 0;
    }

    @Override
    public double derivate(double x) {
        return 0;
    }
    
}
