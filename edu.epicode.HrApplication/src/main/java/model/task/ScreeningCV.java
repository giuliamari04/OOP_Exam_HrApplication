package model.task;

import model.HiringTask;
import model.stage.ComplexStage;

public class ScreeningCV extends HiringTask {

    public ScreeningCV() {
        super("Screening CV", ComplexStage.SCREENING);
    }
}
