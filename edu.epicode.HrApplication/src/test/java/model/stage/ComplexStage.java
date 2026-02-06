package model.stage;

public enum ComplexStage {
    SCREENING,
    TECHNICAL_TEST,
    INTERVIEW,
    PRACTICAL_TEST,
    OFFER;

    public ComplexStage next() {
        int index = this.ordinal();
        ComplexStage[] values = ComplexStage.values();

        if (index + 1 < values.length) {
            return values[index + 1];
        }
        return this; // rimane allo stesso stage se finale
    }

    public boolean isFinal() {
        return this == OFFER;
    }
}
