package service.observer;

import model.Candidate;
import model.stage.HiringProcess;
// import model.stage.HiringProcess;
import model.ApplicationStatus;

public interface CandidateObserver {
    void onStageChange(Candidate candidate,HiringProcess oldStage,HiringProcess newStage);
    void onStatusChange(Candidate candidate, ApplicationStatus oldStatus, ApplicationStatus newStatus);
}
