package service;

import model.ApplicationStatus;
import model.Candidate;
import util.DataUtils;

import java.util.ArrayList;
import java.util.Scanner;

import exception.CandidateNotFoundException;

public class OfferResponseMenu {

    public static void handleOfferResponse(ArrayList<Candidate> candidates, Scanner sc) {
        // Filtra candidati con offerta (esempio: stage finale completato e status non ancora HIRED/REJECTED)
        ArrayList<Candidate> offerCandidates = candidates.stream()
                .filter(c -> c.getCurrentStage() != null
                        && c.getStatus() != ApplicationStatus.HIRED
                        && c.getStatus() != ApplicationStatus.WITHDRAWN)
                 .filter(c -> c.getCurrentStage().toString().equals("OFFER")) // oppure un metodo c.isOfferStage()
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll); // <<< qui è un ArrayList

        if (offerCandidates.isEmpty()) {
            System.out.println("No Candidates with an offer to manage available");
            return;
        }

        System.out.println("Candidates with OFFER:");
        for (Candidate c : offerCandidates) {
            System.out.println("ID: " + c.getId() + " | " + c.getFullName() + " | Status: " + c.getStatus());
        }

        System.out.print("Select a candidate (ID) to record response or 0 to go back:");
        String input = sc.nextLine();
        if (input.equals("0")) return;

        Candidate candidate;
        try {
            candidate = DataUtils.findCandidateById(offerCandidates, input);
        } catch (CandidateNotFoundException e) {
            System.out.println("Candidate not found.");
            return;
        } catch (Exception e){
            System.out.println("Invalid value.");
            return;
        }

        System.out.print("Has the candidate accepted the offer? (Y/N): ");
        String risposta = sc.nextLine().trim().toUpperCase();

        if (risposta.equals("Y")) {
            candidate.setCurrentStatus(ApplicationStatus.HIRED);
            System.out.println(candidate.getFullName() + " has accepted the offer. Status changed to HIRED.");
        } else if (risposta.equals("N")) {
            candidate.setCurrentStatus(ApplicationStatus.WITHDRAWN);
            System.out.println(candidate.getFullName() + " has refused the offer. Status changed to WITHDRAWN.");
        } else {
            System.out.println("Invalid Input. Operation Failed.");
        }
    }
}
