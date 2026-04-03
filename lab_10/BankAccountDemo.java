/*Write a Java program to create an abstract class BankAccount with abstract methods
deposit() and withdraw(). Create subclasses: SavingsAccount and CurrentAccount that
extend the BankAccount class and implement the respective methods to handle
deposits and withdrawals for each account type. */

abstract class BankAccount {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    abstract void deposit(int amount);

    abstract void withdraw(int amount);
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " New Balance: " + balance);
    }

    void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew " + amount + "New Balance: " + balance);
        } else {
            System.out.println("GET LOST!!!");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(double balance) {
        super(balance);
    }

    void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " New Balance: " + balance);
    }

    void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew " + amount + "New Balance: " + balance);
        } else {
            System.out.println("GET LOST!!!");
        }
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1000);
        savingsAccount.deposit(500);
        savingsAccount.withdraw(200);
        savingsAccount.withdraw(1500);
        
        CurrentAccount currentAccount = new CurrentAccount(2000);
        currentAccount.deposit(1000);
        currentAccount.withdraw(500);
        currentAccount.withdraw(3000);
    }
}