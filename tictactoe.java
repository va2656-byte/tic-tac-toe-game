import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        // Step 1: Create Random object
        Random random = new Random();

        // Step 2: Toss (0 or 1)
        int toss = random.nextInt(2);

        // Step 3: Declare variables
        char playerSymbol;
        char computerSymbol;
        String currentPlayer;

        // Step 4: Decide first player and symbols
        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "Player";
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = "Computer";
        }

        // Step 5: Display result
        System.out.println("Toss Result:");
        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }
}