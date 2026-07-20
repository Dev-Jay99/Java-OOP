import java.util.Scanner;

public class VendingMachine {
    enum Coin {
        ONE, TWO, FIVE, TEN
    }

    public static void main(String[] args) {
        final int price = 15;
        int total = 0;
        Scanner sc = new Scanner(System.in);


        while (total < price) {
            System.out.print("Enter coin (ONE/TWO/FIVE/TEN): ");
            String input = scanner.nextLine().toUpperCase();

            Coin coin;
            try {
                coin = Coin.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid coin");
                continue;
            }

            int value = switch (coin) {
                case ONE -> 1;
                case TWO -> 2;
                case FIVE -> 5;
                case TEN -> 10;
            };

            total += value;
            System.out.println("Total so far: " + total);
        }

        int change = total - price;
        System.out.println("Paid. Change: " + change);
        sc.close();
    }
}
