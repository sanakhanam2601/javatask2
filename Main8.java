abstract class Insurance {
    String name;
    double amount;

    Insurance(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    abstract double calculatePremium();

    void display() {
        System.out.println("Insurance: " + name);
        System.out.println("Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    CarInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.10;
    }
}

class BikeInsurance extends Insurance {

    BikeInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.05;
    }
}

class HealthInsurance extends Insurance {

    HealthInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.08;
    }
}

public class Main8 {
    public static void main(String[] args) {

        Insurance i;

        i = new CarInsurance("Car Insurance", 500000);
        i.display();

        System.out.println();

        i = new BikeInsurance("Bike Insurance", 100000);
        i.display();

        System.out.println();

        i = new HealthInsurance("Health Insurance", 300000);
        i.display();
    }
}