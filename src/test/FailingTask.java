package test;

import main.Task;

public class FailingTask extends Task {
    public FailingTask(String id, String name){
        super(id, name);
    }

    @Override
    public void execute(){
        throw new RuntimeException("Intentional failure for testing");
    }
}
