import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
            if (task.getStatus() != Status.PENDING){
                throw new IllegalStateException("Task is not in a state where it can be started");
            }
            task.run();
            if (task.getStatus() == Status.FAILED){
                System.out.println("Task " + task.getName() + " failed with error: " + task.getErrorMessage());
                break;
            }
        }
    }

    public int getTaskCount(){
        return this.tasks.size();
    }

    public int getIndegree(Task task){
        return task.getDependencies().size();
    }

    public Map<Task, Integer> buildIndegreeMap(){
        Map<Task, Integer> indegreeMap = new HashMap<>();
        for (Task task : this.tasks){
            indegreeMap.put(task, getIndegree(task));
        }
        return indegreeMap;
    }
}
