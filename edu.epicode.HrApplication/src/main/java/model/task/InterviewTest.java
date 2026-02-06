package model.task;

import model.HiringTask;
import model.stage.ComplexStage;

public class InterviewTest extends HiringTask {
    public InterviewTest() {
        super("Interview Test", ComplexStage.INTERVIEW);
    }
}
