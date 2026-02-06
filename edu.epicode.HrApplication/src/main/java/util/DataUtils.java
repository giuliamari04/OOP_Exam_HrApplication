package util;

import java.util.ArrayList;

import exception.CandidateNotFoundException;
import model.Candidate;

//formattare date
public class DataUtils {
     public static Candidate findCandidateById(ArrayList<Candidate> candidates, String identifier) {
        for (Candidate candidate : candidates) {
            if (Integer.toString(candidate.getId()).equalsIgnoreCase(identifier)) {
                return candidate;
            }
        }
        throw new CandidateNotFoundException("Candidate with this ID not fount: ID - " + identifier);
    }
}
