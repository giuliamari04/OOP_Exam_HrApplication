package model.task;

import model.HiringTask;
import model.stage.ComplexStage;

public class TechnicalTest extends HiringTask {
    public TechnicalTest() {
        super("Technical Test", ComplexStage.TECHNICAL_TEST);
    }
}
