public abstract class Task {

    private String id;
    private String name;
    private Status status;
    private Exception exception;
    private String errormessage;

    public Task(String id, String name){
        this.id = id;
        this.name = name;
        this.status = Status.PENDING;
        this.exception = null;
        this.errormessage = null;
    }

    public String getName(){
        return this.name;
    }

    public String getId(){
        return this.id;
    }

    public void start(){
        if (this.status != Status.PENDING){
            throw new IllegalStateException("Task is not in a state where it can be started");
        }
        this.status = Status.RUNNING;
    }
    public void complete(){
        if (this.status != Status.RUNNING){
            throw new IllegalStateException("Task is not in a state where it can be completed");
        }
        this.status = Status.COMPLETED;
    }

    public void fail(Exception exception){
        if (this.status != Status.RUNNING){
            throw new IllegalStateException("Task is not in a state where it can be failed");
        }
        this.status = Status.FAILED;
        this.exception = exception;
        this.errormessage = exception.getMessage();
    }

    public Status getStatus(){
        return this.status;
    }

    public String getErrorMessage(){
        return this.errormessage;
    }

    public Exception getException(){
        return this.exception;
    }
    public abstract void execute();

    public abstract void run();
}
