package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

/**
 * La classe {@code ExpertSystem} représente un système expert qui utilise un moteur d'inférence
 * pour résoudre des faits en fonction des règles définies. Elle permet d'ajouter des règles au 
 * moteur d'inférence et de résoudre les faits en interrogeant le moteur d'inférence.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   ExpertSystem expertSystem = new ExpertSystem(userInterface);
 *   expertSystem.addRule("Si la température est supérieure à 30°C, alors la climatisation est activée.");
 *   List&lt;Fact&lt;?&gt;&gt; resultats = expertSystem.resolve();
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public final class ExpertSystem {

    /** Le moteur d'inférence utilisé pour ajouter des règles et résoudre des faits. */
    private final InferenceEngine inferenceEngine;

    /**
     * Constructeur de la classe {@code ExpertSystem}.
     * 
     * @param userInterface L'interface utilisateur à utiliser pour interagir avec le moteur d'inférence.
     * @throws NullPointerException Si {@code userInterface} est nul.
     */
    public ExpertSystem(final UserInterface userInterface) {
        this.inferenceEngine = new InferenceEngine(userInterface);
    }

    /**
     * Ajoute une règle au moteur d'inférence.
     * 
     * Cette méthode permet d'ajouter une règle au moteur d'inférence. La règle est fournie
     * sous forme d'une chaîne de caractères dans un format lisible par un humain. Le moteur
     * d'inférence utilisera cette règle pour tirer des conclusions lors de la résolution des faits.
     * 
     * @param ruleAsHumanFormat La règle à ajouter, sous forme de chaîne de caractères lisible par un humain.
     * @throws IllegalArgumentException Si la règle fournie est invalide ou ne peut pas être analysée.
     */
    public void addRule(final String ruleAsHumanFormat) {
        this.inferenceEngine.addRule(ruleAsHumanFormat);
    }

    public void addRulesFromFile(final File file) {
        try (FileReader fileReader = new FileReader(file); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            bufferedReader.lines().forEach(this::addRule);
        } catch (Exception e) {
            
        }
    }

    /**
     * Résout les faits en utilisant les règles et les données disponibles dans le moteur d'inférence.
     * 
     * Cette méthode lance le processus de résolution des faits en utilisant les règles définies et les
     * faits déjà disponibles. Elle retourne une liste de faits qui représentent les conclusions tirées
     * par le moteur d'inférence.
     * 
     * @return Une liste de faits résultant de l'inférence, chaque fait représentant une conclusion tirée.
     */
    public List<Fact> resolve() {
        return this.inferenceEngine.resolve();
    }
}
