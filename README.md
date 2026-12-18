# Lemonade Stand (Java)

You can find the instructions for this portfolio [here](https://morethanequations.com/Computer-Science/Portfolio-Projects/Lemonade-Stand/Core-Game-Loop). Create a new repository on GitHub to house your code. Be sure to make the repository public so that I can view and grade it.

We will use [Gradle](https://gradle.org/) to automate common development tasks.

## Building the App

You can build the app using:

```bash
./gradlew build
```

## Testing the App

You can run the automated suite of tests using:

```bash
./gradlew test
```

## Running the App

You can run the app using:

```bash
./gradlew run --quiet --console=plain
```

The two flags passed to the `run` command hide the noisy output from Gradle. You can see the details from Gradle by omitting those flags.

------------------------------------------------------------------------------------------------------------------------

-This is what I added for Portfolio 3-

✨The Orb of Infinite Juice✨

A traveling merchant comes bearing a yellow crystal in the shape of a lemon. It radiates a cursed energy...

At the start of day 10, the player is visited by a merchant who wants to sell them the "Orb of Infinite Juice". The orb has a low price of $1, but the merchant warns the player that the orb might carry a sinister curse.
If a player does not purchase the orb, they never see the merchant again.
If a player purchases the orb of infinite juice, they have "infinite" lemon juice without needing to purchase lemons anymore (similar to how they have infinite water).
At the start of each selling phase, there is a 25% chance that all of the pitchers of lemonade that the player currently has turn into brine. This means that all of their lemonade is ruined and they effectively have zero pitchers of lemonade available to sell. This is the curse of the lemon orb...
There is currently no way to get rid of the orb once it is purchased.

------------------------------------------------------------------------------------------------------------------------

Attack of the Raccoons

A family of raccoons has moved into your neighborhood, and they are looking for an easy meal. And it just so happens that your lemonade stand is full of tasty lemons and sugar!

At the start of each day, a family of raccoons steals half of your remaining lemons and sugar. Round the values appropriately so that you don't have too many decimal places in your stock of supplies.
If you don't have any lemons or sugar in your stand, the raccoons cannot steal anything and nothing changes.
Add an option to the menu to purchase a raccoon defense system. You can decide what the price of the system is.
A player should not be able to purchase the raccoon defense system if they do not have enough money.
A player can only purchase the raccoon defense system one time.
If a player has purchased the raccoon defense system, raccoons can no longer steal from their stand.

No raccoons were harmed in the making of these features. We love our little trash pandas 🐼❤️

------------------------------------------------------------------------------------------------------------------------

Chocolate Chip Cookies

You have decided to stock cookies at your lemonade stand so that customers can enjoy a tasty cookie with their drink!

In the first part of each day, players can purchase chocolate chip cookies - just like they do with lemons and sugar.
You can decide the purchase price of the cookies.
The price of the cookies should remains constant - it does not fluctuate day by day.
In the first part of each day, players can set the price that they want to sell chocolate chip cookies at - just like they do with cups of lemonade
In the second part of the day (selling phase), customers should buy cookies in addition to lemonade. You get to decide how many cookies are sold!
Any cookies that are leftover at the end of the day get eaten by your family. You don't get to carry over cookies to the next day!