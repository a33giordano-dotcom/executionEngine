package main;

public class PrintTask extends Task {

    public PrintTask(String id, String name) {
        super(id, name);
    }

    @Override
    public void execute() {
        System.out.println("Running: " + getName());
    }
}