import java.util.Scanner;
import java.util.Arrays;

public class Board {
    public static void boardCreation(char[][] board, char[][] emptyBoard) {
        System.out.println("===========================================================================================");
        System.out.println("                                    [PREPARATION]");
        System.out.println("===========================================================================================");
        
        printBoard(board);
        System.out.println("[Place your Carrier (size 5)]");
        placementSelection(board, 5);
        System.out.println("-------------------------------------------------------------------------------------------");

        printBoard(board);
        System.out.println("[Place your Battleship (size 4)]");
        placementSelection(board, 4);
        System.out.println("-------------------------------------------------------------------------------------------");
        
        printBoard(board);
        System.out.println("[Place your Destroyer (size 3)]");
        placementSelection(board, 3);
        System.out.println("-------------------------------------------------------------------------------------------");
        
        printBoard(board); 
        System.out.println("[Place your Submarine (size 3)]");
        placementSelection(board, 3);
        System.out.println("-------------------------------------------------------------------------------------------");
        
        printBoard(board);
        System.out.println("[Place your Patrolboat (size 2)]");
        placementSelection(board, 2);
        System.out.println("-------------------------------------------------------------------------------------------");
        
        printBoard(board);
        System.out.println("All ships have been placed.");
        System.out.println("Confirm (1)");
        System.out.println("Reset Board (0)");

        int selection = Utilities.inputChoice(0, 1);
        switch (selection) {
            case 1:
            case 0:
                copyBoard(emptyBoard, board);
        }
        
    }  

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
    public static void placementSelection(char[][] board, int shipSize) {
        System.out.println("Choose vertical (1) or horizontal (2) placement.");
        int selection = Utilities.inputChoice(1, 2);
        switch (selection) {
            case 1:
                System.out.print("Enter X coordinate: ");
                int x1 = Utilities.inputChoice(0, 9);
                System.out.print("Enter Y coordinate: ");
                int y1 = Utilities.inputChoice(0, 9);
                if (checkVerticalObstruction(board, shipSize, x1, y1)) {
                    placeShipVertical(board, shipSize, x1, y1);
                } else {
                    placementSelection(board, shipSize);
                }
                return;
            case 2: 
                System.out.print("Enter X coordinate: ");
                int x2 = Utilities.inputChoice(0, 9);
                System.out.print("Enter Y coordinate: ");
                int y2 = Utilities.inputChoice(0, 9);
                if (checkHorizontalObstruction(board, shipSize, x2, y2)) {
                    placeShipHorizontal(board, shipSize, x2, y2);
                } else {
                    placementSelection(board, shipSize);
                }
                return;
        }
        
        return;
    }

    public static void copyBoard(char[][] copiedBoard, char[][] currentBoard) {
        for (int i = 0; i < copiedBoard.length ; i++) {
            for (int j = 0; j < copiedBoard[0].length; j++) {
                currentBoard[i][j] = copiedBoard[i][j];
            }
        }
        return;
    }

    public static boolean checkVerticalObstruction(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            if (board[y + i][x] == '#') {
                System.out.println("Error: Placement obstructed."); 
                return false; 
            }
        } return true;
    }

    public static boolean checkHorizontalObstruction(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            if (board[y][x + i] == '#') {
                System.out.println("Error: Placement obstructed."); 
                return false; 
            }
        } return true;
            
    }

    public static void placeShipVertical(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            board[y + i][x] = '#';
        } return;
    }

    public static void placeShipHorizontal(char[][] board, int shipSize, int x, int y) {
        for(int i = 0; i < shipSize; i++) {
            board[y][x + i] = '#';
        } return;
    }

}
