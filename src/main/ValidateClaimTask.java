package main;

public class ValidateClaimTask extends Task {

    public ValidateClaimTask(String id){

        super(id, "Validate Claim");
    }

    @Override
    public void execute(){
        System.out.println("Validating Claim");
    }

    @Override
    public void run(){
        try {
            execute();
            complete();
        }catch(Exception e){
            fail(e);
        }
    }

}
