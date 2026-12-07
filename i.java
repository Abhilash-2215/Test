abstract class Insurance {
    private String name;

    Insurance(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract double calculatePremium();
}

class CarInsurance extends Insurance {
    CarInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 5000;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 2000;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String name) {
        super(name);
    }

    double calculatePremium() {
        return 3000;
    }
}

public class Main {
    public static void main(String[] args) {

        Insurance[] insurances = {
            new CarInsurance("Car Policy"),
            new BikeInsurance("Bike Policy"),
            new HealthInsurance("Health Policy")
        };

        for (Insurance i : insurances) {
            System.out.println(i.getName() +
                    " Premium: " + i.calculatePremium());
        }
    }
}