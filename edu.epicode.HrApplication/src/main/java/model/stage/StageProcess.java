package model.stage;

public class StageProcess implements HiringProcess {

    private TechnicalStage stage = TechnicalStage.SCREENING;
      @Override
    public TechnicalStage getCurrentStage() {
        return stage;
    }

    @Override
    public void advanceStage() {
        stage = stage.next();
    }

    @Override
    public boolean isFinalStage() {
        return stage.isFinal();
    }
}
