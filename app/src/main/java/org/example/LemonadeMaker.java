
package org.example;

import java.util.Scanner;

public class LemonadeMaker {

    public void makePitchers(Scanner scanner, LemonadeStand stand, Recipe recipe) {

        System.out.print("How many pitchers of lemonade do you want to make? ");

        if (!scanner.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            scanner.next();
            return;
        }

        int pitchersToMake = scanner.nextInt();

        if (pitchersToMake <= 0) {
            System.out.println("You must make at least one pitcher.");
            return;
        }

        long lemonsNeeded = (long) pitchersToMake * recipe.getLemonsPerPitcher();

        long sugarNeeded = (long) pitchersToMake * recipe.getSugarPerPitcher();

        if (!stand.hasOrb() && lemonsNeeded > stand.getLemons()) {
            System.out.println("You do not have enough lemons!");
            return;
        }

        if (sugarNeeded > stand.getSugar()) {
            System.out.println(
                    "You do not have enough sugar!");
            return;
        }

        if ((long) stand.getPitchers() + pitchersToMake > Integer.MAX_VALUE) {
            System.out.println("You cannot make that many pitchers!");
            return;
        }

        if (stand.hasOrb()) {
            stand.useIngredients(0, (int) sugarNeeded);
        } else {
            stand.useIngredients((int) lemonsNeeded, (int) sugarNeeded);
        }

        stand.addPitchers(pitchersToMake);

        if (stand.hasOrb()) {
            System.out.println("Fantastic! You used infinite lemon juice, "
                + sugarNeeded + " cups of sugar, and "
                + ((long) pitchersToMake * recipe.getWaterPerPitcher())
                + " cups of water to make " + pitchersToMake + " pitchers.");
        } else {
            System.out.println("Fantastic! You used " + lemonsNeeded + " lemons, "
                + sugarNeeded + " cups of sugar, and "
                + ((long) pitchersToMake * recipe.getWaterPerPitcher())
                + " cups of water to make " + pitchersToMake + " pitchers."); //this formating is way better to read
            }                                                                    // do it like this from now on
    }
}
