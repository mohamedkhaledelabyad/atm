import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final int CORRECT_PIN = 1234;
        int enteredPin;
        int attempts = 0;

        double balance = 2500.75;

        int transactions = 0;


        while (attempts < 3) {

            System.out.print("Enter your 4-digit PIN: ");
            enteredPin = input.nextInt();

            if (enteredPin == CORRECT_PIN) {
                System.out.println("Login Successful.");
                break;
            } else {
                attempts++;
                System.out.println("Incorrect PIN.");

                if (attempts == 3) {
                    System.out.println("Your account has been locked.");
                    return;
                }
            }
        }

        int choice;

        do {

            System.out.println("\n========= ATM =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Status");
            System.out.println("5. Exit");
            System.out.println("=======================");

            System.out.print("Choose: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Current Balance: %.2f\n", balance);
                    break;

                case 2:

                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();

                    if (deposit <= 0) {
                        System.out.println("Invalid amount.");
                    } else {
                        balance += deposit;
                        transactions++;
                        System.out.printf("Deposit successful.\nNew Balance: %.2f\n", balance);
                    }

                    break;

                case 3:

                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = input.nextDouble();

                    if (withdraw == 0) {
                        System.out.println("Transaction cancelled.");
                    } else if (withdraw < 0) {
                        System.out.println("Invalid amount.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance -= withdraw;
                        transactions++;

                        System.out.printf("Withdrawal successful.\nNew Balance: %.2f\n", balance);

                        if (balance == 0) {
                            System.out.println("Warning: Your account is empty.");
                        }
                    }

                    break;

                case 4:

                    if (balance >= 5000) {
                        System.out.println("VIP Customer");
                    } else if (balance >= 1000) {
                        System.out.println("Regular Customer");
                    } else {
                        System.out.println("Low Balance");
                    }

                    break;

                case 5:

                    System.out.println("Thank you for using our ATM.");
                    System.out.println("Total Transactions: " + transactions);
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 5);

        input.close();
    }
}
