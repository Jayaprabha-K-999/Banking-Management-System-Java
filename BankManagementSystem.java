
package banking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class BankManagementSystem {

    static ArrayList<Account> accounts = new ArrayList<>();

    static HashSet<Long> accountNumbers = new HashSet<>();

    static HashMap<Long, Account> accountMap = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void registerAccount() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();
        sc.nextLine();

        if (accountNumbers.contains(accno)) {
            System.out.println("Account already exists!");
            return;
        }

        System.out.print("Enter Account Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Bank Name: ");
        String bank = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        try {
            Account a = new Account(
                accno, name, bank, branch, balance
            );

            accounts.add(a);
            accountNumbers.add(accno);
            accountMap.put(accno, a);

            System.out.println("Account Registered Successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void displayAccounts() {

        for (Account a : accounts) {
            a.displayAccount();
        }

        System.out.println("Total Accounts: " + accounts.size());
    }

    public static void searchAccount() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        Account a = accountMap.get(accno);

        if (a != null) {
            a.displayAccount();
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public static void deleteAccount() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        Account a = accountMap.remove(accno);

        if (a != null) {
            accounts.remove(a);
            accountNumbers.remove(accno);
            System.out.println("Account Deleted Successfully!");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public static void depositMoney() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        Account a = accountMap.get(accno);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {
            a.deposit(amount);
            System.out.println("Deposit Successful!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void withdrawMoney() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        Account a = accountMap.get(accno);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {
            a.withdraw(amount);
            System.out.println("Withdrawal Successful!");
        } catch (InsufficientBalanceException |
                 IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void transferMoney() {

        System.out.print("Enter Sender Account Number: ");
        long senderNo = sc.nextLong();

        System.out.print("Enter Receiver Account Number: ");
        long receiverNo = sc.nextLong();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        Account sender = accountMap.get(senderNo);
        Account receiver = accountMap.get(receiverNo);

        if (sender == null || receiver == null) {
            System.out.println("Account Not Found!");
            return;
        }

        if (senderNo == receiverNo) {
            System.out.println("Cannot transfer to same account!");
            return;
        }

        if (!sender.hasSufficientBalance(amount)) {
            System.out.println("Insufficient Balance!");
            return;
        }

        sender.completeTransfer(
            amount, "Transfer Sent to " + receiverNo
        );

        receiver.receiveTransfer(
            amount, "Transfer Received from " + senderNo
        );

        System.out.println("Transfer Successful!");
    }

    public static void viewTransactions() {

        System.out.print("Enter Account Number: ");
        long accno = sc.nextLong();

        Account a = accountMap.get(accno);

        if (a == null) {
            System.out.println("Account Not Found!");
            return;
        }

        System.out.println("1. All Transactions");
        System.out.println("2. Last Five Transactions");

        int choice = sc.nextInt();

        if (choice == 1) {
            a.displayTransactions();
        } else if (choice == 2) {
            a.displayLastFiveTransactions();
        } else {
            System.out.println("Invalid Choice!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. View Transactions");
            System.out.println("8. Delete Account");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerAccount();
                    break;

                case 2:
                    displayAccounts();
                    break;

                case 3:
                    searchAccount();
                    break;

                case 4:
                    depositMoney();
                    break;

                case 5:
                    withdrawMoney();
                    break;

                case 6:
                    transferMoney();
                    break;

                case 7:
                    viewTransactions();
                    break;

                case 8:
                    deleteAccount();
                    break;

                case 9:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
