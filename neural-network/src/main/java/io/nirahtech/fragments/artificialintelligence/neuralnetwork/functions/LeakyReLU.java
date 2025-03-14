package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

public class LeakyReLU implements ActivationFunction {

    private final double alpha;

    public LeakyReLU(double alpha) {
        this.alpha = alpha;
    }

    public LeakyReLU() {
        this(0.01);
    }

    @Override
    public double apply(double x) {
        return x > 0 ? x : alpha * x;
    }

    @Override
    public double derivate(double x) {
        return x > 0 ? 1 : alpha;
    }

    
}
