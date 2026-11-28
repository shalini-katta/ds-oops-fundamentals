public class ConstructorDemo {
    public static void main(String[] args) {
        System.out.println("Creating a student:");
        new Student("Ava", 101);
    }
}

class Person {
    private final String name;

    // A constructor has the same name as its class and no return type.
    Person(String name) {
        this.name = name;
        System.out.println("Person constructor: name = " + name);
    }
}

class Student extends Person {
    private final int studentId;

    Student(String name, int studentId) {
        // Call the parent constructor first to initialize the inherited name.
        super(name);
        this.studentId = studentId;
        System.out.println("Student constructor: id = " + studentId);
    }
}