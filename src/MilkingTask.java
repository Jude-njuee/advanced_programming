
public class MilkingTask implements Runnable {
    private MilkTank tank;

    public MilkingTask(MilkTank tank) {
        this.tank = tank;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            tank.add(1.0);
        }
        System.out.println("Milking task finished.");
    }
}
