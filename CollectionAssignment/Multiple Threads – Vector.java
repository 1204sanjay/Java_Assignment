import java.util.Vector;

class Main {
    public static void main(String args[]) {

        Vector<String> students = new Vector<>();

        students.add("Arun");
        students.add("Kumar");
        students.add("Ravi");
        students.add("Sanjay");
        students.add("Ram");

        System.out.println("Student Records:");

        for(String name : students) {
            System.out.println(name);
        }

        System.out.println("Total Students: " + students.size());
    }
}