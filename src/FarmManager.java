import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FarmManager {
    private List<Animal> animals = new ArrayList<>();
    private List<Worker> workers = new ArrayList<>();
    private List<Crop> crops = new ArrayList<>();
    private Map<String, Integer> typeCounts = new HashMap<>();
    private Set<String> cropNames = new HashSet<>();
    private Address address;

    public FarmManager() {
        address = new Address();   // the contained object is created inside the constructor
    }

    public Address getAddress() { return address; }

    public void addAnimal(Animal a) {
        animals.add(a);
        if (typeCounts.containsKey(a.getType())) {
            typeCounts.put(a.getType(), typeCounts.get(a.getType()) + 1);
        } else {
            typeCounts.put(a.getType(), 1);
        }
    }

    public int animalCount() { return animals.size(); }

    public Map<String, Integer> getTypeCounts() { return typeCounts; }

    public void registerWorker(Worker w) {
        workers.add(w);
    }

    public void addCrop(Crop c) {
        if (cropNames.contains(c.getName().toLowerCase())) {
            System.out.println("Crop already registered: " + c.getName());
        } else {
            cropNames.add(c.getName().toLowerCase());
            crops.add(c);
        }
    }

    public int cropCount() { return cropNames.size(); }

    public void feedAnimal(String name) throws AnimalNotFoundException {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                animal.feed();
                return;
            }
        }
        throw new AnimalNotFoundException("No animal found.", name);
    }

    public void saveToFile(String path) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(path));
        for (Animal a : animals) {
            bw.write(a.getName() + "," + a.getType() + "," + a.getAge() + "," + a.getWeight());
            bw.newLine();
        }
        bw.close();
    }

    public void printFile(String path) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
