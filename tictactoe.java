import java.util.Scanner;

public class TicTacToe {

    // Method to get user input
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter slot (1-9): ");
        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        int userSlot = getUserInput();

        System.out.println("You selected: " + userSlot);
    }
}