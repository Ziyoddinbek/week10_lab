public class Bankapp {
    public static void main() {
        BankAccount account = new BankAccount(500);
        System.out.printf("Balance: $ %.2f%n", account.getBalance());

        double[] withdrawals = {200, 400, 100};
        for (double amount : withdrawals) {
            try {
                account.withdraw(amount);
                System.out.printf("Withdraw $%.2f. Remaining balance: $%.2f%n", amount, account.getBalance());
            } catch (InsufficientFundsException q) {
                System.out.println(q.getMessage());
            }
        }
    }}
