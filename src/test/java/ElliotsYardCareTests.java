import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks the methods in ElliotsYardCare.java. Money and hours are compared to two decimal places.
 */
class ElliotsYardCareTests {

    private static final double CENT = 0.005;

    // calculateCost

    @Test
    @DisplayName("calculateCost(100, 50, false) is 12.50")
    void cost_100By50Mowing_is12_50() {
        assertEquals(12.50, ElliotsYardCare.calculateCost(100, 50, false), CENT,
                "5,000 sq ft is 5 thousands, at $2.50 each: $12.50.");
    }

    @Test
    @DisplayName("calculateCost(100, 50, true) is 15.00")
    void cost_100By50Trimming_is15_00() {
        assertEquals(15.00, ElliotsYardCare.calculateCost(100, 50, true), CENT,
                "5 thousands at $3.00 each: $15.00.");
    }

    @Test
    @DisplayName("calculateCost(75, 75, true) is 16.88")
    void cost_75By75Trimming_is16_88() {
        assertEquals(16.88, ElliotsYardCare.calculateCost(75, 75, true), CENT,
                "5,625 sq ft is 5.625 thousands, at $3.00 each: $16.875, rounded to $16.88.");
    }

    // calculateProfit

    @Test
    @DisplayName("calculateProfit(100, 50, false, 50) is 37.50")
    void profit_100By50MowingFor50_is37_50() {
        assertEquals(37.50, ElliotsYardCare.calculateProfit(100, 50, false, 50), CENT, "$50 minus $12.50.");
    }

    @Test
    @DisplayName("calculateProfit(100, 50, true, 50) is 35.00")
    void profit_100By50TrimmingFor50_is35_00() {
        assertEquals(35.00, ElliotsYardCare.calculateProfit(100, 50, true, 50), CENT, "$50 minus $15.00.");
    }

    @Test
    @DisplayName("calculateProfit(75, 75, true, 50) is 33.12")
    void profit_75By75TrimmingFor50_is33_12() {
        assertEquals(33.12, ElliotsYardCare.calculateProfit(75, 75, true, 50), CENT, "$50 minus $16.88.");
    }

    @Test
    @DisplayName("calculateProfit(150, 100, true, 75) is 30.00")
    void profit_150By100TrimmingFor75_is30_00() {
        assertEquals(30.00, ElliotsYardCare.calculateProfit(150, 100, true, 75), CENT, "$75 minus $45.00.");
    }

    // calculateTime

    @Test
    @DisplayName("calculateTime(100, 50, false) is 2.5")
    void time_100By50Mowing_is2_5() {
        assertEquals(2.5, ElliotsYardCare.calculateTime(100, 50, false), CENT,
                "5 thousands at half an hour each: 2.5 hours.");
    }

    @Test
    @DisplayName("calculateTime(100, 50, true) is 3.75")
    void time_100By50Trimming_is3_75() {
        assertEquals(3.75, ElliotsYardCare.calculateTime(100, 50, true), CENT,
                "5 thousands at 0.75 hours each: 3.75 hours.");
    }

    @Test
    @DisplayName("calculateTime(75, 75, true) is 4.22")
    void time_75By75Trimming_is4_22() {
        assertEquals(4.22, ElliotsYardCare.calculateTime(75, 75, true), CENT,
                "5.625 thousands at 0.75 hours each: 4.21875, rounded to 4.22.");
    }

    @Test
    @DisplayName("calculateTime(100, 80, true) is 6.0")
    void time_100By80Trimming_is6() {
        assertEquals(6.0, ElliotsYardCare.calculateTime(100, 80, true), CENT,
                "8 thousands at 0.75 hours each: 6 hours.");
    }

    // getYardSize

    @Test
    @DisplayName("getYardSize(50, 80) is small: 4,000 sq ft")
    void yardSize_4000_isSmall() {
        assertEquals("small", ElliotsYardCare.getYardSize(50, 80));
    }

    @Test
    @DisplayName("getYardSize(100, 50) is medium: exactly 5,000 sq ft")
    void yardSize_5000_isMedium() {
        assertEquals("medium", ElliotsYardCare.getYardSize(100, 50));
    }

    @Test
    @DisplayName("getYardSize(100, 99) is medium: 9,900 sq ft")
    void yardSize_9900_isMedium() {
        assertEquals("medium", ElliotsYardCare.getYardSize(100, 99));
    }

    @Test
    @DisplayName("getYardSize(100, 100) is large: exactly 10,000 sq ft")
    void yardSize_10000_isLarge() {
        assertEquals("large", ElliotsYardCare.getYardSize(100, 100));
    }

    // calculatePrice

    @Test
    @DisplayName("calculatePrice(100, 50, false) is 50")
    void price_100By50Mowing_is50() {
        assertEquals(50, ElliotsYardCare.calculatePrice(100, 50, false),
                "$12.50 cost + 2.5 hours x $10 = $37.50, and the next $25 step is $50.");
    }

    @Test
    @DisplayName("calculatePrice(100, 50, true) is 75")
    void price_100By50Trimming_is75() {
        assertEquals(75, ElliotsYardCare.calculatePrice(100, 50, true),
                "$15.00 cost + 3.75 hours x $10 = $52.50, and the next $25 step is $75.");
    }

    @Test
    @DisplayName("calculatePrice(75, 75, true) is 75")
    void price_75By75Trimming_is75() {
        assertEquals(75, ElliotsYardCare.calculatePrice(75, 75, true),
                "$16.88 cost + 4.22 hours x $10 = $59.08, and the next $25 step is $75.");
    }

    @Test
    @DisplayName("calculatePrice(100, 75, true) is 100")
    void price_100By75Trimming_is100() {
        assertEquals(100, ElliotsYardCare.calculatePrice(100, 75, true),
                "$22.50 cost + 5.63 hours x $10 = $78.80, and the next $25 step is $100.");
    }

    @Test
    @DisplayName("calculatePrice(10, 10, false) is 25: the smallest price")
    void price_tinyYard_is25() {
        assertEquals(25, ElliotsYardCare.calculatePrice(10, 10, false),
                "A 100 sq ft yard needs only $0.75, but the smallest price is $25.");
    }
}
