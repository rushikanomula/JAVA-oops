abstract class Account {

    final long accountNumber;

    String accountHolderName;
    double balance;

    static int accountCount = 0;

    Account(long accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;

        accountCount++;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        balance = balance - amount;
    }

    final void verifyKYC() {
        System.out.println("KYC Verified");
    }

    abstract void calculateInterest();

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }

    static void getAccountCount() {
        System.out.println("Total Accounts Created: " + accountCount);
    }
}


class SavingsAccount extends Account {

    double minimumBalance;

    SavingsAccount(long accountNumber, String accountHolderName,
                   double balance, double minimumBalance) {

        super(accountNumber, accountHolderName, balance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal rejected. Minimum balance required: "
                    + minimumBalance);
        }
    }

    @Override
    void calculateInterest() {
        double interest = balance * 0.04;
        System.out.println("Savings Account Interest: " + interest);
    }
}


class CurrentAccount extends Account {

    double overdraftLimit;

    CurrentAccount(long accountNumber, String accountHolderName,
                   double balance, double overdraftLimit) {

        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= -overdraftLimit) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal rejected. Overdraft limit exceeded.");
        }
    }

    @Override
    void calculateInterest() {
        System.out.println("Current Account Interest: 0");
    }
}


class FixedDepositAccount extends Account {

    int depositPeriod;
    double interestRate;

    FixedDepositAccount(long accountNumber, String accountHolderName,
                        double balance, int depositPeriod) {

        super(accountNumber, accountHolderName, balance);

        this.depositPeriod = depositPeriod;
        this.interestRate = 0.07;
    }

    @Override
    void calculateInterest() {

        double interest = balance * interestRate * depositPeriod;

        System.out.println("Fixed Deposit Interest: " + interest);
    }

    @Override
    void withdraw(double amount) {
        System.out.println("Withdrawal not allowed before maturity.");
    }
}


class StudentAccount extends Account {

    double dailyWithdrawalLimit;
    double dailyWithdrawn = 0;

    StudentAccount(long accountNumber, String accountHolderName,
                   double balance, double dailyWithdrawalLimit) {

        super(accountNumber, accountHolderName, balance);
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    @Override
    void withdraw(double amount) {

        if (dailyWithdrawn + amount <= dailyWithdrawalLimit
                && amount <= balance) {

            balance = balance - amount;
            dailyWithdrawn = dailyWithdrawn + amount;

            System.out.println("Student Account withdrawal successful.");
        } else {
            System.out.println("Withdrawal rejected. Daily limit exceeded.");
        }
    }

    @Override
    void calculateInterest() {

        double interest = balance * 0.03;

        System.out.println("Student Account Interest: " + interest);
    }
}


final class BankPolicy {

    int minimumKYCage = 18;
    double maximumDailyWithdrawal = 100000;
    String bankCode = "SB001";
}


public class BankingSystem {

    public static void main(String[] args) {

        SavingsAccount s =  new SavingsAccount(10001, "a", 50000, 5000);

        CurrentAccount c = new CurrentAccount(10002, "b", 30000, 20000);

        FixedDepositAccount f = new FixedDepositAccount(10003, "c", 100000, 3);

        s.deposit(10000);

        s.withdraw(20000);

        s.withdraw(40000);

        s.calculateInterest();

        s.displayDetails();



        c.deposit(5000);

        c.withdraw(50000);

        c.calculateInterest();

        c.displayDetails();

 f.calculateInterest();

        f.withdraw(10000);

        f.displayDetails();


        Account.getAccountCount();


        Account a1 = new SavingsAccount(20001, "Asha", 40000, 5000);

        Account a2 = new CurrentAccount(20002, "Vikram", 25000, 15000);

        Account a3 =new FixedDepositAccount(20003, "Neha", 80000, 5);


        a1.calculateInterest();
        a2.calculateInterest();
        a3.calculateInterest();

  Account[] accounts = new Account[3];

        accounts[0] = a1;
        accounts[1] = a2;
        accounts[2] = a3;

        for (Account a : accounts) {

            a.verifyKYC();
            a.calculateInterest();
            a.displayDetails();

            System.out.println();
        }


        StudentAccount student =new StudentAccount(30001, "Priya", 20000, 5000);

        student.deposit(2000);
        student.withdraw(4000);
        student.calculateInterest();
        student.displayDetails();


        Account.getAccountCount();
    }
}