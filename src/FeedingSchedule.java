
public class FeedingSchedule {
    private final Object lock = new Object();
    private boolean isMorningTurn = true;

    public void morningShift() {
        synchronized (lock) {
            for (int round = 1; round <= 3; round++) {
                while (!isMorningTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("Morning shift: feeding round " + round);
                isMorningTurn = false;
                lock.notify();
            }
        }
    }

    public void eveningShift() {
        synchronized (lock) {
            for (int round = 1; round <= 3; round++) {
                while (isMorningTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                System.out.println("Evening shift: feeding round " + round);
                isMorningTurn = true;
                lock.notify();
            }
        }
    }
}
