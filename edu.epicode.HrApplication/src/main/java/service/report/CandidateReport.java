package service.report;

import model.Candidate;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import util.AppLogger;

// import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.logging.Logger;

public class CandidateReport {

    private static final Logger logger = AppLogger.getLogger(CandidateReport.class);

    /**
     * Esporta la lista di candidati in JSON nella cartella service/report/reportJson
     * Sovrascrive automaticamente il file se esiste già
     */
    public static void exportToJson(List<Candidate> candidates, String filename) {
        Path folderPath = Paths.get("src/main/java/service/report/reportJson");
        Path filePath = folderPath.resolve(filename + ".json");

        try {
            // Crea cartella se non esiste
            if (!Files.exists(folderPath)) {
                Files.createDirectories(folderPath);
            }

            // Scrive il file JSON sovrascrivendo quello esistente
            try (FileWriter fw = new FileWriter(filePath.toFile(), false)) { // false = sovrascrive
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(candidates, fw);
            }

            // Messaggio pulito e logging
            logger.info("Candidati esportati in JSON: " + filePath.toString());
            logger.info("Report JSON esportato: " + filePath.toString());

        } catch (IOException e) {
            System.out.println("Errore scrittura JSON: " + e.getMessage());
            logger.severe("Errore export JSON: " + e.getMessage());
        }
    }
}
