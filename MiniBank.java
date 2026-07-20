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

            int choice = scanner.nextInt();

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
