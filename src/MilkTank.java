
public class MilkTank {
    private double litres = 0;

    public synchronized void add(double l) {
        litres += l;
    }

    public double getLitres() { return litres; }
}
