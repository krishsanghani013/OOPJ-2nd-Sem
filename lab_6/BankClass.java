
import java.util.Scanner;

class Account {
    int num;
    String name;
    double balance;

    Account(int num, String name, double balance) {
        this.num = num;
        this.name = name;
        this.balance = balance;
    }

    void getdata() {
        System.out.println("Account Number: " + num);
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Balance: " + balance);
    }
}

public class BankClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account[] ac = new Account[5];

        for(int i= 0; i<=4;i++){
            ac[i] = new Account(0, "", 0.0);
            System.out.println("Enter Account Number: ");
            int num = sc.nextInt();
            System.out.println("Enter Account Holder Name: ");
            String name = sc.next();
            System.out.println("Enter Account Balance: ");
            double balance = sc.nextDouble();
            ac[i] = new Account(num, name, balance);

        }
    }
}