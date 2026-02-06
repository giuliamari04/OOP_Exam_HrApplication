package util;

import java.util.Scanner;
import java.util.function.Consumer;

import model.*;
import service.factory.CandidateFactory;

public class ScannerCandidate {

    public static Candidate createNewCandidate(Scanner sc) {

        String name = readValidatedString(sc, "Name: ", ValidationUtils::validateName);
        String surname = readValidatedString(sc, "Surname: ", ValidationUtils::validateSurname);
        String email = readValidatedString(sc, "Email: ", ValidationUtils::validateEmail);

        JobLevel level;
        while (true) {
            try {
                System.out.print("Job Level (JUNIOR/MID/SENIOR/INTERN): ");
                level = JobLevel.valueOf(sc.nextLine().toUpperCase().trim());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Valore non valido.");
            }
        }

        JobPosition position;
        while (true) {
            try {
                System.out.print("Position (DEVELOPER/DESIGNER/MANAGER): ");
                position = JobPosition.valueOf(sc.nextLine().toUpperCase().trim());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Valore non valido.");
            }
        }

        return CandidateFactory.createCandidate(
                name, surname, email, level, position);
    }
 
    //per evitare tanti while e try/catch
    public static String readValidatedString(Scanner sc, String prompt, Consumer<String> validator) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            try {
                validator.accept(input);
                return input;
            } catch (IllegalArgumentException e) {
                System.out.println("Error. " + e.getMessage() + " Try again.");
            }
        }
    }

}
