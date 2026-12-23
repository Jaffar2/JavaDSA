package javaDSA;

/**
 * Encapsulated model representing a person with validated initial state.
 * Demonstrates private fields, constructor guard clauses, and read-only getters.
 */
public class CreateObj {

    // Private fields prevent external callers (or tests) from corrupting state directly.
    private String name;
    private int age;

    /**
     * Public constructor acts as the single entry point for creating valid instances.
     * Fails fast if invariants are violated so invalid objects never enter collections.
     */
    public CreateObj(String name, int age) {
        // Reject null or whitespace-only names before assigning fields.
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        // Guard against impossible negative ages.
        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
        // 'this' disambiguates constructor parameters from instance fields.
        this.name = name;
        this.age = age;
    }

    // Controlled read access; no setters are exposed to keep state predictable.
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        // Smoke check verifying object construction and getter output.
        CreateObj obj1 = new CreateObj("Jaf", 34);
        System.out.println(obj1.getName());
        System.out.println(obj1.getAge());
    }
}
