package io.nirahtech.artificialintelligence.utils;

import java.util.logging.ConsoleHandler;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Log {
    private static final Logger LOGGER = Logger.getLogger(Log.class.getName());

    static {
        // Configure the logger
        configureLogger();
    }

    private Log() {
        // Private constructor to prevent instantiation
    }

    private static void configureLogger() {
        // Remove default handlers
        Logger rootLogger = Logger.getLogger("");
        Handler[] handlers = rootLogger.getHandlers();
        for (Handler handler : handlers) {
            rootLogger.removeHandler(handler);
        }

        // Add a console handler
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setFormatter(new CustomFormatter());
        consoleHandler.setLevel(Level.ALL);
        LOGGER.addHandler(consoleHandler);
        
        // Set the level of the logger itself
        LOGGER.setLevel(Level.ALL);
    }

    public static void debug(String message) {
        LOGGER.log(Level.FINE, message);
    }

    public static void debug(String message, Throwable throwable) {
        LOGGER.log(Level.FINE, message, throwable);
    }
    
    public static void info(String message) {
        LOGGER.log(Level.INFO, message);
    }

    public static void info(String message, Throwable throwable) {
        LOGGER.log(Level.INFO, message, throwable);
    }

    public static void warning(String message) {
        LOGGER.log(Level.WARNING, message);
    }

    public static void warning(String message, Throwable throwable) {
        LOGGER.log(Level.WARNING, message, throwable);
    }

    public static void error(String message) {
        LOGGER.log(Level.SEVERE, message);
    }

    public static void error(String message, Throwable throwable) {
        LOGGER.log(Level.SEVERE, message, throwable);
    }

    public static void severe(String message) {
        LOGGER.log(Level.SEVERE, message);
    }

    public static void severe(String message, Throwable throwable) {
        LOGGER.log(Level.SEVERE, message, throwable);
    }
    
    public static void trace(String message) {
        LOGGER.log(Level.FINER, message);
    }

    public static void trace(String message, Throwable throwable) {
        LOGGER.log(Level.FINER, message, throwable);
    }

    static class CustomFormatter extends Formatter {
        private final SimpleFormatter formatter = new SimpleFormatter();

        @Override
        public String format(LogRecord record) {
            StringBuilder builder = new StringBuilder();
            builder.append("[")
                    .append(record.getLevel())
                    .append("] ")
                    .append(record.getSourceClassName())
                    .append(" - ")
                    .append(record.getMessage())
                    .append("\n");

             if (record.getThrown() != null) {
                builder.append("  Exception: ");
                builder.append(record.getThrown().toString());
                builder.append("\n");
                for(StackTraceElement ste : record.getThrown().getStackTrace()){
                    builder.append("\t at ");
                    builder.append(ste);
                    builder.append("\n");
                }
             }


            return builder.toString();
        }
    }
}
