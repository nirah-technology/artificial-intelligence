package io.nirahtech.fragments.artificialintelligence.neuralnetwork.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;

public final class NeuralNetworkLoader {
    private NeuralNetworkLoader() {
        
    }

    public static final void save(final NeuralNetwork neuronalNetwork, final File backupFile) throws IOException {
        Objects.requireNonNull(neuronalNetwork);
        Objects.requireNonNull(backupFile);
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(backupFile))) {
            objectOutputStream.writeObject(neuronalNetwork);
        }

    }

    public static final NeuralNetwork load(final File backupFile) throws IOException, ClassNotFoundException {
        Objects.requireNonNull(backupFile);
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(backupFile))) {
            return (NeuralNetwork) objectInputStream.readObject();
        }
    }
    
}