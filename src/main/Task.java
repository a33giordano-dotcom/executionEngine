package main;

import java.util.ArrayList;
import java.util.List;

public abstract class Task {

    private String id;
    private String name;
    private Status status;
    private Exception exception;
    private String errormessage;
    private List<Task> dependencies;


    public Task(String id, String name){
        this.id = id;
        this.name = name;
        this.status = Status.PENDING;
        this.exception = null;
        this.errormessage = null;
        this.dependencies = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public String getId(){
        return this.id;
    }

    public void start(){
        if (this.status != Status.PENDING){
            throw new IllegalStateException("Task is not in a state where it can be started");
        }
        this.status = Status.RUNNING;
    }
    public void complete(){
        if (this.status != Status.RUNNING){
            throw new IllegalStateException("Task is not in a state where it can be completed");
        }
        this.status = Status.COMPLETED;
    }

    public void fail(Exception exception){
        if (this.status != Status.RUNNING){
            throw new IllegalStateException("Task is not in a state where it can be failed");
        }
        this.status = Status.FAILED;
        this.exception = exception;
        this.errormessage = exception.getMessage();
    }

    public Status getStatus(){
        return this.status;
    }

    public String getErrorMessage(){
        return this.errormessage;
    }

    public Exception getException(){
        return this.exception;
    }

    public void addDependency(Task dependency){
        if (dependency == null){
            throw new IllegalArgumentException("Dependency cannot be null");
        }
        if (dependency == this){
            throw new IllegalArgumentException("A task cannot depend on itself");
        }

        if (this.dependencies.contains(dependency)){
            throw new IllegalArgumentException("Dependency has already been added");
        }
        this.dependencies.add(dependency);
    }

    public List<Task> getDependencies(){
        return List.copyOf(this.dependencies);

    }

    public boolean canExecute(){
        for (Task dep : this.dependencies){
            if (dep.getStatus() != Status.COMPLETED){
                return false;
            }
        }
        return true;
    }

    public abstract void execute();

    public void run(){
        if (!canExecute()){
            throw new IllegalStateException("Task cannot be executed because not all dependencies have been completed");
        }
        start();

        try {
            execute();
            complete();
        } catch (RuntimeException e){
            fail(e);
        }
    }
}
