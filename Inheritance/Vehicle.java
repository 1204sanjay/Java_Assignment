class Vehicle {
    void start() {
        System.out.println("Vehicle Started");
    }

    void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car extends Vehicle {
    void displayType() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {
    void displayType() {
        System.out.println("This is a Bike");
    }
}

class Main {
    public static void main(String args[]) {

        Car c = new Car();
        c.start();
        c.displayType();
        c.stop();

        System.out.println();

        Bike b = new Bike();
        b.start();
        b.displayType();
        b.stop();
    }
}