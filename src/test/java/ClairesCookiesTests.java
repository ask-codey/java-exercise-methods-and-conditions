import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks the methods in ClairesCookies.java. Money is compared to the cent: within half a cent of the answer passes.
 */
class ClairesCookiesTests {

    private static final double CENT = 0.005;

    // calculateSubtotal

    @Test
    @DisplayName("calculateSubtotal(1) is 12.95")
    void subtotal_1Dozen_is12_95() {
        assertEquals(12.95, ClairesCookies.calculateSubtotal(1), CENT, "1 dozen at $12.95 is $12.95.");
    }

    @Test
    @DisplayName("calculateSubtotal(2) is 25.90")
    void subtotal_2Dozen_is25_90() {
        assertEquals(25.90, ClairesCookies.calculateSubtotal(2), CENT, "2 dozen at $12.95 is $25.90.");
    }

    @Test
    @DisplayName("calculateSubtotal(5) is 64.75")
    void subtotal_5Dozen_is64_75() {
        assertEquals(64.75, ClairesCookies.calculateSubtotal(5), CENT, "5 dozen at $12.95 is $64.75.");
    }

    // calculateTotal

    @Test
    @DisplayName("calculateTotal(1) is 13.69")
    void total_1Dozen_is13_69() {
        assertEquals(13.69, ClairesCookies.calculateTotal(1), CENT,
                "$12.95 plus 5.75% tax ($0.74, rounded to the cent) is $13.69.");
    }

    @Test
    @DisplayName("calculateTotal(2) is 27.39")
    void total_2Dozen_is27_39() {
        assertEquals(27.39, ClairesCookies.calculateTotal(2), CENT,
                "$25.90 plus 5.75% tax ($1.49, rounded to the cent) is $27.39.");
    }

    @Test
    @DisplayName("calculateTotal(5) is 68.47")
    void total_5Dozen_is68_47() {
        assertEquals(68.47, ClairesCookies.calculateTotal(5), CENT,
                "$64.75 plus 5.75% tax ($3.72, rounded to the cent) is $68.47.");
    }

    // getPricePerDozen

    @Test
    @DisplayName("getPricePerDozen(\"Snickerdoodle\") is 12.95")
    void pricePerDozen_snickerdoodle_is12_95() {
        assertEquals(12.95, ClairesCookies.getPricePerDozen("Snickerdoodle"), CENT);
    }

    @Test
    @DisplayName("getPricePerDozen(\"Chocolate Chip\") is 13.95")
    void pricePerDozen_chocolateChip_is13_95() {
        assertEquals(13.95, ClairesCookies.getPricePerDozen("Chocolate Chip"), CENT);
    }

    @Test
    @DisplayName("getPricePerDozen(\"Frosted Chocolate Chip\") is 15.95")
    void pricePerDozen_frostedChocolateChip_is15_95() {
        assertEquals(15.95, ClairesCookies.getPricePerDozen("Frosted Chocolate Chip"), CENT);
    }

    @Test
    @DisplayName("getPricePerDozen(\"Oatmeal\") is 0: not one of the three")
    void pricePerDozen_otherCookie_is0() {
        assertEquals(0.0, ClairesCookies.getPricePerDozen("Oatmeal"), CENT, "Any other name gives 0.");
    }

    // calculateQuickOrder

    @Test
    @DisplayName("calculateQuickOrder(1, 1, 1) is 45.31")
    void quickOrder_oneOfEach_is45_31() {
        assertEquals(45.31, ClairesCookies.calculateQuickOrder(1, 1, 1), CENT,
                "12.95 + 13.95 + 15.95 is $42.85, plus $2.46 tax.");
    }

    @Test
    @DisplayName("calculateQuickOrder(0, 3, 2) is 77.99")
    void quickOrder_threeChipTwoFrosted_is77_99() {
        assertEquals(77.99, ClairesCookies.calculateQuickOrder(0, 3, 2), CENT,
                "3 x 13.95 + 2 x 15.95 is $73.75, plus $4.24 tax.");
    }

    @Test
    @DisplayName("calculateQuickOrder(3, 1, 0) is 55.84")
    void quickOrder_threeSnickerdoodleOneChip_is55_84() {
        assertEquals(55.84, ClairesCookies.calculateQuickOrder(3, 1, 0), CENT,
                "3 x 12.95 + 13.95 is $52.80, plus $3.04 tax.");
    }

    @Test
    @DisplayName("calculateQuickOrder(2, 0, 2) is 61.12")
    void quickOrder_twoSnickerdoodleTwoFrosted_is61_12() {
        assertEquals(61.12, ClairesCookies.calculateQuickOrder(2, 0, 2), CENT,
                "2 x 12.95 + 2 x 15.95 is $57.80, plus $3.32 tax.");
    }

    // calculateCustomOrder

    @Test
    @DisplayName("calculateCustomOrder(1, true, true) is 16.87")
    void customOrder_1DozenChipsAndFrosting_is16_87() {
        assertEquals(16.87, ClairesCookies.calculateCustomOrder(1, true, true), CENT,
                "12.95 + 1.00 + 2.00 is $15.95 a dozen, plus $0.92 tax.");
    }

    @Test
    @DisplayName("calculateCustomOrder(2, true, false) is 29.50")
    void customOrder_2DozenChips_is29_50() {
        assertEquals(29.50, ClairesCookies.calculateCustomOrder(2, true, false), CENT,
                "2 x $13.95 is $27.90, plus $1.60 tax.");
    }

    @Test
    @DisplayName("calculateCustomOrder(3, false, true) is 47.43")
    void customOrder_3DozenFrosting_is47_43() {
        assertEquals(47.43, ClairesCookies.calculateCustomOrder(3, false, true), CENT,
                "3 x $14.95 is $44.85, plus $2.58 tax.");
    }

    @Test
    @DisplayName("calculateCustomOrder(5, true, false) is 73.76")
    void customOrder_5DozenChips_is73_76() {
        assertEquals(73.76, ClairesCookies.calculateCustomOrder(5, true, false), CENT,
                "5 x $13.95 is $69.75, plus $4.01 tax.");
    }
}
