package service;

import model.Candidate;
import model.HiringTask;
import exception.*;
import model.ApplicationStatus;

public class HiringService {

    public void assignTask(Candidate candidate, HiringTask task) {
        // CONTROLLO DATI NON NULL
        if (candidate == null) {
            throw new CandidateNotFoundException("Candidate does not exist");
        }
        if (task == null) {
            throw new InvalidTaskException("Task does not exist");
        }

        // Controlla se candidato è nello stage finale
        if (candidate.getStatus() == ApplicationStatus.HIRED || candidate.getProcess().isFinalStage()) {
            throw new IllegalStateException("It is not possible to assign tasks to candidates in the final selection process");
        }

          // Controlla se tutte le task precedenti sono completate
        if (!candidate.allTasksCompletedForCurrentStage()) {
            throw new StageNotCompletedException("Candidate has not completed the previous task");
        }

        // AGGIUNGE TASK E AVANZA DI STAGE
        candidate.advanceStage();
        candidate.addTask(task);

    }


}
