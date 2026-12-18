
class Account {
    String accNo;
    String name;
    double balance;

  
    public Account(String accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public void display() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Holder Name: " + name);
        System.out.println("Balance: " + balance);
    }
}


class SavingsAccount extends Account {
    double interestRate;

    public SavingsAccount(String accNo, String name, double balance, double interestRate) {
        super(accNo, name, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void display() {
        System.out.println("--- Savings Account Details ---");
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
class CurrentAccount extends Account {
    double overdraftLimit;

    public CurrentAccount(String accNo, String name, double balance, double overdraftLimit) {
        super(accNo, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void display() {
        System.out.println("\n--- Current Account Details ---");
        super.display();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}


public class BankDemo {
    public static void main(String[] args) {
      
        SavingsAccount savings = new SavingsAccount("SA101", "Alice Smith", 5000.0, 4.5);
        CurrentAccount current = new CurrentAccount("CA202", "Bob Jones", 15000.0, 10000.0);

  
        savings.display();
        current.display();
    }
}
