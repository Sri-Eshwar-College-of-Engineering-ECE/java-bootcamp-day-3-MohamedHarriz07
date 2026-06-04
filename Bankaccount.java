class BankAccount {
    // Instance variables
    int accountNumber;
    double balance;

    // Static variable
    static String bankName = "State Bank";

    // Method to display account details
    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating first account object
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 1001;
        acc1.balance = 25000.00;

        // Creating second account object
        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 1002;
        acc2.balance = 50000.00;

        // Displaying account details
        acc1.display();
        acc2.display();
    }
}