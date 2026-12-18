// Extends an abstract class
public class Cow extends grassAnimal implements InterFace {
    private double milkPerDay;

    public Cow(String name, int age, double weight, double milkPerDay) {
        super(name, "Cow", age, weight, true);
        this.milkPerDay = milkPerDay;
        this.dailyFeedKg = 15;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Moo!");
    }

    @Override
    public int feedingsPerDay() { return 3; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Milk per day: " + milkPerDay + " L, Daily feed: " + dailyFeedKg + " kg");
    }

    public void milk() {
        System.out.println(getName() + " gave " + milkPerDay + " litres of milk.");
    }

    public void giveBirth() {
        System.out.println(getName() + " gave birth to a calf.");
    }

    @Override
    public String produce() { return milkPerDay + " L of milk"; }
}
