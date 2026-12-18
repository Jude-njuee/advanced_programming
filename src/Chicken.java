public class Chicken extends Animal {
    private int eggsPerDay;

    public Chicken(String name, int age, double weight, int eggsPerDay) {
        super(name, "Chicken", age, weight);
        this.eggsPerDay = eggsPerDay;
        this.dailyFeedKg = 0.12;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Cluck!");
    }

    @Override
    public int feedingsPerDay() { return 4; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Eggs per day: " + eggsPerDay + ", Daily feed: " + dailyFeedKg + " kg");
    }

    public void layEggs() {
        System.out.println(getName() + " laid " + eggsPerDay + " egg(s).");
    }
}
