import jdk.swing.interop.SwingInterOpUtils;
import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;

public class Farm {
    public static void main(String[] args) {
        String farmName = "Sammy's Farm";
        int cows = 30;
        int sheep = 20;
        final int MAX_ANIMALS = 60;

        int total = totalAnimals(cows, sheep);
        System.out.println(farmName + "has" + total+ "animals");


        if (total < MAX_ANIMALS) {
            System.out.println("under capacity");
        } else if (total == MAX_ANIMALS) {
            System.out.println("At capacity");

        } else {
            System.out.println("over capacity");
        }

        for (int i = 1; i <= cows; i++) {
            System.out.println(" Milking cow" + i);
        }

        System.out.println(feedCost(total, 2.5));
        System.out.println(feedCost(total, 2.5, 20));


    }

    static int totalAnimals(int cows, int sheep) {
        return cows+ sheep;
    }

    static double feedCost( int animals, double pricePerAnimal) {
        return animals * pricePerAnimal;

    }



    static double feedCost(int animals, double pricePerAnimal, double discountPercent) {
        double total = animals * pricePerAnimal;
        return total - (total * discountPercent/100);
    }




}


