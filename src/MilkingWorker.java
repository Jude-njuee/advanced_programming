// Way 1 of creating a thread: extend Thread and override run().
public class MilkingWorker extends Thread {
    private MilkTank tank;
    private String workerName;

    public MilkingWorker(MilkTank tank, String workerName) {
        this.tank = tank;
        this.workerName = workerName;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            tank.add(1.0);
        }
        System.out.println(workerName + " finished milking.");
    }
}
