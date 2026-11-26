import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the methods in BackyardBasketball.java. Each test's name says the values it uses and the answer it expects.
 */
class BackyardBasketballTests {

    // calculateWinningPercentage

    @Test
    @DisplayName("calculateWinningPercentage(7, 3) is 70")
    void winningPercentage_7Wins3Losses_is70() {
        assertEquals(70, BackyardBasketball.calculateWinningPercentage(7, 3),
                "A team with 7 wins and 3 losses has won 70% of its games.");
    }

    @Test
    @DisplayName("calculateWinningPercentage(5, 5) is 50")
    void winningPercentage_5Wins5Losses_is50() {
        assertEquals(50, BackyardBasketball.calculateWinningPercentage(5, 5),
                "A team with 5 wins and 5 losses has won 50% of its games.");
    }

    @Test
    @DisplayName("calculateWinningPercentage(5, 10) is 33: the decimals are dropped")
    void winningPercentage_5Wins10Losses_is33() {
        assertEquals(33, BackyardBasketball.calculateWinningPercentage(5, 10),
                "A team with 5 wins and 10 losses has won 33% of its games (33.33..., decimals dropped).");
    }

    // calculatePointsScored

    @Test
    @DisplayName("calculatePointsScored(70, 10, false) is 14")
    void pointsScored_70Percent10Twos_is14() {
        assertEquals(14, BackyardBasketball.calculatePointsScored(70, 10, false),
                "70% of 10 two-point shots is 7 baskets, 14 points.");
    }

    @Test
    @DisplayName("calculatePointsScored(70, 10, true) is 21")
    void pointsScored_70Percent10Threes_is21() {
        assertEquals(21, BackyardBasketball.calculatePointsScored(70, 10, true),
                "70% of 10 three-point shots is 7 baskets, 21 points.");
    }

    @Test
    @DisplayName("calculatePointsScored(67, 15, false) is 20")
    void pointsScored_67Percent15Twos_is20() {
        assertEquals(20, BackyardBasketball.calculatePointsScored(67, 15, false),
                "67% of 15 two-point shots is 10.05 baskets, 20.1 points, 20 as a whole number.");
    }

    // calculateShotsRequired

    @Test
    @DisplayName("calculateShotsRequired(50, 10, false) is 10")
    void shotsRequired_50Percent10PointsTwos_is10() {
        assertEquals(10, BackyardBasketball.calculateShotsRequired(50, 10, false),
                "10 points takes 5 two-point baskets, and at 50% that's 10 shots.");
    }

    @Test
    @DisplayName("calculateShotsRequired(50, 10, true) is 8")
    void shotsRequired_50Percent10PointsThrees_is8() {
        assertEquals(8, BackyardBasketball.calculateShotsRequired(50, 10, true),
                "10 points takes 4 three-point baskets (3.33, rounded up), and at 50% that's 8 shots.");
    }

    @Test
    @DisplayName("calculateShotsRequired(75, 15, true) is 7")
    void shotsRequired_75Percent15PointsThrees_is7() {
        assertEquals(7, BackyardBasketball.calculateShotsRequired(75, 15, true),
                "15 points takes 5 three-point baskets, and at 75% that's 6.67 shots, rounded up to 7.");
    }

    @Test
    @DisplayName("calculateShotsRequired(80, 18, true) is 8")
    void shotsRequired_80Percent18PointsThrees_is8() {
        assertEquals(8, BackyardBasketball.calculateShotsRequired(80, 18, true),
                "18 points takes 6 three-point baskets, and at 80% that's 7.5 shots, rounded up to 8.");
    }

    @Test
    @DisplayName("calculateShotsRequired(67, 24, false) is 18")
    void shotsRequired_67Percent24PointsTwos_is18() {
        assertEquals(18, BackyardBasketball.calculateShotsRequired(67, 24, false),
                "24 points takes 12 two-point baskets, and at 67% that's 17.9 shots, rounded up to 18.");
    }

    // addBasket

    @Test
    @DisplayName("addBasket(10, true) returns 13")
    void addBasket_10PlusThree_is13() {
        assertEquals(13, BackyardBasketball.addBasket(10, true), "A three-pointer adds 3 points to 10.");
    }

    @Test
    @DisplayName("addBasket(13, false) returns 15")
    void addBasket_13PlusTwo_is15() {
        assertEquals(15, BackyardBasketball.addBasket(13, false), "A two-pointer adds 2 points to 13.");
    }

    @Test
    @DisplayName("addBasket(0, false) returns 2")
    void addBasket_0PlusTwo_is2() {
        assertEquals(2, BackyardBasketball.addBasket(0, false), "A two-pointer adds 2 points to 0.");
    }

    // addBasketToQuarter

    @Test
    @DisplayName("addBasketToQuarter({10, 12, 8, 6}, 3, true) makes the array {10, 12, 8, 9}")
    void addBasketToQuarter_threeInFourthQuarter_changesTheArray() {
        int[] quarters = {10, 12, 8, 6};
        BackyardBasketball.addBasketToQuarter(quarters, 3, true);
        assertArrayEquals(new int[] {10, 12, 8, 9}, quarters,
                "A three-pointer at position 3 adds 3 to the fourth quarter's 6, and nothing else changes.");
    }

    @Test
    @DisplayName("addBasketToQuarter({10, 12, 8, 9}, 0, false) makes the array {12, 12, 8, 9}")
    void addBasketToQuarter_twoInFirstQuarter_changesTheArray() {
        int[] quarters = {10, 12, 8, 9};
        BackyardBasketball.addBasketToQuarter(quarters, 0, false);
        assertArrayEquals(new int[] {12, 12, 8, 9}, quarters,
                "A two-pointer at position 0 adds 2 to the first quarter's 10, and nothing else changes.");
    }

    @Test
    @DisplayName("two baskets at position 1 of {0, 0, 0, 0}, a three and a two, make {0, 5, 0, 0}")
    void addBasketToQuarter_twoBasketsInSecondQuarter_addUp() {
        int[] quarters = {0, 0, 0, 0};
        BackyardBasketball.addBasketToQuarter(quarters, 1, true);
        BackyardBasketball.addBasketToQuarter(quarters, 1, false);
        assertArrayEquals(new int[] {0, 5, 0, 0}, quarters,
                "A three-pointer and a two-pointer at position 1 make 5 points in the second quarter.");
    }

    // isValidScore

    @Test
    @DisplayName("isValidScore(42) is true")
    void isValidScore_42_isTrue() {
        assertTrue(BackyardBasketball.isValidScore(42), "42 is from 0 to 200, so it's believable.");
    }

    @Test
    @DisplayName("isValidScore(0) and isValidScore(200) are true: the ends count")
    void isValidScore_bothEnds_areTrue() {
        assertTrue(BackyardBasketball.isValidScore(0), "0 is included: a team can score nothing.");
        assertTrue(BackyardBasketball.isValidScore(200), "200 is included.");
    }

    @Test
    @DisplayName("isValidScore(-5) is false")
    void isValidScore_negative_isFalse() {
        assertFalse(BackyardBasketball.isValidScore(-5), "A score can't be below 0.");
    }

    @Test
    @DisplayName("isValidScore(250) is false")
    void isValidScore_over200_isFalse() {
        assertFalse(BackyardBasketball.isValidScore(250), "250 is above 200.");
    }
}
