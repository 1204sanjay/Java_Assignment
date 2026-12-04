class BankAccount {
    String accountHolder = "Sanjay";

    void displayBank() {
        System.out.println("Account Holder: " + accountHolder);
    }
}

class SavingsAccount extends BankAccount {
    int balance = 50000;

    void displaySavings() {
        System.out.println("Savings Balance: " + balance);
    }
}

class PremiumSavingsAccount extends SavingsAccount {
    int interest = 8;

    void displayPremium() {
        System.out.println("Interest Rate: " + interest + "%");
    }
}

class Main {
    public static void main(String args[]) {

        PremiumSavingsAccount p = new PremiumSavingsAccount();

        p.displayBank();
        p.displaySavings();
        p.displayPremium();
    }
}