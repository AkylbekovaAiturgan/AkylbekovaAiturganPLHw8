import java.util.Scanner;

public class Task5 {
    static class BankAccount {
        String accountNumber;
        int balance;

        BankAccount(String accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void deposit(int amount) {
            balance += amount;
        }

        void withdraw(int amount) {
            balance -= amount;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int initialBalance = scanner.nextInt();
        BankAccount account = new BankAccount("ACC-1", initialBalance);

        while (scanner.hasNext()) {
            String command = scanner.next();
            int amount = scanner.nextInt();

            if (command.equals("deposit")) {
                account.deposit(amount);
            } else if (command.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);

        scanner.close();
    }
}