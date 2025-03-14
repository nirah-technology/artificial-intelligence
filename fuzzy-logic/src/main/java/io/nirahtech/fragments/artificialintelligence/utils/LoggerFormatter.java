package io.nirahtech.fragments.artificialintelligence.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class LoggerFormatter extends Formatter {

    private static final String FORMAT = "%-5s %2$s.%3$s: %4$s%n";
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    @Override
    public String format(LogRecord record) {
        // Date format
        String date = sdf.format(new Date(record.getMillis()));

        // Level (e.g., INFO, DEBUG)
        String level = record.getLevel().getLocalizedName();

        // Logger (class name or short name)
        String logger = record.getLoggerName();
        if (logger.length() > 0 && logger.contains(".")) {
            logger = logger.substring(logger.lastIndexOf('.') + 1);  // Affiche seulement le nom de la classe (1er niveau)
        }

        // Méthode (Nom de la méthode où le log a été généré)
        String methodName = record.getSourceMethodName() != null ? record.getSourceMethodName() : "unknown";

        // Message du log
        String message = formatMessage(record);

        return sdf.format(new Date(record.getMillis())) + " " + String.format(FORMAT, level, logger,methodName , message);
    }
}
