package service.factory;

import model.*;
import model.stage.HiringProcess.ComplexHiringProcess;
import model.stage.HiringProcess.SimpleHiringProcess;
import model.stage.HiringProcess.TechnicalHiringProcess;
// import model.stage.*;
import model.task.ScreeningCV;

public class CandidateFactory {

    public static Candidate createCandidate(
        String name,
        String surname,
        String email,
        JobLevel level,
        JobPosition position) {

    Candidate candidate = new CandidateBuilder()
            .name(name)
            .surname(surname)
            .email(email)
            .jobLevel(level)
            .position(position)
            .build();

    if (level == JobLevel.JUNIOR) {
        candidate.setProcess(new SimpleHiringProcess());
    } else if (level == JobLevel.MID) {
        candidate.setProcess(new TechnicalHiringProcess());
    } else {
        candidate.setProcess(new ComplexHiringProcess());
    }

    candidate.addTask(new ScreeningCV());
    return candidate;
}

}
