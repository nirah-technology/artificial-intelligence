package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import javax.swing.JPanel;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetworkVisualizer.NeuronSprite;

public class NeuralNetworkVisualizer extends JPanel {
    private final List<List<NeuronSprite>> layers;

    public NeuralNetworkVisualizer(NeuralNetwork network) {
        this.layers = new ArrayList<>();
        if (network.getInputLayer() != null) {
            List<NeuronSprite> layer = new ArrayList<>();
            List.of(network.getInputLayer().getNeurones()).forEach(neuron -> layer.add(new NeuronSprite("X")));
            layers.add(layer);
        }

        AtomicInteger counter = new AtomicInteger();
        network.getHiddenLayers().forEach(layer -> {
            List<NeuronSprite> neuronSprites = new ArrayList<>();
            List.of(layer.getNeurones()).forEach(neuron -> neuronSprites.add(new NeuronSprite(String.valueOf(counter.incrementAndGet()))));
            layers.add(neuronSprites);
        });

        if (network.getOutputLayer() != null) {
            List<NeuronSprite> layer = new ArrayList<>();
            List.of(network.getOutputLayer().getNeurones()).forEach(neuron -> layer.add(new NeuronSprite("Y")));
            layers.add(layer);
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawNetwork(g);
    }

    private void drawNetwork(Graphics g) {
        int width = getWidth();
        int height = getHeight();
        int layerWidth = width / (layers.size() + 1);
        
        // Dessiner chaque couche et ses neurones
        for (int i = 0; i < layers.size(); i++) {
            List<NeuronSprite> layer = layers.get(i);
            int layerHeight = height / (layer.size() + 1);

            for (int j = 0; j < layer.size(); j++) {
                NeuronSprite neuron = layer.get(j);
                int x = (i + 1) * layerWidth;
                int y = (j + 1) * layerHeight;

                // Dessiner le neurone
                g.setColor(Color.BLUE);
                g.fillOval(x - 15, y - 15, 30, 30);
                g.setColor(Color.WHITE);
                g.drawString(neuron.getName(), x - 10, y);
            }
        }

        // Dessiner les connexions entre les neurones
        for (int i = 0; i < layers.size() - 1; i++) {
            List<NeuronSprite> layer1 = layers.get(i);
            List<NeuronSprite> layer2 = layers.get(i + 1);
            for (NeuronSprite neuron1 : layer1) {
                for (NeuronSprite neuron2 : layer2) {
                    int x1 = (i + 1) * layerWidth;
                    int y1 = (layer1.indexOf(neuron1) + 1) * height / (layer1.size() + 1);
                    int x2 = (i + 2) * layerWidth;
                    int y2 = (layer2.indexOf(neuron2) + 1) * height / (layer2.size() + 1);
                    
                    g.setColor(Color.GRAY);
                    g.drawLine(x1, y1, x2, y2);
                }
            }
        }
    }

    public static class NeuronSprite {
        private final String name;

        public NeuronSprite(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}
