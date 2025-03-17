package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

import java.util.Arrays;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.ArtificialNeuron;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.ComputationalNeuron;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.Tensor;

public abstract class AbstractNeuralLayer implements NeuralLayer {

    private final LayerParameters parameters;
    private final ComputationalNeuron[] neurons;
    private Tensor input;
    private Tensor output;

    protected AbstractNeuralLayer(LayerParameters parameters) {
        this.parameters = parameters;
        this.neurons = new ComputationalNeuron[this.parameters.getNumberOfNeurons()];
        for (int i = 0; i < neurons.length; i++) {
            ArtificialNeuron neuron = new ArtificialNeuron();
            neuron.setIdentifier(i);
            neuron.setIndex(i);
            neuron.setActivationFunction(this.parameters.getActivationFunction());
            this.neurons[i] = neuron;
        }
    }

    @Override
    public ComputationalNeuron[] getNeurons() {
        return Arrays.copyOf(this.neurons, this.neurons.length);
    }

    @Override
    public Tensor backward(Tensor gradOutput) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Tensor forward(Tensor input) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Tensor getInput() {
        return this.input;
    }

    @Override
    public String getLayerName() {
        return this.getClass().getSimpleName();
    }

    @Override
    public Tensor getOutput() {
        return this.output;
    }

    @Override
    public LayerParameters getParameters() {
        return this.parameters;
    }

    @Override
    public int getUnitsCount() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public void initializeParameters() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean isTrainingMode() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void loadLayerState() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void reset() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void saveLayerState() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setTrainingMode(boolean isTrainingMode) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void updateParameters(double learningRate) {
        // TODO Auto-generated method stub
        
    }
    
}
