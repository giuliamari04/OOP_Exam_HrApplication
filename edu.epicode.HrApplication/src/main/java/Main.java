
import model.Candidate;
import service.HiringService;
import service.OfferResponseMenu;
import service.UploadDataFile;
import service.observer.ProcessReportObserver;
import service.report.*;
import service.strategy.TaskEvaluationMenu;
import service.strategy.TaskMenu;

import java.util.ArrayList;
import util.StringsUtil;
import util.AppLogger;
import util.ScannerCandidate;
import java.util.Scanner;
import java.util.logging.*;

public class Main {

    public static void main(String[] args) {

        AppLogger.setup(); // logger
        Logger logger = AppLogger.getLogger(Main.class);
        logger.info("Applicazione avviata\n");
        ArrayList<Candidate> candidates = new ArrayList<>();
        HiringService hiringService = new HiringService();
        ProcessReportObserver reportObserver = new ProcessReportObserver();

        Scanner sc = new Scanner(System.in); // scanner unico per tutto il programma
        boolean running = true;
        boolean jsonLoaded = true;

        System.out.println("Benvenuto!");

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Create a new candidate");
            System.out.println("2. Import candidates from JSON file");
            System.out.println("3. Show candidate details");
            System.out.println("4. Assign task to candidate");
            System.out.println("5. Evaluate a candidate's task or CV");
            System.out.println("6. Candidate response to offer");
            System.out.println("7. Process report");
            System.out.println("8. Export candidates to JSON file");
            System.out.println("0. Exit");
            System.out.println("");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    Candidate new_candidate = ScannerCandidate.createNewCandidate(sc);
                    System.out.println("Candidate created");
                    logger.info("Nuovo candidato creato: " + new_candidate.getFullName());
                    candidates.add(new_candidate);
                    break;
                case "2":
                    if (jsonLoaded) {
                        UploadDataFile loader = new UploadDataFile();
                        for (Candidate c : loader.loadCandidatesFromJSON()) {
                            c.addObserver(reportObserver);
                            candidates.add(c);
                        }
                        System.out.println("Candidates uploaded");
                        jsonLoaded = false;
                    } else {
                        System.out.println("File JSON candidates already uploaded");
                    }
                    break;
                case "3":
                    if (candidates.size() > 0) {
                        System.out.println("Info Detail Candidate");
                        StringsUtil.printCandidateDetails(candidates, sc);
                    } else {
                        System.out.println("No candidates uploaded");
                    }
                    break;
                case "4":
                    if (candidates.size()  > 0) {
                        System.out.println("Assign Tasks");
                        TaskMenu.MenuTask(candidates, hiringService, sc);
                    } else {
                        System.out.println("No candidates uploaded");
                    }
                    break;
                case "5":
                    if (candidates.size()  > 0) {
                        System.out.println("Evaluate Tasks and approved CV");
                        TaskEvaluationMenu.MenuEvaluateTask(candidates, sc);
                    } else {
                        System.out.println("No candidates uploaded");
                    }
                    break;
                case "6":
                    System.out.println("Respond to candidate offer");
                    OfferResponseMenu.handleOfferResponse(candidates, sc);
                    break;
                case "7":
                    if (candidates.size() < 1) {
                        System.out.println("No candidates uploaded");
                    } else {
                        StringsUtil.ReportCandidates(candidates);
                    }
                    break;
                case "8":
                    // multithreading - export in parallelo
                    Thread exportThread = new Thread(
                            new ReportExportTask(candidates, "reportCandidates"));
                    exportThread.start();
                    logger.info("Export avviato...");

                    break;

                case "0":
                    System.out.println("Exit...");
                    sc.close();
                    running = false;
                    break;
                default:
                    System.out.println("Unvalid option. Try again");
            }
        }

    }

}
