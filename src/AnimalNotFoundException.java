
public class AnimalNotFoundException extends Exception {
    private String animalName;

    public AnimalNotFoundException(String message, String animalName) {
        super(message);
        this.animalName = animalName;
    }

    public String getAnimalName() {
        return animalName;
    }
}
