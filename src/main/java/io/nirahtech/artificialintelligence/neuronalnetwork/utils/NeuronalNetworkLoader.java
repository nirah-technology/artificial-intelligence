package io.nirahtech.artificialintelligence.neuronalnetwork.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;

import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetwork;

public final class NeuronalNetworkLoader {
    private NeuronalNetworkLoader() {
        
    }

    public static final void save(final NeuronalNetwork neuronalNetwork, final File backupFile) throws IOException {
        Objects.requireNonNull(neuronalNetwork);
        Objects.requireNonNull(backupFile);
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(backupFile))) {
            objectOutputStream.writeObject(neuronalNetwork);
        }

    }

    public static final NeuronalNetwork load(final File backupFile) throws IOException, ClassNotFoundException {
        Objects.requireNonNull(backupFile);
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(backupFile))) {
            return (NeuronalNetwork) objectInputStream.readObject();
        }
    }
    
}