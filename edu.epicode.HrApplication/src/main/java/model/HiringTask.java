package model;

import model.stage.ComplexStage;
import model.task.TaskResult;

public abstract class HiringTask {
    protected String name;
    protected ComplexStage stage;
    protected boolean completed;
    protected TaskResult result;

    public HiringTask(String name, ComplexStage stage) {
        this.name = name;
        this.stage = stage;
        this.completed = false;
        this.result = null;
    }

    public void complete() {
        this.completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public ComplexStage getStage() {
        return stage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void evaluate(TaskResult result) {
        this.result = result;
        this.completed = true; // completata sempre amche se passata o fallita
    }

    public boolean isPassed() {
        return completed && result == TaskResult.PASSED;
    }

    public String getResult() {
        return String.valueOf(result);
    }

    @Override
    public String toString() {
        return name +
                " | Stage: " + stage +
                " | Completed: " + completed +
                " | Result: " + result;
    }

}
