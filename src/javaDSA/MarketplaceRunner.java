package javaDSA;

/**
 * Executable Logic Class (ELC) serving as the entry point to run and compare
 * both marketplace business logic classes.
 */
public class MarketplaceRunner {

    public static void main(String[] args) {
        // Instantiate each Business Logic Class (BLC) separately.
        AmazonMarketplace amazon = new AmazonMarketplace();
        AlibabaMarketplace alibaba = new AlibabaMarketplace();

        // Invoke pricing methods and print results for a quick side-by-side smoke check.
        System.out.println("Amazon: " + amazon.calculateTotal(25.0, 12));   // 300.0
        System.out.println("Alibaba: " + alibaba.multiplyTotal(28.0, 24));  // 672.0
    }
}
