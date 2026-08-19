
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

    boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    boolean withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance = balance - amount;
                return true;
            }
        }
        return false;
    }

    double checkBalance() {
        return balance;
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
        int choice;

        do {
            System.out.println("1. Display Complete Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    bank.displayBankDetails();
                    bank.displayUserDetails();
                    bank.displayAccountDetails();
                    break;
                case 2:
                    double amount = scanner.nextDouble();
                    boolean depositResult = bank.deposit(amount);

                    if (depositResult == true) {
                        System.out.println("Amount deposited Successfully");
                        System.out.println("Updated Balance: " + bank.checkBalance());
                    } else {
                        System.out.println("Amount is zero");
                    }
                    break;

                case 3:
                    double withdrawAmount = scanner.nextDouble();
                    boolean withdrawResult = bank.withdraw(withdrawAmount);

                    if (withdrawResult == true) {
                        System.out.println("Amount withdraw Successfully");
                        System.out.println("Updated Balance: " + bank.checkBalance());
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;
                case 4:
                    double currentBalance = bank.checkBalance();
                    System.out.println("Current Balance: " + currentBalance);
                    break;

                case 5:
                    String accountSummary = bank.createAccountSummary();
                    System.out.println(accountSummary);
                    break;

                case 6:
                    double minimumBalance = scanner.nextDouble();
                    boolean result = bank.hasMinimumBalance(minimumBalance);

                    if (result == true) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using the Bank Application.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
