import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Task task1 = new ValidateClaimTask("1");
        Task task2 = new RetrievePolicyTask("2");

        task1.run();
        task1.start();
        task1.start();
        task2.run();

        System.out.println(task1.getStatus());
        System.out.println(task2.getStatus());

    }
}