package model;

import model.stage.ComplexStage;
import model.stage.HiringProcess;

public class DummyProcess implements HiringProcess {

    private ComplexStage currentStage = ComplexStage.SCREENING;

    @Override
    public ComplexStage getCurrentStage() {
        return currentStage;
    }

    @Override
    public void advanceStage() {
        currentStage = currentStage.next();
    }

    @Override
    public boolean isFinalStage() {
        return currentStage.isFinal();
    }
}
