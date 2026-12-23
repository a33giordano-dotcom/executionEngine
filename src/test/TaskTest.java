package test;
import main.PrintTask;
import main.Status;
import main.Task;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    @Test
    public void testTaskExecution() {
        Task task = new PrintTask("1", "Test Task");

        assertDoesNotThrow(task::execute);
    }

    @Test
    public void testTaskDependencies(){
        Task taskA = new PrintTask("1", "Test Task A");
        Task taskB = new PrintTask("2", "Test Task B");

        taskA.addDependency(taskB);

        assertTrue(taskA.getDependencies().contains(taskB));

    }

    @Test
    public void startsAsPending(){
        Task task = new PrintTask("1", "Test Task");

        assertEquals(Status.PENDING, task.getStatus());
    }

    @Test
    public void testTaskRunChangesStatus(){
        Task task = new PrintTask("1", "Test Task");
        task.start();

        assertEquals(Status.RUNNING, task.getStatus());

    }

    @Test
    public void testTaskCompleteChangesStatus(){
        Task task = new PrintTask("1", "Test Task");
        task.start();
        task.complete();

        assertEquals(Status.COMPLETED, task.getStatus());

    }

    @Test
    public void testCannotCompletePendingTask(){
        Task task = new PrintTask("1", "Test Task");
        assertThrows(IllegalStateException.class, task::complete);
    }

    @Test
    public void testDependenciesStartEmpty(){
        Task task = new PrintTask("1", "Test Task");

        assertEquals(0, task.getDependencies().size());
    }

    @Test
    public void testFailingExecute(){
        Task task = new FailingTask("1", "Failing Task");
        task.run();

        assertEquals(Status.FAILED, task.getStatus());
        assertNotNull(task.getException());
        assertEquals("Intentional failure for testing", task.getErrorMessage());

    }
}