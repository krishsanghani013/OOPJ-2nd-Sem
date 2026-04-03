/*Write a Java program to create an abstract class Vehicle with abstract methods
startEngine() and stopEngine(). Create subclasses Car and Motorcycle that extend the
Vehicle class and implement the respective methods to start and stop the engines for
each vehicle type */
class Vehicle {
    Vehicle() {
        System.out.println("Vehicle created.");
    }

    void startEngine() {
        System.out.println("Vehicle engine started.");
    }

    void stopEngine() {
        System.out.println("Vehicle engine stopped.");
    }
}

class Car extends Vehicle {
    Car() {
        super();
    }

    void startEngine() {
        System.out.println("Car engine started.");
    }

    void stopEngine() {
        System.out.println("Car engine stopped.");
    }
}

public class CarDemo {

    public static void main(String[] args) {
        Car car = new Car();
        car.startEngine();
        car.stopEngine();
    }
}