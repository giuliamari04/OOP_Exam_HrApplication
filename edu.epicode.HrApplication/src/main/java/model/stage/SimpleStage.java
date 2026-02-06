package model.stage;
//necessario completare stage per avanzare di Application status
public enum SimpleStage {
    SCREENING, //test tecnico e colloquio telefonico
    INTERVIEW, //colloquio
    OFFER; //hired o withdrawn

    public SimpleStage next() {
        int index = this.ordinal();
        SimpleStage[] values = SimpleStage.values();

        if (index + 1 < values.length) {
            return values[index + 1];
        }
        return null; // fine processo
    }

    public boolean isFinal() {
        return this == OFFER;
    }
    
}

