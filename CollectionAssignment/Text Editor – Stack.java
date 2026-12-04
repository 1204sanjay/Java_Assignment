import java.util.Stack;

class Main {
    public static void main(String args[]) {

        Stack<String> operations = new Stack<>();

        operations.push("Typing");
        operations.push("Copy");
        operations.push("Paste");
        operations.push("Delete");
        operations.push("Undo");

        System.out.println("Operations: " + operations);

        System.out.println("Latest Operation: " + operations.peek());

        System.out.println("Removed Operation: " + operations.pop());

        System.out.println("After Pop: " + operations);
    }
}