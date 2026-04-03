class InSufficientFundException extends Exception {
    public InSufficientFundException(String s) {
        super(s);
    }
}

class Account {
    double balance = 5000;
    final double min = 1000;

    void deposit(double amt) {
        balance = balance + amt;
        System.out.println("Balance = " + balance);
    }

    void withdraw(double amt) throws InSufficientFundException {
        if (balance - amt < min) {
            throw new InSufficientFundException("Insufficient Balance");
        }
        balance = balance - amt;
        System.out.println("Balance = " + balance);
    }
}

class BankException {
    public static void main(String args[]) {
        Account a = new Account();

        a.deposit(2000);

        try {
            a.withdraw(7000);
        } catch (InSufficientFundException e) {
            System.out.println(e.getMessage());
        }
    }
}