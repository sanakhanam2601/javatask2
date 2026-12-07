class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    double multiply(double a, double b) {
        return a * b;
    }
}

public class Main3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Two Integers: " + c.add(10, 20));
        System.out.println("Three Integers: " + c.add(10, 20, 30));
        System.out.println("Two Doubles: " + c.add(10.5, 20.5));
        System.out.println("Different Types: " + c.add(10, 5.5));

        System.out.println("Multiplication: " + c.multiply(5, 4));
        System.out.println("Double Multiplication: " + c.multiply(2.5, 4.0));
    }
}