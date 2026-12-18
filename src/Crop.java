public class Crop implements InterFace {
    private String name;
    private int daysToHarvest;

    public Crop(String name, int daysToHarvest) {
        this.name = name;
        this.daysToHarvest = daysToHarvest;
    }

    public String getName() { return name; }
    public int getDaysToHarvest() { return daysToHarvest; }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Days to Harvest: " + daysToHarvest);
    }

    @Override
    public String produce() { return name + " harvest in " + daysToHarvest + " days"; }
}
