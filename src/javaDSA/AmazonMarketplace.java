package javaDSA;

/**
 * Business Logic Class (BLC) handling Amazon-side order pricing calculations.
 * Kept separate from the entry point so pricing rules can be tested or reused independently.
 */
public class AmazonMarketplace {

    /**
     * Calculates the total order cost for a given unit price and quantity.
     * Fails fast on negative inputs so invalid test data does not produce misleading totals.
     */
    public double calculateTotal(double unitPrice, int qty) {
        // Guard clause prevents negative pricing or quantities from silently slipping through.
        if (unitPrice < 0 || qty < 0) {
            throw new IllegalArgumentException("unitPrice and qty must not be negative");
        }
        return unitPrice * qty;
    }
}
