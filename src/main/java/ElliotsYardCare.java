/*
 * Elliot's Yard Care: costs, time and prices for mowing jobs.
 */
public class ElliotsYardCare {

    /*
     * Elliot mows lawns. His gas and supplies cost him money for
     * every 1,000 square feet he mows:
     *
     * mowing only           $2.50 per 1,000 sq ft
     * mowing and trimming   $3.00 per 1,000 sq ft
     *
     * A yard's area is its width times its length, in feet.
     * Return Elliot's cost for a job, rounded to the nearest cent.
     *
     * calculateCost(100, 50, false) -> 12.50
     * calculateCost(100, 50, true)  -> 15.00
     * calculateCost(75, 75, true)   -> 16.88
     */
    public static double calculateCost(int width, int length, boolean isTrimming) {
        // Your code here.
        return 0;
    }

    /*
     * Elliot wants to know his profit on a job: what he charged,
     * minus his cost.
     *
     * calculateProfit(100, 50, false, 50) -> 37.50
     * calculateProfit(100, 50, true, 50)  -> 35.00
     * calculateProfit(75, 75, true, 50)   -> 33.12
     * calculateProfit(150, 100, true, 75) -> 30.00
     */
    public static double calculateProfit(int width, int length, boolean isTrimming, int amountCharged) {
        // Your code here.
        return 0;
    }

    /*
     * Mowing takes Elliot 30 minutes per 1,000 sq ft. Mowing and
     * trimming takes 45 minutes per 1,000 sq ft.
     *
     * Return how many hours a job takes, rounded to 2 decimal places.
     *
     * calculateTime(100, 50, false) -> 2.5
     * calculateTime(100, 50, true)  -> 3.75
     * calculateTime(75, 75, true)   -> 4.22
     * calculateTime(100, 80, true)  -> 6.0
     */
    public static double calculateTime(int width, int length, boolean isTrimming) {
        // Your code here.
        return 0;
    }

    /*
     * Elliot describes a yard by its area:
     *
     * under 5,000 sq ft            "small"
     * 5,000 up to 10,000 sq ft     "medium"
     * 10,000 sq ft or more         "large"
     *
     * getYardSize(50, 80)   -> "small"
     * getYardSize(100, 50)  -> "medium"
     * getYardSize(100, 99)  -> "medium"
     * getYardSize(100, 100) -> "large"
     */
    public static String getYardSize(int width, int length) {
        // Your code here.
        return "";
    }

    /*
     * Elliot doesn't charge by the hour. He charges by the job, in
     * steps of $25: $25, $50, $75 and so on. The smallest price is $25.
     *
     * A job's price must cover his cost AND pay him at least $10
     * for every hour the job takes. Add those two together, then
     * round up to the next $25 step.
     *
     * Example: a 100 x 50 yard, mowing only, costs $12.50 and takes
     * 2.5 hours, so he needs at least 12.50 + 25.00 = 37.50. The next
     * $25 step is $50.
     *
     * calculatePrice(100, 50, false) -> 50
     * calculatePrice(100, 50, true)  -> 75
     * calculatePrice(75, 75, true)   -> 75
     * calculatePrice(100, 75, true)  -> 100
     * calculatePrice(10, 10, false)  -> 25
     */
    public static int calculatePrice(int width, int length, boolean isTrimming) {
        // Your code here.
        return 0;
    }
}
