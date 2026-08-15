import java.util.Scanner;

public class MiniBank {
    private record BankInfo(String name, String branch) {
    }

    private enum MenuOption {
        OPEN_ACCOUNT,
        DEPOSIT,
        WITHDRAW,
        TRANSFER,
        EXIT
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankInfo bankInfo = new BankInfo("MiniBank", "Main Branch");

        System.out.println("========================================");
        System.out.println("Application Header: " + bankInfo);
        System.out.println("========================================");

        Customer[] customers = new Customer[2];
        customers[0] = new Customer("Riya", "riya@email.com", "9876543210");
        customers[1] = new Customer("Aarav", "aarav@email.com", "9123456780");

        System.out.println("\nCustomer Details");
        for (Customer customer : customers) {
            System.out.println(customer.getCustomerId() + " | " + customer.getName() + " | " + customer.getEmail());
        }

        Account[] accounts = new Account[3];
        accounts[0] = new Account("Jay", 5000);
        accounts[1] = new Account("Yug", 3000);
        accounts[2] = new Account("Aryan");

        System.out.println("\nTransaction Demo");
        System.out.println("Initial balance: Rs. " + accounts[0].getBalance());

        accounts[0].deposit(2000);
        System.out.println("After deposit(2000): Rs. " + accounts[0].getBalance());

        boolean firstWithdraw = accounts[0].withdraw(3000);
        System.out.println("After withdraw(3000): Rs. " + accounts[0].getBalance() + " | success=" + firstWithdraw);

        boolean secondWithdraw = accounts[0].withdraw(10000);
        System.out.println("After withdraw(10000): Rs. " + accounts[0].getBalance() + " | success=" + secondWithdraw);

        accounts[1].deposit(500);
        accounts[1].withdraw(1000);
        accounts[1].withdraw(1000);

        accounts[2].deposit(1500);
        accounts[2].withdraw(2000);

        System.out.println("\nAccount Balance Demo");
        for (Account account : accounts) {
            System.out.println(account.getAccountNumber() + " | " + account.getOwnerName() + " | Balance: Rs. " + account.getBalance());
        }

        boolean running = true;

        while (running) {
            System.out.println("\nMiniBank Menu");
            System.out.println("1. " + MenuOption.OPEN_ACCOUNT);
            System.out.println("2. " + MenuOption.DEPOSIT);
            System.out.println("3. " + MenuOption.WITHDRAW);
            System.out.println("4. " + MenuOption.TRANSFER);
            System.out.println("5. " + MenuOption.EXIT);
            System.out.println("6. Working Hours");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid menu number. Please try again.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            String message = switch (choice) {
                case 1 -> "Open Account —  to be implemented in a later lab";
            case 2 -> "Deposit — to be implemented in a later lab ";
                case 3 -> "Withdraw — to be implemented in a later lab ";
                case 4 -> "Transfer — to be implemented in a later lab ";
                case 5 -> "Goodbye! Thanks for using MiniBank.";
                case 6 -> "Working Hours: 9:00 AM to 5:00 PM";
                default -> "Invalid menu number. Please try again.";
            };

            System.out.println(message);

            if (choice == 5) {
                running = false;
            }
        }

        scanner.close();
    }
}
