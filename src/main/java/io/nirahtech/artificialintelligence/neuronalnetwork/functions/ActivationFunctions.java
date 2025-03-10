package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public enum ActivationFunctions {
    SIGMOIDE(new Sigmoide()),
    TANH(new Tanh()),
    LINEAR(new Linear()),
    RELU(new ReLU()),
    LEAKY_RELU(new LeakyReLU()),
    STEP(new Step()),
    ;

    private final ActivationFunction<?> function;

    private ActivationFunctions(final ActivationFunction<?> function) {
        this.function = function;
    }

    public ActivationFunction<?> getFunction() {
        return this.function;
    }
}
