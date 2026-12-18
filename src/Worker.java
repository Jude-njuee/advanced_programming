public class Worker {
    private String name;
    private int workerId;

    public Worker(String name, int workerId) {
        this.name = name;
        this.workerId = workerId;
    }

    public String getName() { return name; }
    public int getWorkerId() { return workerId; }
}
