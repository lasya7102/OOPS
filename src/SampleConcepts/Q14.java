package SampleConcepts;

class Bank {
    static double interestRate;
    int accountNumber;
    String holderName;
    double balance;

    static {
        interestRate = 4.5;
    }

    static void updateRate(double newRate) {
        interestRate = newRate;
    }

    Bank(int accNo, String name, double bal) {
        this.accountNumber = accNo;
        this.holderName = name;
        this.balance = bal;
    }

    void showDetails() {
        System.out.println(accountNumber + " " + holderName + " Balance: " + balance + " Interest: " + interestRate + "%");
    }
}
    public class Q14
    {

    public static void main(String[] args) {
        Bank b1 = new Bank(101, "Alice", 5000);
        Bank b2 = new Bank(102, "Bob", 7000);
        b1.showDetails();
        b2.showDetails();
        Bank.updateRate(5.0);
        b1.showDetails();
        b2.showDetails();
    }
}
