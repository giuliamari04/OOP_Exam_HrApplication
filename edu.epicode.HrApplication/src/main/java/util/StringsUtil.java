package util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.ApplicationStatus;
import model.Candidate;
import model.HiringTask;
import java.util.Scanner;

import exception.CandidateNotFoundException;

//manipolazione stringhe - solitamente final e statiche
public class StringsUtil {
    public static void ReportCandidates(List<Candidate> candidates) {
        candidates.sort(Comparator.comparingInt(c -> c.getCurrentStage().ordinal()));

        for (Candidate c : candidates) {
            System.out.println(
                    "----------------------------------------------------------------------------------------------------");

            System.out.println(c.getId()+" ID "+c.getFullName() + "("+c.getJobLevel()+" : status "+ c.getStatus()+") has " + c.getTasks().size() + " tasks assigned");
            for (HiringTask t : c.getTasks()) {
                System.out.println(" - task name:" + t.getName() + " | task stage: " + t.getStage() + " | Completed: "
                        + t.isCompleted());
                System.out
                        .println("Candidate in the stage " + c.getCurrentStage() + " and the status of the process is: " + c.getStatus());
            }
            System.out.println(
                    "----------------------------------------------------------------------------------------------------");

        }

    }

    public static void ListCandidates(List<Candidate> candidates) {
        System.out.println("CANDIATES LIST");
        candidates.sort(Comparator.comparingInt(c -> c.getCurrentStage().ordinal()));

        for (Candidate c : candidates) {
            if (c.getTasks().size() == 1) {
                System.out.print(
                        "ID: " + c.getId() + " | " + c.getFullName() + "(" + c.getJobLevel() + ") has submitted CV |");
                for (HiringTask t : c.getTasks()) {
                    if (t.isCompleted()) {
                        System.out.println(" has been evaluated as suitable | assign new task");
                    }
                    if (!t.isCompleted()) {
                        System.out.println("To evaluate");
                    }
                    System.out.println("");
                }

            } else {
                System.out.println("ID: " + c.getId() + " | " + c.getFullName() + "(" + c.getJobLevel() + ") has "
                        + c.getTasks().size() + " tasks assigned: ");
                for (HiringTask t : c.getTasks()) {
                    System.out.print(" | task name:" + t.getName());
                    if (t.isCompleted()) {
                        System.out.println("| completed");
                    }
                    if (!t.isCompleted()) {
                        System.out.println("| to evaluate ");
                    }
                }
                System.out.println("");
            }
        }
    }

    public static ArrayList<Candidate> ValidCandidate(ArrayList<Candidate> Allcandidates) {
        ArrayList<Candidate> candidates = Allcandidates.stream()
                .filter(c -> c.getStatus() != ApplicationStatus.HIRED
                        && c.getStatus() != ApplicationStatus.REJECTED
                        && c.getStatus() != ApplicationStatus.OFFER
                    )
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        return candidates;
    }

    public static void ShortListCandidates(ArrayList<Candidate> candidates){
        for (Candidate c : candidates) {
        System.out.println("ID: " + c.getId() + " | " + c.getFullName() + "(" + c.getJobLevel() + ") - position: "+ c.getPosition());
        }
    }
    public static void printCandidateDetails(ArrayList<Candidate> candidates, Scanner sc) {
        ShortListCandidates(candidates);
        System.out.print("Slect Candidate (ID) or 0 to go back:");
        String selected_candidate = sc.nextLine();
        Candidate c =null;
         if (selected_candidate.equals("0")) {
                return; // torna al menu principale
            }
            try {
                c = DataUtils.findCandidateById(candidates, selected_candidate);
            } catch (CandidateNotFoundException e) {
                System.out.println("Candidate not found");
                // ripeti il ciclo per chiedere un ID valido
            }

        System.out.println(
                "----------------------------------------------------------------------------------------------------");
        System.out.println(
                "ID: " + c.getId() + " | " + c.getFullName() + " (" + c.getJobLevel() + ") | Status: " + c.getStatus());
        System.out.println("Current stage: " + c.getCurrentStage());
        System.out.println("Tasks assigned: " + c.getTasks().size());

        for (HiringTask t : c.getTasks()) {
            System.out.println(" - Task name: " + t.getName()
                    + " | Stage: " + t.getStage()
                    + " | Completed: " + t.isCompleted()
                    + " | Result: " + (t.getResult() != "null" ? t.getResult() : "not evaluated yet"));
        }
        System.out.println(
                "----------------------------------------------------------------------------------------------------");
    }

}
