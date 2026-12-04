import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int a[] = {10, 25, 5, 40, 15};

        int largest = a[0];

        for (int i = 0; i < a.length; i++) {

            if (a[i] > largest) {
                largest = a[i];
            }
        }

        System.out.println("Largest Number: " + largest);
    }
}