public class Sheep extends grassAnimal {
    private double woolKg;

    public Sheep(String name, int age, double weight, double woolKg) {
        super(name, "Sheep", age, weight, true);
        this.woolKg = woolKg;
        this.dailyFeedKg = 4;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Baa!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Wool: " + woolKg + " kg, Daily feed: " + dailyFeedKg + " kg");
    }

    public void shear() {
        System.out.println(getName() + " was sheared: " + woolKg + " kg of wool.");
    }
}
