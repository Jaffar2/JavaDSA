package javaDSA;

/**
 * Demonstrates a non-static nested (inner) class in Java.
 * Matches the javaDSA package layout used for daily OOP and DSA drills.
 */
class Outer {

    // Enclosing instance state; accessible directly from non-static inner classes.
    int x = 10;

    /**
     * Non-static member class bound to a specific Outer instance.
     * Holds an implicit reference to the enclosing Outer object that created it.
     */
    class Inner {

        int y = 20;

        // Reads both Outer's field (x) and Inner's own field (y) without a reference parameter.
        public void innerDisplay() {
            System.out.println(x + " " + y);
        }
    }

    // Encapsulates Inner instantiation so callers outside Outer stay decoupled from it.
    public void outerDisplay() {
        Inner i = new Inner();
        i.innerDisplay();
    }
}

/**
 * Entry point running a minimal smoke check for Outer and its Inner class.
 */
public class NestedInner {

    public static void main(String[] args) {
        // Create the enclosing instance first, then trigger the behavior that uses Inner.
        Outer o = new Outer();
        o.outerDisplay();
    }
}
