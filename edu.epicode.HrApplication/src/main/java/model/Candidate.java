package model;

import java.util.ArrayList;
import java.util.List;
import util.ValidationUtils;
import model.stage.*;
import service.observer.CandidateObserver;

public class Candidate {
    private int id;
    private String name;
    private String surname;
    private String email;
    private JobLevel jobLevel;
    private JobPosition position;
    private ApplicationStatus status;

    private HiringProcess process; // processo di selezione

    List<HiringTask> tasks = new ArrayList<>(); // lista tsk
    List<CandidateObserver> observers = new ArrayList<>();
    private static int idCounter = 0;

    // Costruttore vuoto necessario per Gson
    public Candidate() {
        tasks = new ArrayList<>();
    }

    public Candidate(int id, String name, String surname, String email, JobLevel jobLevel, JobPosition position) {
        this.status = ApplicationStatus.APPLIED;
    }

    public Candidate(int id, String name, String surname, String email, JobLevel jobLevel, JobPosition position,
            ApplicationStatus status) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.jobLevel = jobLevel;
        this.position = position;
        this.status = ApplicationStatus.APPLIED;
    }

    // FARE CONTROLLI INPUT E GESTIONI ECCEZIONI

    // GETTERS
    public int getId() {
        return id;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public String getEmail() {
        return email;
    }

    public JobLevel getJobLevel() {
        return jobLevel;
    }

    public JobPosition getPosition() {
        return position;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public List<HiringTask> getTasks() {
        return tasks;
    }

    public HiringProcess getProcess() {
        return process;
    }

    // Stage corrente delegato al processo
    public Enum<?> getCurrentStage() {
        return process.getCurrentStage();
    }
    // _________________________________________

    // SETTERS
    public void setId() {
        idCounter++;
        this.id = idCounter;
    }

    public void setName(String name) {
        ValidationUtils.validateName(name);
        this.name = name;
    }

    public void setSurname(String surname) {
        ValidationUtils.validateSurname(surname);
        this.surname = surname;
    }

    public void setEmail(String email) {
        ValidationUtils.validateEmail(email);
        this.email = email;
    }

    public void setJobLevel(JobLevel jobLevel) {
        ValidationUtils.validateJobLevel(jobLevel);
        this.jobLevel = jobLevel;
    }

    public void setPosition(JobPosition position) {
        ValidationUtils.validateJobPosition(position);
        this.position = position;
    }

    public void setCurrentStatus(ApplicationStatus newStatus) {
        ValidationUtils.validateApplicationStatus(newStatus);
        ApplicationStatus old = this.status;
        this.status = newStatus;
        notifyStatusChange(old, newStatus);
    }

    public void setProcess(HiringProcess Newprocess) {
        HiringProcess oldProcess = this.process;
        this.process = Newprocess;
        notifyStageChange(oldProcess, Newprocess);
    }

    public void addTask(HiringTask task) {
        tasks.add(task);
        this.status = ApplicationStatus.IN_PROCESS;
    }

    /** Verifica se tutti i task dello stage corrente sono completati */
    public boolean allTasksCompletedForCurrentStage() {
        Enum<?> current = getCurrentStage();
        for (HiringTask t : getTasks()) {
            Enum<?> taskStage = t.getStage();
            if (!taskStage.equals(current) && !t.isCompleted()) {
                // task non completatare
                return false;
            }
        }
        return true;
    }

    // AVANZA STAGE
    public void advanceStage() {
        if (!allTasksCompletedForCurrentStage()) {
            throw new IllegalStateException(
                    "You cannot advance: there are tasks not completed in the current stage" + getCurrentStage());
        }
        process.advanceStage();
        if (process.isFinalStage())
            status = ApplicationStatus.HIRED;
    }

    // OBSERVER
    public void addObserver(CandidateObserver observer) {
        observers.add(observer);
    }

    private void notifyStageChange(HiringProcess oldStage, HiringProcess newStage) {
        for (CandidateObserver o : observers)
            o.onStageChange(this, oldStage, newStage);
    }

    private void notifyStatusChange(ApplicationStatus oldStatus, ApplicationStatus newStatus) {
        for (CandidateObserver o : observers)
            o.onStatusChange(this, oldStatus, newStatus);
    }

    // Metodo utile per debug / console
    @Override
    public String toString() {
        return " ID: " + id + "| name:" + name + " " + surname + " - |Position: " + position + " (" + jobLevel + ") \n";
    }
}
