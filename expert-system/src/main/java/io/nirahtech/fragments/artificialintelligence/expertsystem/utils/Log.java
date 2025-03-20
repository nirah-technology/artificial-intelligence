package io.nirahtech.fragments.artificialintelligence.expertsystem.utils;

import java.io.FileInputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;

/**
 * Fournit un mécanisme de journalisation personnalisé utilisant le framework de journalisation Java {@link java.util.logging}.
 * Cette classe permet de créer un logger associé à une classe spécifique et de l'utiliser pour enregistrer des messages
 * à différents niveaux de gravité : erreur, avertissement, information et débogage.
 * <p>
 * La configuration de la journalisation est chargée à partir du fichier {@code logging.properties} situé dans le répertoire
 * {@code src/main/resources} au moment de la création du logger.
 * </p>
 * 
 * Exemple d'utilisation :
 * <pre>
 *   Log logger = Log.getLogger(MaClasse.class);
 *   logger.info("Ceci est un message d'information");
 *   logger.error("Ceci est un message d'erreur");
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class Log {

    private final Logger logger;

    /**
     * Crée un logger personnalisé pour la classe donnée.
     * La configuration du logger est lue à partir du fichier de configuration {@code logging.properties}.
     * 
     * @param classToLog La classe pour laquelle le logger est créé.
     * @return Une instance de {@code Log} configurée pour la classe spécifiée.
     */
    public static Log getLogger(final Class<?> classToLog) {
        try {
            // Charger manuellement la configuration du fichier
            LogManager.getLogManager().readConfiguration(new FileInputStream("src/main/resources/logging.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        final Logger logger = Logger.getLogger(classToLog.getSimpleName());
        return new Log(logger);
    }

    /**
     * Constructeur privé pour initialiser le logger avec une instance de {@link Logger}.
     * 
     * @param logger L'instance de {@link Logger} à utiliser pour la journalisation.
     */
    private Log(final Logger logger) {
        this.logger = logger;
    }

    /**
     * Enregistre un message avec le niveau de gravité {@code SEVERE} (erreur).
     * 
     * @param message Le message à enregistrer.
     */
    public void error(String message) {
        this.logger.severe(message);
    }

    /**
     * Enregistre un message avec le niveau de gravité {@code WARNING} (avertissement).
     * 
     * @param message Le message à enregistrer.
     */
    public void warning(String message) {
        this.logger.warning(message);
    }

    /**
     * Enregistre un message avec le niveau de gravité {@code INFO} (information).
     * 
     * @param message Le message à enregistrer.
     */
    public void info(String message) {
        this.logger.info(message);
    }

    /**
     * Enregistre un message avec le niveau de gravité {@code FINEST} (débogage).
     * 
     * @param message Le message à enregistrer.
     */
    public void debug(String message) {
        this.logger.finest(message);
    }
}
