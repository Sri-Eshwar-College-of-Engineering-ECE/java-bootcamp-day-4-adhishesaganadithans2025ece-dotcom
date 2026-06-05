package student;

public class BankAccount {
	String accountNumber;
    double balance;
    static String bankName = "State Bank";
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount("SB123", 5000);
        
        account.display();
    }
}
