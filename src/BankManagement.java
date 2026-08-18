
import java.util.Scanner;

class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    String createAccountSummary() {
        String accountSummary = "Bank Name: " + bankName
                + ", User Name: " + userName
                + ", Account Number: " + accountNumber
                + ", Account Type: " + accountType
                + ", Balance: " + balance;

        return accountSummary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        boolean result = balance >= minimumBalance;
        return result;
    }
}

public class BankManagement {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String bankName = scanner.nextLine();

        int userId = scanner.nextInt();
        scanner.nextLine();

        String userName = scanner.nextLine();

        long accountNumber = scanner.nextLong();
        scanner.nextLine();

        String accountType = scanner.nextLine();

        double balance = scanner.nextDouble();

        Bank bank = new Bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                balance
        );

        bank.displayBankDetails();

        bank.displayUserDetails();

        bank.displayAccountDetails();

        String accountSummary = bank.createAccountSummary();
        System.out.println(accountSummary);

        double minimumBalance = scanner.nextDouble();

        boolean result = bank.hasMinimumBalance(minimumBalance);

        if (result) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        scanner.close();
    }
}
