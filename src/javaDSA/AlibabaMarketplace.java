package javaDSA;

/**
 * Business Logic Class (BLC) handling Alibaba-side order pricing calculations.
 * Demonstrates separating distinct vendor/marketplace logic into its own class.
 */
public class AlibabaMarketplace {

    /**
     * Multiplies unit price by quantity to compute the base Alibaba quote.
     * Rejects negative values early to keep downstream calculations reliable.
     */
    public double multiplyTotal(double unitPrice, int qty) {
        // Guard clause ensures both price and quantity are valid non-negative numbers.
        if (unitPrice < 0 || qty < 0) {
            throw new IllegalArgumentException("unitPrice and qty must not be negative");
        }
        return unitPrice * qty;
    }
}