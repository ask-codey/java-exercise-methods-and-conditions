/*
 * Backyard Basketball: the league's scorekeeping methods.
 */
public class BackyardBasketball {

    /*
     * Teams in the backyard basketball league want to know their
     * winning percentage.
     *
     * Each team knows how many games it has won and how many it
     * has lost. Return the percentage of games won, as a whole
     * number (drop anything after the decimal point).
     *
     * calculateWinningPercentage(7, 3)  -> 70
     * calculateWinningPercentage(5, 5)  -> 50
     * calculateWinningPercentage(5, 10) -> 33
     */
    public static int calculateWinningPercentage(int gamesWon, int gamesLost) {
        // Your code here.
        return 0;
    }

    /*
     * Work out how many points a player scored in a game.
     *
     * shotPercentage = the percentage of shots the player made
     * shotsTaken     = the number of shots the player took
     * isThree        = true if every shot was a three-pointer,
     *                  false if every shot was worth two points
     *
     * Return the points as a whole number (drop anything after
     * the decimal point).
     *
     * calculatePointsScored(70, 10, false) -> 14
     * calculatePointsScored(70, 10, true)  -> 21
     * calculatePointsScored(67, 15, false) -> 20
     */
    public static int calculatePointsScored(int shotPercentage, int shotsTaken, boolean isThree) {
        // Your code here.
        return 0;
    }

    /*
     * Work out the fewest shots a player must take to score the
     * points they want.
     *
     * shotPercentage = the percentage of shots the player expects to make
     * desiredScore   = the number of points the player wants to score
     * isThree        = true if the player shoots three-pointers,
     *                  false for two-pointers
     *
     * First work out how many baskets are needed (part of a basket
     * counts as a whole one), then how many shots it takes to make
     * that many baskets (again, round up).
     *
     * calculateShotsRequired(50, 10, false) -> 10
     * calculateShotsRequired(50, 10, true)  -> 8
     * calculateShotsRequired(75, 15, true)  -> 7
     * calculateShotsRequired(80, 18, true)  -> 8
     * calculateShotsRequired(67, 24, false) -> 18
     */
    public static int calculateShotsRequired(int shotPercentage, int desiredScore, boolean isThree) {
        // Your code here.
        return 0;
    }

    /*
     * Keeping score: every basket adds to the team's score.
     *
     * teamScore = the team's score so far
     * isThree   = true for a three-pointer (3 points), false for a
     *             two-pointer (2 points)
     *
     * Java passes teamScore as a copy, so this method can't change
     * the caller's variable. Return the new score instead; the
     * caller stores it: score = addBasket(score, true);
     *
     * addBasket(10, true)  -> 13
     * addBasket(13, false) -> 15
     * addBasket(0, false)  -> 2
     */
    public static int addBasket(int teamScore, boolean isThree) {
        // Your code here.
        return 0;
    }

    /*
     * The scoreboard keeps a team's points for each quarter in an
     * array of four numbers: position 0 is the first quarter and
     * position 3 the fourth.
     *
     * Add a basket's points (3 for a three-pointer, 2 otherwise) to
     * the item at position quarter. The method returns nothing: the
     * caller's array holds the change.
     *
     * int[] quarters = {10, 12, 8, 6};
     * addBasketToQuarter(quarters, 3, true);   // quarters is now {10, 12, 8, 9}
     * addBasketToQuarter(quarters, 0, false);  // quarters is now {12, 12, 8, 9}
     */
    public static void addBasketToQuarter(int[] quarterScores, int quarter, boolean isThree) {
        // Your code here.
    }

    /*
     * The scorekeeper types each final score into the tablet.
     * A score is believable when it's from 0 to 200, 0 and 200
     * included. Return true for a believable score, false otherwise.
     *
     * isValidScore(42)  -> true
     * isValidScore(200) -> true
     * isValidScore(-5)  -> false
     * isValidScore(250) -> false
     */
    public static boolean isValidScore(int score) {
        // Your code here.
        return false;
    }
}
