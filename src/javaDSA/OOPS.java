package javaDSA;

// Student model for basic OOP practice
class Student {

    private final String name; // Cannot be changed after creation
    private int age;           // Can be updated later

    Student(String name, int age) {
        // Guard against invalid inputs
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
        this.name = name;
        this.age = age;
    }

    // Print student details
    public void printInfo() {
        System.out.println(this.name);
        System.out.println(this.age);
    }
}

public class OOPS {

    public static void main(String[] args) {
        // Create and print sample students
        Student s1 = new Student("Jaf", 34);
        Student s2 = new Student("Ronaldo", 36);

        s1.printInfo();
        s2.printInfo();
    }
}
