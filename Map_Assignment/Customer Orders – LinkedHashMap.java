import java.util.LinkedHashMap;

class Main {
    public static void main(String args[]) {

        LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        orders.put(1, "Mobile");
        orders.put(2, "Laptop");
        orders.put(3, "Keyboard");
        orders.put(4, "Mouse");
        orders.put(5, "Headphones");

        // Duplicate key
        orders.put(2, "Smart Watch");

        System.out.println(orders);
    }
}