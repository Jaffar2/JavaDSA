package javaDSA;

public class LogicalOperators {

    public static void main(String[] args) {

        // Java logical operators : && AND ,  || OR , ! NOT

        int p = 15;
        int q = 10;
        int r = 5;

        // ex && operator
        System.out.println((p > q) && (p > r));
        System.out.println((p > q) && (p < r));

        // ex || operator

        System.out.println((r < q) || (p < q));
        System.out.println((p > q) || (q > r));
        System.out.println((p < q) || (q < r));

        // ex ! operator

        System.out.println(!(p == q));
        System.out.println(!(p > q));

    }
}
