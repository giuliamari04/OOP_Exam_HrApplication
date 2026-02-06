package model.stage;

public interface HiringProcess {
    Enum<?> getCurrentStage();

    void advanceStage();

    boolean isFinalStage();

    // SIMPLE STAGE
    public class SimpleHiringProcess implements HiringProcess {
        private SimpleStage stage = SimpleStage.SCREENING;

        @Override
        public SimpleStage getCurrentStage() {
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

    // TECH STAGE
    public class TechnicalHiringProcess implements HiringProcess {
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

    // COMPLEX

    public class ComplexHiringProcess implements HiringProcess {
        private ComplexStage stage = ComplexStage.SCREENING;

        @Override
        public ComplexStage getCurrentStage() {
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

}
