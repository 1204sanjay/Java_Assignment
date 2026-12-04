import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int correctPassword = 1234;
        int attempts = 1;

        while (attempts <= 3) {

            System.out.println("Enter Password:");
            int password = sc.nextInt();

            if (password == correctPassword) {
                System.out.println("Login Successful");
                break;
            }
            else {
                System.out.println("Invalid Password");
            }

            attempts++;
        }
    }
}