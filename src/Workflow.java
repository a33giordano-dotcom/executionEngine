import java.util.*;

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

    public Queue<Task> buildInitialQueue(Map<Task, Integer> indegreeMap) {
        Queue<Task> queue = new ArrayDeque<>();

        for (Task task : indegreeMap.keySet()) {
            if (indegreeMap.get(task) == 0) {
                queue.add(task);
            }
        }

        return queue;
    }

   public void runTopologicalSort(){
        Map<Task, Integer> indegreeMap = buildIndegreeMap();
        Queue<Task> queue = buildInitialQueue(indegreeMap);
        int processedTasks = 0;

        while(!queue.isEmpty()){
            Task currentTask = queue.poll();
            System.out.println("Executing task: " + currentTask.getName());
            currentTask.run();

            if (currentTask.getStatus() == Status.FAILED){
                System.out.println("Task failed with error: " + currentTask.getErrorMessage());
                break;
            }
            processedTasks++;


            for (Task task : this.tasks){
                if (task.getDependencies().contains(currentTask)){
                    indegreeMap.put(task, indegreeMap.get(task) - 1);
                    if (indegreeMap.get(task) == 0){
                        queue.add(task);
                    }
                }
            }
        }
        if (processedTasks < this.tasks.size()){
            System.out.println("Cycle detected or some tasks could not be executed due to failed dependencies.");
        }
   }
}
