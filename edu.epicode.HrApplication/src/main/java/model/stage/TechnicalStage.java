package model.stage;
//necessario completare stage per avanzare di Application status
public enum TechnicalStage{
    SCREENING, //test tecnico e colloquio telefonico
    TECHNICAL_TEST,// test pratico
    INTERVIEW, //colloquio
    OFFER; //hired o withdrawn

    public TechnicalStage next() {
        int index = this.ordinal();
        TechnicalStage[] values = TechnicalStage.values();

        if (index + 1 < values.length) {
            return values[index + 1];
        }
        return null; // fine processo
    }

    public boolean isFinal() {
        return this == OFFER;
    }
}

