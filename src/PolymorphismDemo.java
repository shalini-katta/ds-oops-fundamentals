public class PolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("=== Core Java Polymorphism Demo ===");

        System.out.println("\n1. Compile-time polymorphism: method overloading");
        // Overloading: these calls use greet methods with different parameters.
        Greeter greeter = new Greeter();
        greeter.greet("Java");
        greeter.greet("Colleagues", 2);

        System.out.println("\n2. Runtime polymorphism: method overriding");
        // Overriding: the same call runs a different implementation for each object.
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}

class Greeter {
    void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    void greet(String name, int times) {
        for (int count = 0; count < times; count++) {
            System.out.println("Welcome, " + name + "!");
        }
    }
}

abstract class Animal {
    abstract void makeSound();
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog says: Woof!");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cat says: Meow!");
    }
}