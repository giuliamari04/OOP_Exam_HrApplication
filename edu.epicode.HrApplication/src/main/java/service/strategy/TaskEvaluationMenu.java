package service.strategy;

import model.ApplicationStatus;
import model.Candidate;
import model.HiringTask;
import model.stage.HiringProcess;
import model.task.TaskResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.*;
import util.DataUtils;
import util.AppLogger;
import util.StringsUtil;


import exception.CandidateNotFoundException;

public class TaskEvaluationMenu {

    public static void MenuEvaluateTask(ArrayList<Candidate> Allcandidates, Scanner sc) {
        Logger logger = AppLogger.getLogger(TaskMenu.class);
        ArrayList<Candidate> candidates = StringsUtil.ValidCandidate(Allcandidates);
        StringsUtil.ListCandidates(candidates);
        System.out.print("Select candidate (ID) for the evaluation or 0 to go back: ");
        String input = sc.nextLine();
        if (input.equals("0")) {
                return; // torna al menu principale
            } else {
            logger.info("Candidato ID selezionato per valutazione:"+input);
        }

        try {
            Candidate candidate = DataUtils.findCandidateById(candidates, input);

            List<HiringTask> allTasks = candidate.getTasks();
            if (allTasks.isEmpty()) {
                System.out.println("No task assigned to this candidate");
                return;
            }

            // filtra SOLO task non completate
            List<HiringTask> pendingTasks = new ArrayList<>();
            for (HiringTask t : allTasks) {
                if (!t.isCompleted()) {
                    pendingTasks.add(t);
                }
            }

            if (pendingTasks.isEmpty()) {
                System.out.println("No task to evaluate available.");
                return;
            }

            System.out.println("Task to complete:");
            for (int i = 0; i < pendingTasks.size(); i++) {
                System.out.println((i + 1) + ". " + pendingTasks.get(i));
            }

            // selezione task
            System.out.print("Select task to evaluate: ");
            int taskIndex = Integer.parseInt(sc.nextLine()) - 1;
            HiringTask taskToEvaluate = pendingTasks.get(taskIndex);

            // valutazione
            TaskResult score;
            while (true) {
                try {
                    System.out.print("Evaluate: (PASSED / FAILED): ");
                    score = TaskResult.valueOf(sc.nextLine().toUpperCase().trim());
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Unvalid value. Try again.");
                }
            }

            taskToEvaluate.evaluate(score);
            String result = (taskToEvaluate.getResult()=="null") ? "not evaluated yet" :taskToEvaluate.getResult();
            System.out.println("Task completed: "
                    + taskToEvaluate.getName()
                    + " | Result: " + result);

            // UNA FAILED = REJECTED
            if (score == TaskResult.FAILED) {
                candidate.setCurrentStatus(ApplicationStatus.REJECTED);
                System.out.println(" Task failed. Candidate REJECTED.");
                return;
            }

            // se tutte le task dello stage corrente sono completate
            if (!candidate.allTasksCompletedForCurrentStage()) {
                System.out.println("Not all previous tasks are completed. Cannot advance.");
            } else {
                HiringProcess process = candidate.getProcess();

                if (process.isFinalStage()) {
                    candidate.setCurrentStatus(ApplicationStatus.OFFER);
                    System.out.println("Candidate HAS SUCCESFULLY PASSED the selection process");
                } else {
                    process.advanceStage();
                    System.out.println("Advance to stage: " + process.getCurrentStage());
                }
            }

        } catch (CandidateNotFoundException e) {
            System.out.println("Candidate not found or invalid input");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Unvalid Task");
        }
    }

}
