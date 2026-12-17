
package org.example;

import java.util.Random;

public class SellingPhase {
    private Random random = new Random();

    public void sellLemonade(LemonadeStand stand, PriceManager priceManager) {

        System.out.println("\nDay " + stand.getDay() + ": Selling Phase");

        // orb curse
        if (stand.hasOrb() && stand.getPitchers() > 0 && random.nextInt(100) < 25) {
            System.out.println("The Orb of Infinite Juice begins to glow...");
            System.out.println("A sinister energy spreads through your lemonade!");
            System.out.println("All of your lemonade has turned into brine!");
            System.out.println("Your pitchers have been ruined! You cannot sell anything today.");

            stand.discardPitchers();

            System.out.println("Let's get a good night's sleep and try again tomorrow!");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

            return;
        }

        System.out.println("\nDay " + stand.getDay() + ": Selling Phase");
        System.out.println("The customers are coming!");

        int customers = random.nextInt(500) + 1;

        int availableCups = stand.getPitchers() * 8;

        int interestedCustomers = (int) Math.round(
                customers * (1 - (priceManager.getPrice()
                        / PriceManager.MAX_LEMONADE_PRICE)));

        int cupsSold;

        if (priceManager.getPrice() == 0) {
            cupsSold = availableCups;
        } else if (priceManager.getPrice() >= PriceManager.MAX_LEMONADE_PRICE) {
            cupsSold = 0;
            System.out.println("Your lemonade is too expensive! No customers wanted to buy it. Try making your price lower...");
        } else {
            cupsSold = Math.min(interestedCustomers, availableCups);
        }

        double earnings = cupsSold * priceManager.getPrice();
        stand.addMoney(earnings);

        System.out.println(customers + " customers visited your stand today!");

        System.out.printf("You sold %d cups of lemonade for $%.2f.%n", cupsSold, earnings);

        int leftoverCups = availableCups - cupsSold;

        if (leftoverCups > 0) {
            int leftoverPitchers = leftoverCups / 8;
            int extraCups = leftoverCups % 8;

            System.out.println("Unfortunately, you did not sell the remaining " + leftoverPitchers + " pitchers + " + extraCups + " cups of lemonade.");
            System.out.println("That lemonade got thrown onto a potted plant. " + "The potted plant died :(");
        }

        stand.discardPitchers();

        System.out.println("Lets get a good night sleep and try again tomorrow!");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}
