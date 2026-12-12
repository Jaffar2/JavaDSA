package javaDSA;

public class ConstructorDemo {

    // Instance fields: store per-object state (default to 0, null, 0.0 before initialization)
    int eid;
    String ename;
    double esal;

    // Default / no-arg constructor: sets fallback values when no arguments are passed
    ConstructorDemo() {
        eid = 111;
        ename = "James Peter";
        esal = 10000.56;
    }

    // Overloaded parameterized constructor: initializes each object with custom values.
    // 'this.' distinguishes the instance field from the parameter sharing the same name.
    ConstructorDemo(int eid, String ename, double esal) {
        this.eid = eid;
        this.ename = ename;
        this.esal = esal;
    }

    // Instance method to print the current state of this object
    void display() {
        System.out.println("employee id: " + eid);
        System.out.println("employee name: " + ename);
        System.out.println("employee salary: " + esal);
    }

    public static void main(String[] args) {
        ConstructorDemo obj1 = new ConstructorDemo();
        ConstructorDemo obj2 = new ConstructorDemo(202, "Ana Silva", 18500.00);

        obj1.display();
        System.out.println("---");
        obj2.display();
    }
}