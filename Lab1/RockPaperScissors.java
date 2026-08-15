import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    enum Move {
        ROCK, PAPER, SCISSORS, LIZARD, SPOCK
    }

    static int winner(Move a, Move b) {
        return switch (a) {
            case ROCK -> switch (b) {
                case LIZARD, SCISSORS -> 1;
                case PAPER, SPOCK -> -1;
                default -> 0;
            };
            case PAPER -> switch (b) {
                case ROCK, SPOCK -> 1;
                case SCISSORS, LIZARD -> -1;
                default -> 0;
            };
            case SCISSORS -> switch (b) {
                case PAPER, LIZARD -> 1;
                case ROCK, SPOCK -> -1;
                default -> 0;
            };
            case LIZARD -> switch (b) {
                case SPOCK, PAPER -> 1;
                case ROCK, SCISSORS -> -1;
                default -> 0;
            };
            case SPOCK -> switch (b) {
                case SCISSORS, ROCK -> 1;
                case PAPER, LIZARD -> -1;
                default -> 0;
            };
        };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int playerScore = 0;
        int computerScore = 0;

        for (int round = 1; round <= 5; round++) {
            Move computerMove = Move.values()[random.nextInt(Move.values().length)];
            System.out.print("Round " + round + " - Enter your move (ROCK/PAPER/SCISSORS/LIZARD/SPOCK): ");
            String input = scanner.nextLine().trim().toUpperCase();

            Move playerMove;
            try {
                playerMove = Move.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move. Try again.");
                round--;
                continue;
            }

            int result = winner(playerMove, computerMove);

            if (result == 1) {
                playerScore++;
                System.out.println("Computer: " + computerMove + " | You: " + playerMove + " | Result: You win");
            } else if (result == -1) {
                computerScore++;
                System.out.println("Computer: " + computerMove + " | You: " + playerMove + " | Result: Computer wins");
            } else {
                System.out.println("Computer: " + computerMove + " | You: " + playerMove + " | Result: Tie");
            }
        }

        if (playerScore > computerScore) {
            System.out.println("You win " + playerScore + "-" + computerScore);
        } else if (computerScore > playerScore) {
            System.out.println("Computer wins " + computerScore + "-" + playerScore);
        } else {
            System.out.println("It's a tie " + playerScore + "-" + computerScore);
        }

        scanner.close();
    }
}
