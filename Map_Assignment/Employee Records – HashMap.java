import java.util.HashMap;

class Main {
    public static void main(String args[]) {

        HashMap<Integer, String> employee = new HashMap<>();

        employee.put(101, "Arun");
        employee.put(102, "Kumar");
        employee.put(103, "Ravi");
        employee.put(104, "Ram");
        employee.put(105, "Sanjay");

        // Duplicate key
        employee.put(101, "Vijay");

        System.out.println(employee);
    }
}