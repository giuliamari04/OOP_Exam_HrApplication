# HrApplication - Sistema di Gestione Candidati HR

## Panoramica
Questo è un sistema **console-based** per la gestione dei candidati in ambito **Risorse Umane**, sviluppato in Java.  
Permette al team HR di gestire l'intero processo di selezione, dalla creazione dei candidati e assegnazione dei task, fino alla valutazione delle performance e alla gestione delle risposte alle offerte di lavoro.

Il sistema è modulare, orientato agli oggetti e implementa la gestione dei task, workflow basati sugli stage di selezione e reporting in tempo reale tramite il pattern Observer.

---

## Funzionalità

- **Gestione Candidati**
  - Creazione manuale di nuovi candidati.
  - Importazione di candidati da file JSON.
  - Visualizzazione dettagliata delle informazioni del candidato (task, status, stage corrente).

- **Assegnazione e Valutazione Task**
  - Assegnazione dei task in base al livello professionale e allo stage corrente del candidato.
  - Valutazione dei task e dei CV come `PASSED` o `FAILED`.
  - Avanzamento automatico del candidato allo stage successivo al completamento di tutti i task dello stage corrente.
  - Aggiornamento dello status: `OFFER` o `REJECTED`.

- **Gestione Offerta**
  - Registrazione della risposta del candidato all'offerta:
    - **Accettata** → lo status viene impostato su `HIRED`.
    - **Rifiutata** → lo status viene impostato su `WITHDRAWN`.

- **Reporting**
  - Stampa dei report dei candidati in console.
  - Esportazione dei dati dei candidati in JSON.
  - Il pattern Observer notifica in tempo reale eventuali cambiamenti di stage o status.
  - Multithreading per eseguire operazione I/O per esportare report candidati 

- **Stage e Workflow**
  - Stage diviso a seconda del livello del candidato
    - - `JUNIOR`: `SCREENING`, `INTERVIEW`, `OFFER`.
    - - `MID`: `SCREENING`,` TECHNICAL_TEST`,`INTERVIEW`, `OFFER`.
    - - `SENIOR`: `SCREENING`, `INTERVIEW`,`PRACTICAL_TEST`, `OFFER`.
  - Avanzamento automatico degli stage al completamento dei task posistivamente.
  - Il pattern Observer monitora e segnala i cambiamenti in tempo reale.

---

## Dettagli Tecnici

- **Linguaggio:** Java
- **Gestione Dati:** Import/export JSON (libreria Gson)
- **Design Patterns:**
   - **Observer:** per notificare cambiamenti di status e stage in tempo reale senza legare la logica di business alla UI.
  - **Factory:** per creare task in modo modulare e scalabile tramite `TaskFactory`.

- **Struttura del progetto:**
```sh
build/
documentation/
  └─ uml/          # Diagrammi UML (class + architetturale)
.gradle/
src/main/
├─ java/
│  ├─ exception/   # CandidateNotFoundException, InvalidTaskException, StageNotCompletedException
│  ├─ model/
│  │   ├─ stage/   # ComplexStage, HiringProcess, SimpleStage, TechnicalStage, StageProcess
│  │   ├─ task/    # InterviewTest, LogicTest, ScreeningTest, TechnicalTest, TaskResult
│  │   └─ Candidate, ApplicationStatus, JobLevel, JobPosition, HiringTask
│  ├─ service/
│  │   ├─ observer/ # CandidateObserver, ProcessReportObserver
│  │   ├─ factory/  # TaskFactory, GsonFactory
│  │   ├─ report/   # Export report utilities JSON/CSV
│  │   ├─ strategy/ # TaskEvaluationMenu, TaskMenu
│  │   └─ HiringService, OfferResponseMenu, UploadDataFile
│  └─ util/         # AppLogger, DataUtil, ScannerCandidate, StringUtil, ValidationUtils
├─ test/java/model/  # CandidateTest, DummyTask, DummyProcess
├─ Main.java
└─ README.md


```

## UML Diagrams

**Class Diagram**  
![Class Diagram](UML/ClassDiagram.png)

**Architectural Diagram**  
![Architectural Diagram](UML/ArchitectureDiagram.png)

Il Class Diagram mostra Candidate, HiringTask, HiringProcess, JobLevel, JobPosition, ecc. con relazioni (composizione, ereditarietà, associazioni).

L’Architectural Diagram mostra il flusso principale:

Input candidati → assegnazione task → avanzamento stage → reporting observer → output JSON.

## Usage

1. **Run the Application:**
```bash
cd edu.epicode.HrApplication
gradle clean build
gradle test
gradle run --console=plain #per avere una console pulita senza barre di progressione di gradle

```
## Menu Options:

- 1 → Create a new candidate
- 2 → Import candidates from JSON
- 3 → Show candidate details
- 4 → Assign task to a candidate
- 5 → Evaluate candidate tasks or CV
- 6 → Record candidate response to offer
- 7 → Generate a process report
- 8 → Export candidates to JSON
- 0 → Exit

## Example Workflow:
- Create a candidate or upload json.
- Assign tasks based on stage and job level.
- Evaluate tasks/CVs.
- Automatically progress the candidate.
- Record offer acceptance or withdrawal.

## Notes
- Only candidates not HIRED or WITHDRAWN can be assigned tasks.
- Tasks cannot be reassigned if already assigned.
- Stage progression is enforced: incomplete tasks block advancement.

## Future Enhancements

- Add a GUI interface.
- Replace in-memory ArrayList with database integration.
- Email notifications for status changes of offer request.

Author
Giulia Mariano

