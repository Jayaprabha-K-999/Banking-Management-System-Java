package banking;

public class Main {
    public static void main(String[] args) {
        Account a = null;
        try {
            a = new Account(
                1234567890L,
                "Jayaprabha",
                "SBI",
                "Coimbatore",
                1000000
            );
            System.out.println("Account created successfully");
            System.out.println(
                "Generated Password: " + a.generatePassword()
            );
            a.deposit(500000);

            System.out.println(
                "Balance after deposit: " + a.getBalance()
            );
            a.withdraw(200000);

            System.out.println(
                "Balance after withdrawal: " + a.getBalance()
            );
            a.withdraw(50000);

            System.out.println(
                "Balance after withdrawal: " + a.getBalance()
            );

        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println(
                "Banking transaction process completed"
            );
        }
        if (a != null) {
            System.out.println(
                "Final Account Balance: " + a.getBalance()
            );
        }
    }
}