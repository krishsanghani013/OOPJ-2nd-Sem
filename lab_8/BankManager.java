import java.util.Scanner;

class Bank {
    int accountNo;
    double balance;

    static String b_name;
    static double interestRate;

    Bank(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    static void setBankName(String name, double rate) {
        b_name = name;
        interestRate = rate;
    }

    void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: " + balance);
        System.out.println("Bank Name: " + b_name);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println();
    }
}

public class BankManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Interest Rate: ");
        double rate = sc.nextDouble();

        Bank.setBankName(name, rate);

        System.out.print("Enter number of accounts to create: ");
        int n = sc.nextInt();

        Bank[] accounts = new Bank[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Account No: ");
            int accNo = sc.nextInt();

            System.out.print("Enter Balance: ");
            double bal = sc.nextDouble();

            accounts[i] = new Bank(accNo, bal);
        }

        System.out.println("\nAccount Details:");
        for (int i = 0; i < n; i++) {
            accounts[i].display();
        }

        sc.close();
    }
}