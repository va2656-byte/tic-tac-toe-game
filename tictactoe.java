public class TicTacToe {

    // Method to detect draw
    public static boolean isDraw(char[][] board) {

        // Check all cells
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false; // Empty cell found
                }
            }
        }

        return true; // No empty cells → draw
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        if (isDraw(board)) {
            System.out.println("Game is a draw!");
        } else {
            System.out.println("Game is not a draw.");
        }
    }
}