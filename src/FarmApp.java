import java.io.IOException;

public class FarmApp {
    public static void main(String[] args) {
        System.out.println("Welcome to My Farm.");
        Cow cow = new Cow("Bella", 4, 450.0, 18.5);
        Sheep sheep = new Sheep("Woolly", 2, 60.5, 3.2);
        Chicken hen = new Chicken("Clucky", 1, 2.1, 1);

        cow.displayInfo();
        cow.makeSound();
        cow.milk();
        cow.giveBirth();
        sheep.displayInfo();
        sheep.shear();
        hen.displayInfo();
        hen.layEggs();
        System.out.println("Feedings/day -> Cow " + cow.feedingsPerDay()
                + ", Sheep " + sheep.feedingsPerDay() + ", Chicken " + hen.feedingsPerDay());
        System.out.println("Cow hasFur (via Mammal): " + cow.hasFur());

        System.out.println("\nOverloading");
        cow.feed();
        cow.feed(2.5);

        System.out.println("\nOverriding");
        Animal[] animals = { cow, sheep, hen };
        for (Animal a : animals) {
            a.makeSound();
            if (a instanceof Cow) {
                ((Cow) a).milk();
            } else if (a instanceof Sheep) {
                ((Sheep) a).shear();
            } else if (a instanceof Chicken) {
                ((Chicken) a).layEggs();
            }
        }

        System.out.println("\nAbstract class and interface");
        Crop tomato = new Crop("Tomato", 60);
        tomato.displayInfo();
        InterFace[] producers = { cow, tomato };
        for (InterFace p : producers) {
            p.report();                                 // default method
        }

        System.out.println("\nCollections");
        FarmManager manager = new FarmManager();
        manager.addAnimal(cow);
        manager.addAnimal(sheep);
        manager.addAnimal(hen);
        manager.addAnimal(new Sheep("Dolly", 3, 58.0, 2.9));
        manager.registerWorker(new Worker("Sam", 101));
        manager.addCrop(tomato);
        manager.addCrop(new Crop("Tomato", 60));
        manager.addCrop(new Crop("Wheat", 120));
        System.out.println("Farm village: " + manager.getAddress().getVillage());
        System.out.println("Animals stored: " + manager.animalCount());
        System.out.println("Animals per type: " + manager.getTypeCounts());
        System.out.println("Unique crops: " + manager.cropCount());

        System.out.println("\nExceptions");
        try {
            cow.setWeight(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        cow.setWeight(455.5);

        String[] toFeed = { "Woolly", "Daisy" };
        for (String name : toFeed) {
            try {
                manager.feedAnimal(name);
            } catch (AnimalNotFoundException e) {
                System.out.println(e.getMessage() + " Name provided: " + e.getAnimalName());
            } finally {
                System.out.println("Feeding attempt for " + name + " complete.");
            }
        }

        System.out.println("\n File I/O");
        try {
            manager.saveToFile("animals.txt");
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
        System.out.println("animals.txt");
        manager.printFile("animals.txt");
        System.out.println("missing.txt");
        manager.printFile("missing.txt");

        System.out.println("\n Threads");
        MilkTank tank = new MilkTank();
        Thread worker1 = new MilkingWorker(tank, "Worker 1");
        Thread worker2 = new Thread(new MilkingTask(tank));

        FeedingSchedule schedule = new FeedingSchedule();
        Thread morning = new Thread(schedule::morningShift);
        Thread evening = new Thread(schedule::eveningShift);

        worker1.start();
        worker2.start();
        morning.start();
        evening.start();

        try {
            worker1.join();
            worker2.join();
            morning.join();
            evening.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Total milk: " + tank.getLitres() + " (expected 2000.0)");
    }
}
