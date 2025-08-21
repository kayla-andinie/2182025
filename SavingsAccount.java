public class SavingsAccount {

    public double balance;
    public double interestRate = 0.01;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        SavingsAccount account1 = new SavingsAccount();
        account1.name = "Kayla";
        account1.balance = 1000;
        account1.displayCustomer();

        SavingsAccount account2 = new SavingsAccount();
        account2.name = "Nisa";
        account2.balance = 2000;
        account2.displayCustomer();
    }
}