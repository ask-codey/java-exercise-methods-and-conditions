/*
 * Exercise: Methods and Conditions
 *
 * Your methods live in BackyardBasketball.java, ClairesCookies.java and ElliotsYardCare.java.
 * Use main to try one out while you work: call it and print what it returns. The tests don't run main.
 *
 * Run it with:          java src/main/java/Main.java   (or the Run arrow beside main in IntelliJ)
 * Check your work with: ./mvnw test
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Winning percentage for 7 wins and 3 losses: "
                + BackyardBasketball.calculateWinningPercentage(7, 3));
        System.out.println("A dozen cookies with tax: $" + ClairesCookies.calculateTotal(1));
        System.out.println("A 100 x 50 yard is " + ElliotsYardCare.getYardSize(100, 50));
    }
}
