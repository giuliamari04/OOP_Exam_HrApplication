package model;
// si modificano a seconda del completamento processStage 
public enum ApplicationStatus {
    APPLIED, //candidatura inviata / candidato inserito
    IN_PROCESS,
    REJECTED, //processo terminato
    OFFER, //ha passato selezione processo, ma candidate deve dare conferma
    HIRED, // assunto
    WITHDRAWN; //ritirato
    
    
}
