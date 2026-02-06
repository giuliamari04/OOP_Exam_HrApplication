package util;
import model.JobLevel;
import model.JobPosition;
import model.ApplicationStatus;

//validazioni input
public class ValidationUtils {
    //validazione email con regex
    public static void validateEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!email.matches(emailRegex)) {
            throw new IllegalArgumentException("Invalid email format must contain '@' and a dot: " + email);
        }
    }
    //validazione nome e cognome non nulli, min 2 caratteri, solo lettere
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty() || !name.matches("^[a-zA-Z]+$") || name.length() < 2) {
            throw new IllegalArgumentException("Name cannot be null, empty or less than 3 characters and must contain only letters.");
        }
    }
    public static void validateSurname(String surname) {
        if (surname == null || surname.trim().isEmpty() || !surname.matches("^[a-zA-Z]+$") || surname.length() < 2) {
            throw new IllegalArgumentException("Surname cannot be null, empty or less than 3 characters and must contain only letters.");
        }
    }
    //validazione joblevel position status non nulli
    public static void validateJobLevel(JobLevel joblevel){
        if (joblevel == null) {
            throw new IllegalArgumentException("Job level cannot be null.");
        }
    }
    public static void validateJobPosition(JobPosition position){
        if (position == null) {
            throw new IllegalArgumentException("Job position cannot be null.");
        }
    }
    public static void validateApplicationStatus(ApplicationStatus status){
        if (status == null) {
            throw new IllegalArgumentException("Application status cannot be null.");
        }
    }
}
