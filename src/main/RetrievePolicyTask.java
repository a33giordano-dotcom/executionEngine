package main;

public class RetrievePolicyTask extends Task {

    public RetrievePolicyTask(String id){
        super(id, "Retrieve Policy Task");
    }

    @Override
    public void execute(){
        //System.out.println("Retrieving Policy");
        throw new RuntimeException("Error occurred while retrieving policy");
    }

    @Override
    public void run(){
        try {
            execute();
            complete();
            throw new RuntimeException("Error occurred while retrieving policy");
        }catch(Exception e){
            fail(e);
        }
    }

}
