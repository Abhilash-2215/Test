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

    double getBill() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.price;
        }

        if (total > 500)
            total = total * 0.9;

        return total;
    }
}

class Restaurant {
    public static void main(String[] args) {
        MenuItem m1 = new MenuItem("Pizza", 300);
        MenuItem m2 = new MenuItem("Burger", 250);

        Customer c = new Customer("Abhi");

        Order o = new Order();
        o.addItem(m1);
        o.addItem(m2);

        System.out.println("Customer: " + c.name);
        System.out.println("Total Bill: " + o.getBill());
    }
}