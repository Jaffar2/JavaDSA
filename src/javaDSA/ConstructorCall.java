package javaDSA;

/**
 * Demonstrates constructor chaining in Java using this(...).
 *
 * Key takeaways for later revision:
 * 1. this(...) calls another constructor in the SAME class and MUST be the first statement
 *    inside the calling constructor.
 * 2. Because each chained constructor pauses its own print until the target constructor
 *    finishes, execution unwinds bottom-up (2-arg -> 1-arg -> 0-arg).
 * 3. Watch out for infinite recursion: never chain constructors in a loop (e.g., 0-arg -> 1-arg -> 0-arg).
 */
public class ConstructorCall {

    // Step 1: Entry point when calling `new ConstructorCall()`
    ConstructorCall() {
        // Delegates to 1-arg constructor first; nothing below this line runs until this(10) returns
        this(10);
        // Step 6 (last): Runs after 1-arg constructor finishes and returns control here
        System.out.println("0-arg constructor");
    }

    // Step 2: Reached via this(10) from the 0-arg constructor
    ConstructorCall(int a) {
        // Delegates to 2-arg constructor first; pauses here until this(10, 20) completes
        this(10, 20);
        // Step 5: Runs once 2-arg constructor finishes and returns control here
        System.out.println("1-arg constructor");
    }

    // Step 3: Reached via this(10, 20) from the 1-arg constructor
    ConstructorCall(int a, int b) {
        // Step 4 (first output): No further this(...) call here, so this prints first
        System.out.println("2-arg constructor");
    }

    public static void main(String[] args) {
        // Triggers 0-arg -> 1-arg -> 2-arg call chain, then prints 2-arg, 1-arg, 0-arg
        ConstructorCall obj = new ConstructorCall();
    }
}

/*
 * Note: Fails to compile because a statement comes before this(10).
 *
 * ConstructorCall() {
 *     System.out.println("0-arg constructor");
 *     this(10); // Compilation error: call to this must be first statement in constructor
 * }
 */