package javaDSA;

public class Methods {

    // Note: Executable/business logic statements are not allowed directly inside the class body;
    // we use methods to organize and run logic instead.
    int a = 5;
    int b = 8;

    // Instance method (no 'static' keyword): declared inside the class body, so it belongs
    // to an object instance and is called using an object reference (e.g., obj.add(5, 8)).
    int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        Methods obj = new Methods();

        int sum1 = obj.add(5, 8);
        int sum2 = obj.add(20, 15);

        System.out.println(sum1); // Prints 13
        System.out.println(sum2); // Prints 35
    }
}
