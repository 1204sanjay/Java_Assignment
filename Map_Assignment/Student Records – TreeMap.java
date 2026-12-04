import java.util.TreeMap;

class Main {
    public static void main(String args[]) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(105, "Sanjay");
        students.put(103, "Ravi");
        students.put(101, "Arun");
        students.put(104, "Ram");
        students.put(102, "Kumar");

        System.out.println(students);
    }
}