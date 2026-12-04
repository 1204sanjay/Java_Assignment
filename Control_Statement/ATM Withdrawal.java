import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int balance = 10000;

        System.out.println("Enter PIN:");
        int pin = sc.nextInt();

        if (pin == correctPin) {

            System.out.println("Enter withdrawal amount:");
            int amount = sc.nextInt();

            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance: " + balance);
            }
            else {
                System.out.println("Insufficient Balance");
            }

        }
        else {
            System.out.println("Incorrect PIN");
        }
    }
}