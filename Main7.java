import java.util.ArrayList;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Order {
    ArrayList<MenuItem> items = new ArrayList<>();

    void addItem(MenuItem item) {
        items.add(item);
    }

    void calculateBill() {
        double total = 0;

        for (MenuItem item : items) {
            total = total + item.price;
        }

        if (total >= 500) {
            total = total - (total * 0.10);
            System.out.println("10% Discount Applied");
        }

        System.out.println("Total Bill: " + total);
    }
}

class Restaurant {
    void placeOrder(Customer c, Order o) {
        System.out.println("Customer: " + c.name);
        System.out.println("Order Placed Successfully");
        o.calculateBill();
    }
}

public class Main7 {
    public static void main(String[] args) {

        Customer c = new Customer("Sana");

        MenuItem m1 = new MenuItem("Pizza", 300);
        MenuItem m2 = new MenuItem("Burger", 250);

        Order o = new Order();

        o.addItem(m1);
        o.addItem(m2);

        Restaurant r = new Restaurant();

        r.placeOrder(c, o);
    }
}