package service.observer;

import model.Candidate;
import model.stage.HiringProcess;
import model.ApplicationStatus;

public class ProcessReportObserver implements CandidateObserver {

    @Override
    public void onStageChange(Candidate c, HiringProcess oldStage, HiringProcess newStage) {
        System.out.println("[REPORT] " + c.getFullName()+ " advanced from " + oldStage + " to " + newStage);
    }

    @Override
    public void onStatusChange(Candidate c, ApplicationStatus oldStatus, ApplicationStatus newStatus) {
        System.out.println("[REPORT] " + c.getFullName() + " status changed: from " + oldStatus + " to " + newStatus);
    }
}
