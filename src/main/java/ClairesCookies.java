/*
 * Claire's Cookies: prices, tax and orders. Money is a double in
 * this course; every amount of money a method returns is rounded
 * to the nearest cent.
 */
public class ClairesCookies {

    /*
     * Claire's cookies cost $12.95 a dozen.
     *
     * A customer orders a number of dozens. Return the price of the
     * order before tax.
     *
     * calculateSubtotal(1) -> 12.95
     * calculateSubtotal(2) -> 25.90
     * calculateSubtotal(5) -> 64.75
     */
    public static double calculateSubtotal(int dozens) {
        // Your code here.
        return 0;
    }

    /*
     * Claire must charge 5.75% sales tax on every order.
     *
     * Return the price of an order of $12.95-a-dozen cookies AFTER
     * tax is added. Round the tax to the nearest cent before you
     * add it.
     *
     * calculateTotal(1) -> 13.69
     * calculateTotal(2) -> 27.39
     * calculateTotal(5) -> 68.47
     */
    public static double calculateTotal(int dozens) {
        // Your code here.
        return 0;
    }

    /*
     * Claire's three most popular cookies have their own prices:
     *
     * Snickerdoodle            $12.95 a dozen
     * Chocolate Chip           $13.95 a dozen
     * Frosted Chocolate Chip   $15.95 a dozen
     *
     * Return the price of one dozen of the cookie named. Return 0
     * for any other name. (A switch works well here.)
     *
     * getPricePerDozen("Snickerdoodle")          -> 12.95
     * getPricePerDozen("Chocolate Chip")         -> 13.95
     * getPricePerDozen("Frosted Chocolate Chip") -> 15.95
     * getPricePerDozen("Oatmeal")                -> 0.0
     */
    public static double getPricePerDozen(String cookieName) {
        // Your code here.
        return 0;
    }

    /*
     * A quick order is a number of dozens of each popular cookie.
     * Return the price of the order, with tax (5.75%, the tax
     * rounded to the nearest cent).
     *
     * calculateQuickOrder(1, 1, 1) -> 45.31
     * calculateQuickOrder(0, 3, 2) -> 77.99
     * calculateQuickOrder(3, 1, 0) -> 55.84
     * calculateQuickOrder(2, 0, 2) -> 61.12
     */
    public static double calculateQuickOrder(int snickerdoodleDozens, int chocolateChipDozens, int frostedDozens) {
        // Your code here.
        return 0;
    }

    /*
     * Customers can also customize the $12.95-a-dozen cookie:
     *
     * chocolate chips   add $1.00 a dozen
     * frosting          adds $2.00 a dozen
     *
     * Return the price of the order, with tax (5.75%, the tax
     * rounded to the nearest cent).
     *
     * calculateCustomOrder(1, true, true)  -> 16.87
     * calculateCustomOrder(2, true, false) -> 29.50
     * calculateCustomOrder(3, false, true) -> 47.43
     * calculateCustomOrder(5, true, false) -> 73.76
     */
    public static double calculateCustomOrder(int dozens, boolean hasChocolateChips, boolean hasFrosting) {
        // Your code here.
        return 0;
    }

    /*
     * A helper of your own: the tax rule lives in one place, and it's
     * private, so only this class's methods can call it.
     *
     * Add 5.75% tax to the subtotal, rounding the tax to the nearest
     * cent before you add it.
     *
     * addTax(12.95) -> 13.69
     * addTax(25.90) -> 27.39
     */
    private static double addTax(double subtotal) {
        // Your code here.
        return 0;
    }
}
