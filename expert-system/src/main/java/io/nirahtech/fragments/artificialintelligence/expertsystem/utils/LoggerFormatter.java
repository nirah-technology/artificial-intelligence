package io.nirahtech.fragments.artificialintelligence.expertsystem.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

/**
 * Cette classe permet de formater les enregistrements de log (log records) selon un format personnalisé.
 * Elle étend la classe {@link Formatter} de l'API de logging Java pour adapter l'affichage des logs à un format
 * spécifique qui inclut la date, le niveau de log, le nom de la classe, le nom de la méthode, et le message du log.
 * 
 * <p>
 * Le format des logs sera le suivant :
 * </p>
 * <pre>
 * yyyy-MM-dd HH:mm:ss.SSS Niveau NomDeClasse.nomDeMéthode: Message du log
 * </pre>
 * <p>
 * Par exemple :
 * </p>
 * <pre>
 * 2025-03-14 12:45:30.123 INFO LoggerFormatter.format: Initialisation réussie
 * </pre>
 * 
 * <p>
 * La classe utilise un format de date de type {@code yyyy-MM-dd HH:mm:ss.SSS}, qui inclut l'année, le mois,
 * le jour, l'heure, la minute, la seconde et les millisecondes.
 * </p>
 * 
 * <p>
 * Les informations extraites pour chaque enregistrement sont les suivantes :
 * </p>
 * <ul>
 *     <li>La date et l'heure de l'événement, formatée en {@code yyyy-MM-dd HH:mm:ss.SSS}</li>
 *     <li>Le niveau du log (par exemple {@code INFO}, {@code DEBUG})</li>
 *     <li>Le nom de la classe émettrice du log, réduit à son nom de classe (par exemple {@code LoggerFormatter})</li>
 *     <li>Le nom de la méthode où le log a été généré</li>
 *     <li>Le message du log généré par l'enregistrement</li>
 * </ul>
 * 
 * <p>
 * Exemple de sortie :
 * </p>
 * <pre>
 * 2025-03-14 12:45:30.123 INFO LoggerFormatter.format: Initialisation réussie
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 * @since 2025-03-14
 */
public class LoggerFormatter extends Formatter {

    /**
     * Le format utilisé pour structurer l'affichage des logs. Ce format est composé des éléments suivants :
     * <ul>
     *     <li><b>Niveau</b>: Le niveau du log (par exemple {@code INFO})</li>
     *     <li><b>NomDeClasse</b>: Le nom de la classe émettrice du log</li>
     *     <li><b>NomDeMéthode</b>: Le nom de la méthode qui a généré le log</li>
     *     <li><b>Message</b>: Le message contenu dans l'enregistrement du log</li>
     * </ul>
     */
    private static final String FORMAT = "%-5s\t %2$s.%3$s:\t %4$s%n";

    /**
     * Objet {@link SimpleDateFormat} utilisé pour formater la date de l'enregistrement du log.
     * Le format de date utilisé est {@code yyyy-MM-dd HH:mm:ss.SSS}.
     */
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    
    /**
     * Constructeur par défaut de la classe {@code LoggerFormatter}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de LoggerFormatter.
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car
     * LoggerFormatter ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public LoggerFormatter() {
        // Aucun initialisation spécifique n'est nécessaire.
    }

    /**
     * Formate un enregistrement de log ({@link LogRecord}) en une chaîne de caractères selon le format défini.
     * Cette méthode extrait les informations suivantes :
     * <ul>
     *     <li>La date de l'enregistrement</li>
     *     <li>Le niveau du log (par exemple {@code INFO}, {@code DEBUG})</li>
     *     <li>Le nom de la classe émettrice du log (formaté pour afficher uniquement le nom de la classe)</li>
     *     <li>Le nom de la méthode où le log a été généré</li>
     *     <li>Le message du log</li>
     * </ul>
     * 
     * @param record L'enregistrement de log à formater.
     * @return La chaîne de caractères formatée contenant les informations du log.
     */
    @Override
    public String format(LogRecord record) {
        // Formatage de la date
        String date = sdf.format(new Date(record.getMillis()));

        // Niveau de log (par exemple INFO, DEBUG)
        String level = record.getLevel().getLocalizedName();

        // Nom de la classe générant le log (affiche uniquement le nom de la classe)
        String logger = record.getLoggerName();
        if (logger.length() > 0 && logger.contains(".")) {
            logger = logger.substring(logger.lastIndexOf('.') + 1);  // Affiche seulement le nom de la classe
        }

        // Nom de la méthode générant le log
        String methodName = record.getSourceMethodName() != null ? record.getSourceMethodName() : "unknown";

        // Message du log
        String message = formatMessage(record);

        // Retourne le formatage complet
        return sdf.format(new Date(record.getMillis())) + " " + String.format(FORMAT, level, logger, methodName, message);
    }
}
