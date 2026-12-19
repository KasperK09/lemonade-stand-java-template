
package org.example;

public class LemonadeStand {
    private double money;
    private int lemons;
    private int sugar;
    private int pitchers;
    private int day;
    private boolean hasOrb; //for the traveling orb merchent 
    private boolean hasDefenseSystem; //raccoons
    private int cookies;

    public LemonadeStand() {
        money = 100.00;
        lemons = 0;
        sugar = 0;
        pitchers = 0;
        day = 1;
        hasOrb = false;
        hasDefenseSystem = false;
        cookies = 0;
    }

    public double getMoney() {
        return money;
    }

    public int getLemons() {
        return lemons;
    }

    public int getSugar() {
        return sugar;
    }

    public int getPitchers() {
        return pitchers;
    }

    public int getDay() {
        return day;
    }

    public boolean hasOrb() {
        return hasOrb;
    }

    public void buyOrb() {
        hasOrb = true;
    }

    public boolean hasDefenseSystem() {
        return hasDefenseSystem;
    }

    public void buyDefenseSystem() {
        hasDefenseSystem = true;
    }

    public int getCookies() {
        return cookies;
    }

    public void addCookies(int amount) {
        cookies += amount;
    }

    public void discardCookies() {
        cookies = 0;
    }

    public void addIngredients(int lemons, int sugar) {
        this.lemons += lemons;
        this.sugar += sugar;
    }

    public void spendMoney(double amount) {
        money -= amount;
    }

    public void addMoney(double amount) {
        money += amount;
    }

    public void addPitchers(int amount) {
        pitchers += amount;
    }

    public void useIngredients(int lemons, int sugar) {
        this.lemons -= lemons;
        this.sugar -= sugar;
    }

    public void raccoonsSteal() {
        if (hasDefenseSystem) {
            return;
        }

        int lemonsStolen = (int) Math.round(lemons * 0.5); 
        int sugarStolen = (int) Math.round(sugar * 0.5);

        lemons -= lemonsStolen;
        sugar -= sugarStolen;

    if (lemonsStolen > 0 || sugarStolen > 0) {
        System.out.println("\nA family of raccoons raided your lemonade stand!");
        System.out.println("They stole " + lemonsStolen + " lemons and "
                + sugarStolen + " cups of sugar!");
        }
    }

    public void nextDay() {
        day++;
    }

    public void discardPitchers() {
        pitchers = 0;
    }

    //for testing game
    public void payRent() {
    money -= 15.00;
    }

    public boolean isGameOver() {
        return money < 0;
    }
    


    public void displayStatus(double price, double cookiePrice) {
        System.out.println("\nDay " + day + ": Preparation Phase");
        System.out.println("Let's prepare for the day!");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        if (hasOrb) {
            System.out.println("Lemons: Infinite (Orb of Infinite Juice)");
        } else {
            System.out.println("Lemons: " + lemons);
        }
        System.out.println("Sugar (Cups): " + sugar);
        System.out.println("Water (Cups): Infinity");
        System.out.println("Current Pitchers: " + pitchers);
        System.out.printf("Price per Cup: $%.2f%n", price);
        System.out.printf("Cash: $%.2f%n", money);
        System.out.println("Chocolate Chip Cookies: " + cookies);
        System.out.printf("Cookie Price: $%.2f%n", cookiePrice);
    }
}
