package test;
import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WorkflowTest {

    @Test
    public void testWorkflowExecution(){
        Workflow workflow = new Workflow("Test1", "Test Workflow");
        Task taskA = new PrintTask("A", "Task A");
        Task taskB = new PrintTask("B", "Task B");

        taskA.addDependency(taskB);
        workflow.addTask(taskA);
        workflow.addTask(taskB);

        workflow.runTopologicalSort();

        assertEquals(WorkflowStatus.COMPLETED, workflow.getWorkflowStatus());
    }
}
