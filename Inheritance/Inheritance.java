class Employee {
    String name;
    int salary;

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    void display() {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Tester extends Employee {
    String testingTool;

    void display() {
        displayEmployee();
        System.out.println("Testing Tool: " + testingTool);
    }
}

class Main {
    public static void main(String args[]) {

        Developer d = new Developer();
        d.name = "Sanjay";
        d.salary = 30000;
        d.programmingLanguage = "Java";

        Tester t = new Tester();
        t.name = "Arun";
        t.salary = 25000;
        t.testingTool = "Selenium";

        d.display();
        System.out.println();

        t.display();
    }
}