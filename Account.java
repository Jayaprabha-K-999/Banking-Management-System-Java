package banking;

import java.util.ArrayList;

public class Account {
    private long accno;
    private String accName;
    private String bankName;
    private String branch;
    private double balance;
    private ArrayList<Transaction> transactions=new ArrayList<>();
    public Account(long accno, String accName,
                   String bankName, String branch,
                   double balance) {
        if (accno <= 0) {
            throw new IllegalArgumentException("Invalid account number");
        }
        if (accName == null || accName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name");
        }
        if (bankName == null || bankName.isBlank()) {
            throw new IllegalArgumentException("Invalid bank name");
        }
        if (branch == null || branch.isBlank()) {
            throw new IllegalArgumentException("Invalid branch");
        }
        if (balance < 0 || !Double.isFinite(balance)) {
            throw new IllegalArgumentException("Invalid balance");
        }
        this.accno = accno;
        this.accName = accName;
        this.bankName = bankName;
        this.branch = branch;
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }
    public String generatePassword() {
        if (accName == null || accName.isBlank()
                || accName.length() < 4) {
            throw new IllegalStateException(
                "Account name must contain at least 4 characters");
        }
        if (branch == null || branch.isBlank()
                || branch.length() < 2) {
            throw new IllegalStateException(
                "Branch must contain at least 2 characters");
        }
        if (accno <= 0) {
            throw new IllegalStateException("Invalid account number");
        }
        String lastFourDigits =
                String.format("%04d", accno % 10000);
        return accName.substring(0, 4).toUpperCase()
                + lastFourDigits
                + branch.substring(0, 2).toUpperCase();
    }
    public void deposit(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        balance = balance + amount;
    }
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance");
        }
        balance = balance - amount;
    }

    public void displayAccount() {

    	System.out.println("Account Number: " + accno);
    	System.out.println("Account Name: " + accName);
    	System.out.println("Bank Name: " + bankName);
    	System.out.println("Branch: " + branch);
    	System.out.println("Balance: " + balance);

    	System.out.println("-------------------------");
    }

    public boolean hasSufficientBalance(double amount) {

        return amount > 0 && amount <= balance;
    }

    public void completeTransfer(double amount, String description) {

        balance -= amount;

        transactions.add(
            new Transaction(description, amount)
        );
    }

    public void receiveTransfer(double amount, String description) {

        balance += amount;

        transactions.add(
            new Transaction(description, amount)
        );
    }

    public void displayTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        for (Transaction t : transactions) {

            t.displayTransaction();

            System.out.println("----------------------");
        }
    }

    public void displayLastFiveTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {

            transactions.get(i).displayTransaction();

            System.out.println("----------------------");
        }
    }

}