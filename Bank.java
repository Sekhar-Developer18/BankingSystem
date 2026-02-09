import java.util.ArrayList;
import java.util.Scanner;

public class Bank {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Predefined accounts
        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(new SavingsAccount(101, "Rahul", 0));
        accounts.add(new CurrentAccount(102, "Anita", 0));
        accounts.add(new SavingsAccount(103, "Vikram", 0));

        int option;
        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Calculate Interest");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            option = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (option) {
                case 1:
                    // Deposit
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    sc.nextLine();

                    Account depAccount = findAccount(accounts, depAcc);
                    if (depAccount != null) {
                        System.out.print("Enter amount to deposit: ");
                        double depAmount = sc.nextDouble();
                        sc.nextLine();
                        depAccount.deposit(depAmount);
                    } else {
                        System.out.println("Invalid Account Number!");
                    }
                    break;

                case 2:
                    // Withdraw
                    System.out.print("Enter Account Number: ");
                    int witAcc = sc.nextInt();
                    sc.nextLine();

                    Account witAccount = findAccount(accounts, witAcc);
                    if (witAccount != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double witAmount = sc.nextDouble();
                        sc.nextLine();
                        witAccount.withdraw(witAmount);
                    } else {
                        System.out.println("Invalid Account Number!");
                    }
                    break;

                case 3:
                    // Calculate Interest
                    System.out.print("Enter Account Number: ");
                    int intAcc = sc.nextInt();
                    sc.nextLine();

                    Account intAccount = findAccount(accounts, intAcc);
                    if (intAccount != null) {
                        intAccount.calculateInterest();
                    } else {
                        System.out.println("Invalid Account Number!");
                    }
                    break;

                case 4:
                    // Check Balance
                    System.out.print("Enter Account Number: ");
                    int balAcc = sc.nextInt();
                    sc.nextLine();

                    Account balAccount = findAccount(accounts, balAcc);
                    if (balAccount != null) {
                        System.out.println("Current Balance: " + balAccount.getBalance());
                    } else {
                        System.out.println("Invalid Account Number!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Bank System!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (option != 5);

        sc.close();
    }

    // Helper method to find account by account number
    public static Account findAccount(ArrayList<Account> accounts, int accNo) {
        for (Account acc : accounts) {
            if (acc.accountNumber == accNo) {
                return acc;
            }
        }
        return null;
    }
}
