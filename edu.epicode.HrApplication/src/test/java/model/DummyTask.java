package model;

import model.stage.ComplexStage;

public class DummyTask extends HiringTask {

    public DummyTask() {
        super("Dummy Task", ComplexStage.SCREENING);
    }

    @Override
    public void complete() {
        super.complete();
    }

    @Override
    public boolean isPassed() {
        return super.isPassed();
    }

    @Override
    public ComplexStage getStage() {
        return super.getStage();
    }
}
