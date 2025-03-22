package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.Log;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph.Graphs;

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

    private static final Log LOGGER = Log.getLogger(ExpertSystem.class);

    /** Le moteur d'inférence utilisé pour ajouter des règles et résoudre des faits. */
    private final InferenceEngine inferenceEngine;

    public static ExpertSystem newInstance() {
        return new ExpertSystem();
    }

    /**
     * Constructeur de la classe {@code ExpertSystem}.
     * 
     */
    private ExpertSystem() {
        LOGGER.info("Initialisation du système expert.");
        this.inferenceEngine = new InferenceEngine();
        LOGGER.info("Système expert initialisé avec succès.");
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
        if (ruleAsHumanFormat == null || ruleAsHumanFormat.isBlank()) {
            LOGGER.warning("Tentative d'ajout d'une règle vide ou nulle.");
            throw new IllegalArgumentException("La règle fournie est invalide.");
        }
        LOGGER.info("Ajout d'une règle: " + ruleAsHumanFormat);
        this.inferenceEngine.addRule(ruleAsHumanFormat);
        LOGGER.info("Règle ajoutée avec succès.");
    }

    public final Collection<Rule> listRules() {
        return Collections.unmodifiableCollection(this.inferenceEngine.getRules());
    }

    /**
     * Ajoute une règle au moteur d'inférence.
     * 
     * Cette méthode permet d'ajouter une règle au moteur d'inférence. La règle est fournie
     * sous forme d'un objet Java. Le moteur d'inférence utilisera cette règle pour tirer des conclusions lors de la résolution des faits.
     * 
     * @param rule La règle à ajouter.
     * @throws IllegalArgumentException Si la règle fournie est invalide ou ne peut pas être analysée.
     */
    public void addRule(final Rule rule) {
        if (rule == null) {
            LOGGER.warning("Tentative d'ajout d'une règle nulle.");
            throw new IllegalArgumentException("La règle ne peut pas être nulle.");
        }
        LOGGER.info("Ajout d'une règle objet: " + rule);
        this.inferenceEngine.addRule(rule);
        LOGGER.info("Règle ajoutée avec succès.");
    }

    /**
     * Charge un ensemble de règles défini dans un fichier et les ajoute au moteur d'inférence.
     * 
     * @param file Le fichier qui contient des règles sous forme d'une chaîne de caractères dans un format lisible par un humain.
     */
    public void loadAndAddRules(final File file) {
        if (file == null || !file.exists()) {
            LOGGER.error("Fichier des règles introuvable: " + (file != null ? file.getAbsolutePath() : "null"));
            throw new IllegalArgumentException("Le fichier des règles est invalide ou inexistant.");
        }
        LOGGER.info("Chargement des règles depuis le fichier: " + file.getAbsolutePath());
        try (FileReader fileReader = new FileReader(file); BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            bufferedReader.lines().forEach(rule -> {
                LOGGER.debug("Lecture de la règle: " + rule);
                this.addRule(rule);
            });
            LOGGER.info("Toutes les règles ont été chargées avec succès.");
        } catch (Exception e) {
            LOGGER.error("Erreur lors du chargement des règles: " + e.getMessage());
        }
    }

    public void displayMermaidGraphOfRules() {
        Graphs.displayMermaidGraphOfRules(this.listRules());
    }

    /**
     * Résout les faits en utilisant les règles et les données disponibles dans le moteur d'inférence.
     * 
     * Cette méthode lance le processus de résolution des faits en utilisant les règles définies et les
     * faits déjà disponibles. Elle retourne une liste de faits qui représentent les conclusions tirées
     * par le moteur d'inférence.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @return Une liste de faits résultant de l'inférence, chaque fait représentant une conclusion tirée.
     */
    public List<Fact> resolve(final ExpertSystemUserInterface userInterface) {
        LOGGER.info("Démarrage du processus de résolution des faits.");
        List<Fact> results = this.inferenceEngine.resolve(userInterface);
        LOGGER.info("Résolution terminée. Nombre de faits trouvés: " + results.size());
        return results;
    }

}
