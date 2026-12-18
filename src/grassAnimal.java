// inheritance
public abstract class grassAnimal extends Animal {
    private boolean hasFur;

    public grassAnimal(String name, String type, int age, double weight, boolean hasFur) {
        super(name, type, age, weight);
        this.hasFur = hasFur;
    }

    public boolean hasFur() { return hasFur; }
}
