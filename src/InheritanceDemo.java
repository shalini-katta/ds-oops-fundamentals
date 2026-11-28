public class InheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.drive();
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle starts.");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car drives.");
    }
}