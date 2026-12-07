class Vehicle {
    String number;

    Vehicle(String number) {
        this.number = number;
    }
}

class Car extends Vehicle {
    Car(String number) {
        super(number);
    }

    void rent() {
        System.out.println("Car Rent = 1000");
    }
}

class Bike extends Vehicle {
    Bike(String number) {
        super(number);
    }

    void rent() {
        System.out.println("Bike Rent = 500");
    }
}

class Bus extends Vehicle {
    Bus(String number) {
        super(number);
    }

    void rent() {
        System.out.println("Bus Rent = 3000");
    }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Car("AP01");
        Bike b = new Bike("AP02");
        Bus bs = new Bus("AP03");

        System.out.println(c.number);
        c.rent();

        System.out.println(b.number);
        b.rent();

        System.out.println(bs.number);
        bs.rent();
    }
}