import java.util.ArrayList;

public class Workflow {

    private String id;
    private String name;
    private ArrayList<Task> tasks;

    public Workflow(String id, String name){
        this.id = id;
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task){
        if (task == null){
            throw new IllegalArgumentException("Task cannot be null");
        }
        this.tasks.add(task);
    }

    public void runAll(){
        for (Task task : this.tasks){
            task.run();
        }
    }

    public int getTaskCount(){
        return this.tasks.size();
    }
}
