package service.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.*;

import exception.CandidateNotFoundException;
import model.Candidate;
import model.HiringTask;
import service.factory.TaskFactory;
import service.HiringService;
import util.StringsUtil;
import util.DataUtils;
import util.AppLogger;

public class TaskMenu {
    public static void MenuTask(ArrayList<Candidate> Allcandidates, HiringService hiringService, Scanner sc) {

        Logger logger = AppLogger.getLogger(TaskMenu.class);
        while (true) {
            ArrayList<Candidate> candidates = StringsUtil.ValidCandidate(Allcandidates);
            StringsUtil.ListCandidates(candidates);
            System.out.print("Select Candidate(ID) or 0 to go back:");
            String selected_candidate = sc.nextLine();

            if (selected_candidate.equals("0")) {
                return; // torna al menu principale
            }

            Candidate candidate;
            try {
                candidate = DataUtils.findCandidateById(candidates, selected_candidate);
            } catch (CandidateNotFoundException e) {
                System.out.println("Candidate not found");
                logger.warning("Candidato con ID: "+selected_candidate+" non trovato");
                continue; // ripeti il ciclo per chiedere un ID valido
            }

            System.out.println(
                    "Candidate selected: " + candidate.getFullName() + " | job level: " + candidate.getJobLevel());
            logger.info("Candidato selezionato: " + candidate.getFullName());
            // MENU ASSEGNAZIONI TASKS-------------------------------------

            // ottieni task disponibili per questo candidato
            List<HiringTask> availableTasks = TaskFactory.getAvailableTasksForStage(
                    candidate.getProcess().getCurrentStage(),
                    candidate.getJobLevel());

            List<HiringTask> filteredTasks = new ArrayList<>();

            for (HiringTask available : availableTasks) {
                boolean alreadyAssigned = false;

                for (HiringTask assigned : candidate.getTasks()) {
                    if (assigned.getClass().equals(available.getClass())) {
                        alreadyAssigned = true;
                        break;
                    }
                }

                if (!alreadyAssigned) {
                    filteredTasks.add(available);
                    // logger.info("Task disponibili: "+ available);
                }
            }

            if (filteredTasks.isEmpty()) {
                System.out.println("No task available for the candidate in this stage of the process");
                logger.warning("No task disponibili");
                continue;
            }
            // MENU TASK
            System.out.println("Task available:");
            for (int i = 0; i < filteredTasks.size(); i++) {
                System.out.println((i + 1) + ". " + filteredTasks.get(i).getName());
            }
            // System.out.println("0. Cambia candidato");
            System.out.println("0. Go Back");

            // scan TASK
            System.out.print("Select task to assign: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Insert valid number.");
                logger.severe("Inverito numero invalido");
                continue;
            }

            if (choice == 0)
                continue;
            // if (choice == 0) continue;

            if (choice < 1 || choice > filteredTasks.size()) {
                System.out.println("Unvalid choice. Try again.");
                logger.warning("Scelta non valida ");
                continue;
            }

            HiringTask selectedTask = filteredTasks.get(choice - 1);

            try {
                hiringService.assignTask(candidate, selectedTask);
                System.out.println("Task assigned: " + selectedTask.getName());
                logger.info("Task "+ selectedTask.getName()+" assegnata a "+ candidate.getFullName());
                break;
            } catch (Exception e) {
                System.out.println("Error assigned task: " + e.getMessage());
                logger.warning("Errore assegnazione task");
            }
        }
    }

}
