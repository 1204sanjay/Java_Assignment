import java.util.ArrayList;

class Main {
    public static void main(String args[]) {

        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(85);
        marks.add(95);

        System.out.println("Student Marks: " + marks);

        System.out.println("Index 2 Mark: " + marks.get(2));
    }
}