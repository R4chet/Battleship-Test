import java.util.Arrays;

public class Board {
    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length ; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + " ");
                if (j != board[0].length - 1)
                    continue;
                System.out.println("");
            }
        }
        return;
    }

    // Ship Placement
    public static void copyBoard(char[][] copiedBoard, char[][] currentBoard) {
        for(int i = 0; i < copiedBoard.length ; i++) {
            for (int j = 0; j < copiedBoard[0].length; j++) {
                currentBoard[i][j] = copiedBoard[i][j];
            }
        }
        return;
    }

    public static void placeShipVertical(char[][] board, int shipSize, int x, int y) {
        for(int i = 0; i < shipSize; i++) {
            board[y + i][x] = '#';
        }
    }

    public static void placeShipHorizontal(char[][] board, int shipSize, int x, int y) {
        for(int i = 0; i < shipSize; i++) {
            board[y][x + i] = '#';
        }
    }

}
