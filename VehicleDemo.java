interface VehicleControl {
    void start();
    void stop();
    void accelerate();
}

class Car implements VehicleControl {
    public void start() {
        System.out.println("Car Started");
    }

    public void stop() {
        System.out.println("Car Stopped");
    }

    public void accelerate() {
        System.out.println("Car Accelerating");
    }
}

class Bike implements VehicleControl {
    public void start() {
        System.out.println("Bike Started");
    }

    public void stop() {
        System.out.println("Bike Stopped");
    }

    public void accelerate() {
        System.out.println("Bike Accelerating");
    }
}

class ElectricScooter implements VehicleControl {
    public void start() {
        System.out.println("Electric Scooter Started");
    }

    public void stop() {
        System.out.println("Electric Scooter Stopped");
    }

    public void accelerate() {
        System.out.println("Electric Scooter Accelerating");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        VehicleControl v;

        v = new Car();
        v.start();
        v.accelerate();
        v.stop();

        System.out.println();

        v = new Bike();
        v.start();
        v.accelerate();
        v.stop();

        System.out.println();

        v = new ElectricScooter();
        v.start();
        v.accelerate();
        v.stop();
    }
}