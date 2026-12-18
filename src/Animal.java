
public abstract class Animal {
    private final String name;
    private final String type;
    private int age;
    private double weight;
    private boolean isFed;
    protected double dailyFeedKg;

    public Animal(String name, String type, int age, double weight) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.weight = weight;
        this.isFed = false;
        this.dailyFeedKg = 5.0;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public boolean isFed() { return isFed; }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be above 0.");
        }
        this.weight = weight;
        System.out.println("Weight updated to " + weight);
    }

    public void feed() {
        isFed = true;
        System.out.println(name + " has been fed.");
    }

    public void feed(double extraKg) {
        isFed = true;
        System.out.println(name + " has been fed with an extra " + extraKg + " kg.");
    }


    public int feedingsPerDay() { return 2; }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Type: " + type + ", Age: " + age + ", Weight: " + weight);
    }


    public abstract void makeSound();
}
