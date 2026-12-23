import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Workflow workflow = new Workflow("1", "Test Workflow");

        Task taskA = new PrintTask("A", "Task A");
        Task taskB = new PrintTask("B", "Task B");
        Task taskC = new PrintTask("C", "Task C");
        Task taskD = new PrintTask("D", "Task D");

        taskB.addDependency(taskA);
        taskC.addDependency(taskD);
        taskD.addDependency(taskC);

        workflow.addTask(taskA);
        workflow.addTask(taskB);
        workflow.addTask(taskC);
        workflow.addTask(taskD);

        workflow.runTopologicalSort();
    }
}