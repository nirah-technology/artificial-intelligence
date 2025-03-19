package io.nirahtech.fragments.artificialintelligence.expertsystem.utils;

import java.io.FileInputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class Log {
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

    private final Logger logger;

    private Log(final Logger logger) {
        this.logger = logger;
    }

    public void error(String message) {
        this.logger.severe(message);
    }

    public void warning(String message) {
        this.logger.warning(message);
    }

    public void info(String message) {
        this.logger.info(message);
    }

    public void debug(String message) {
        this.logger.finest(message);
    }

}
