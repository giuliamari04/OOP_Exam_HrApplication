package model.stage;
//necessario completare stage per avanzare di Application status
public enum ComplexStage {
    SCREENING, //test tecnico e colloquio telefonico
    TECHNICAL_TEST,// test pratico
    INTERVIEW, //colloquio
    PRACTICAL_TEST, //test progetto
    OFFER; //hired o withdrawn

    public ComplexStage next() {
        int index = this.ordinal();
        ComplexStage[] values = ComplexStage.values();

        if (index + 1 < values.length) {
            return values[index + 1];
        }
        return null; // fine processo
    }

    public boolean isFinal() {
        return this == OFFER;
    }
}

