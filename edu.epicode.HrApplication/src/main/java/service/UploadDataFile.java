package service;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import com.google.gson.Gson;

import model.Candidate;
import model.stage.HiringProcess.ComplexHiringProcess;
import model.stage.HiringProcess.SimpleHiringProcess;
import model.stage.HiringProcess.TechnicalHiringProcess;
import service.factory.GsonFactory;

public class UploadDataFile {

    public List<Candidate> loadCandidatesFromJSON() {
        try {
            Gson gson = GsonFactory.createGson();

            // legge il file JSON dal classpath
            InputStream is = getClass().getClassLoader().getResourceAsStream("data/candidates.json");
            if (is == null) {
                System.out.println("File JSON non trovato!");
                return new ArrayList<>();
            }

            Candidate[] candidatesArray = gson.fromJson(new InputStreamReader(is), Candidate[].class);
            List<Candidate> candidates = Arrays.asList(candidatesArray);

            for (Candidate c : candidates) {
                c.setId();
                if (c.getProcess() == null) {
                    switch(c.getJobLevel()) {
                        case JUNIOR -> c.setProcess(new SimpleHiringProcess());
                        case MID -> c.setProcess(new TechnicalHiringProcess());
                        case SENIOR -> c.setProcess(new ComplexHiringProcess());
                    }
                }
                System.out.println(c.getFullName() + " tasks: " + c.getTasks().size());
            }

            return candidates;

        } catch (Exception e) {
            System.out.println("Errore caricamento JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
