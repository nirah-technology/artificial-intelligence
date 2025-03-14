package io.nirahtech.fragments.artificialintelligence.neuralnetwork.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;

/**
 * Classe utilitaire permettant de sauvegarder et de charger un réseau de neurones (NeuralNetwork) dans un fichier.
 * <p>
 * Cette classe offre deux méthodes principales :
 * </p>
 * <ul>
 *     <li>La sauvegarde d'un réseau de neurones dans un fichier.</li>
 *     <li>Le chargement d'un réseau de neurones à partir d'un fichier.</li>
 * </ul>
 * <p>
 * Les fichiers sont manipulés à l'aide des flux d'objets Java pour sérialiser et désérialiser le réseau de neurones.
 * </p>
 * <p>
 * Cette classe est conçue pour être utilisée en tant qu'outil statique, elle ne peut pas être instanciée.
 * </p>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 * @since 1.0
 */
public final class NeuralNetworkLoader {

    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     * Cette classe est uniquement composée de méthodes statiques.
     */
    private NeuralNetworkLoader() {
        // Aucun besoin d'implémentation, juste pour empêcher l'instanciation.
    }

    /**
     * Sauvegarde un réseau de neurones dans un fichier spécifié.
     * <p>
     * Cette méthode sérialise l'objet {@link NeuralNetwork} et l'écrit dans le fichier spécifié
     * à l'aide d'un flux de sortie d'objet. Si le fichier existe déjà, il sera écrasé.
     * </p>
     * 
     * @param neuronalNetwork Le réseau de neurones à sauvegarder. Il ne peut être nul.
     * @param backupFile Le fichier de destination où le réseau sera sauvegardé. Il ne peut être nul.
     * @throws IOException Si une erreur d'entrée/sortie survient lors de la sauvegarde (par exemple, si le fichier est inaccessible ou une erreur de sérialisation se produit).
     * @throws NullPointerException Si l'un des paramètres fournis est nul.
     */
    public static final void save(final NeuralNetwork neuronalNetwork, final File backupFile) throws IOException {
        Objects.requireNonNull(neuronalNetwork, "Le réseau de neurones ne peut pas être nul.");
        Objects.requireNonNull(backupFile, "Le fichier de sauvegarde ne peut pas être nul.");
        
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(backupFile))) {
            objectOutputStream.writeObject(neuronalNetwork);
        }
    }

    /**
     * Charge un réseau de neurones à partir d'un fichier de sauvegarde.
     * <p>
     * Cette méthode désérialise l'objet contenu dans le fichier et renvoie le réseau de neurones restauré.
     * </p>
     * 
     * @param backupFile Le fichier contenant le réseau de neurones sauvegardé. Il ne peut être nul.
     * @return Le réseau de neurones restauré à partir du fichier.
     * @throws IOException Si une erreur d'entrée/sortie survient lors de la lecture du fichier (par exemple, si le fichier est introuvable ou inaccessible).
     * @throws ClassNotFoundException Si la classe {@link NeuralNetwork} n'est pas trouvée pendant la désérialisation.
     * @throws NullPointerException Si le paramètre fichier est nul.
     */
    public static final NeuralNetwork load(final File backupFile) throws IOException, ClassNotFoundException {
        Objects.requireNonNull(backupFile, "Le fichier de sauvegarde ne peut pas être nul.");
        
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(backupFile))) {
            return (NeuralNetwork) objectInputStream.readObject();
        }
    }
}
