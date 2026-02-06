package util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;

/**
 * Logger centralizzato per l'applicazione HR Candidate Management
 * Gestisce log su file e console con formato leggibile
 */
public final class AppLogger {

    private static final String LOG_DIR = "documentation/logs";
    private static final String LOG_FILE = "app.log";
    private static boolean initialized = false;

    private AppLogger() {
        throw new UnsupportedOperationException("Classe utility non istanziabile");
    }

    /** Inizializza il logger (da chiamare all'avvio del programma) */
    public static synchronized void setup() {
        if (initialized) return;

        try {
            Path logDir = Paths.get(LOG_DIR);
            if (!Files.exists(logDir)) {
                Files.createDirectories(logDir);
            }

            Logger rootLogger = Logger.getLogger("");
            // Rimuove handler di default
            for (Handler handler : rootLogger.getHandlers()) {
                rootLogger.removeHandler(handler);
            }

            // File handler
            FileHandler fileHandler = new FileHandler(LOG_DIR + "/" + LOG_FILE, true);
            fileHandler.setFormatter(new CustomFormatter());
            fileHandler.setLevel(Level.ALL);

            // Console handler
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setFormatter(new CustomFormatter());
            consoleHandler.setLevel(Level.INFO);

            rootLogger.addHandler(fileHandler);
            rootLogger.addHandler(consoleHandler);
            rootLogger.setLevel(Level.ALL);

            initialized = true;

        } catch (IOException e) {
            System.err.println("Errore inizializzazione logger: " + e.getMessage());
        }
    }

    /** Ottieni logger per la classe specifica */
    public static Logger getLogger(Class<?> clazz) {
        if (!initialized) setup();
        return Logger.getLogger(clazz.getName());
    }

    /** Formatter personalizzato per log leggibili */
    private static class CustomFormatter extends Formatter {
        private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        @Override
        public String format(LogRecord record) {
            StringBuilder sb = new StringBuilder();
            sb.append("[")
              .append(LocalDateTime.now().format(DATE_FORMAT))
              .append("] [")
              .append(record.getLevel())
              .append("] [")
              .append(getSimpleClassName(record.getLoggerName()))
              .append("] - ")
              .append(formatMessage(record))
              .append(System.lineSeparator());

            if (record.getThrown() != null) {
                sb.append("Exception: ").append(record.getThrown()).append(System.lineSeparator());
            }

            return sb.toString();
        }

        private String getSimpleClassName(String fullName) {
            if (fullName == null) return "Unknown";
            int lastDot = fullName.lastIndexOf('.');
            return lastDot > 0 ? fullName.substring(lastDot + 1) : fullName;
        }
    }
}
