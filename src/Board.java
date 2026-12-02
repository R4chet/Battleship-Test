import java.util.Scanner;
import java.util.Arrays;

public class Board {
    // Uses the functions in this class the prepare the player's board.
    public static void boardCreation(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        System.out.println("===========================================================================================");
        System.out.println("                                    [PREPARATION]");
        System.out.println("===========================================================================================");
        int selection;

        System.out.println("Choose board creation method:");
        System.out.println("(1) Manual");
        System.out.println("(2) Automatic");
        do {
            selection = Utilities.inputChoice(1, 2);
        } while (selection == -1);

        switch (selection) {
            case 1:
                printBoard(playerBoard);
                System.out.println("[Place your Carrier (size 5)]");
                placementSelection(playerBoard, 5);
                System.out.println("-------------------------------------------------------------------------------------------");

                printBoard(playerBoard);
                System.out.println("[Place your Battleship (size 4)]");
                placementSelection(playerBoard, 4);
                System.out.println("-------------------------------------------------------------------------------------------");
        
                printBoard(playerBoard);
                System.out.println("[Place your Destroyer (size 3)]");
                placementSelection(playerBoard, 3);
                System.out.println("-------------------------------------------------------------------------------------------");
        
                printBoard(playerBoard); 
                System.out.println("[Place your Submarine (size 3)]");
                placementSelection(playerBoard, 3);
                System.out.println("-------------------------------------------------------------------------------------------");
        
                printBoard(playerBoard);
                System.out.println("[Place your Patrolboat (size 2)]");
                placementSelection(playerBoard, 2);
                System.out.println("-------------------------------------------------------------------------------------------");
                break;
            case 2:
                generateBoard(playerBoard);
                break;
        }
        
        printBoard(playerBoard);
        System.out.println("All ships have been placed.");
        System.out.println("(1) Confirm");
        System.out.println("(2) Reset Board");
        System.out.println("(0) Return to main menu");
        System.out.println("-------------------------------------------------------------------------------------------");

        selection = -1;

        do {
            selection = Utilities.inputChoice(0, 2);
            switch (selection) {
                case 1:
                    System.out.println("-------------------------------------------------------------------------------------------");
                    System.out.println("Starting game...");
                    generateBoard(computerBoard);
                    Game.gameStart(playerBoard, computerBoard, computerBoardHidden);
                    return;
                case 2:
                    Game.clearBoard(playerBoard);
                    boardCreation(playerBoard, computerBoard, computerBoardHidden);
                    return;
                case 0:
                    Game.clearBoard(playerBoard);
                    Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
                    return;
                case -1:
                    continue;
            }

        } while (selection == -1);
        
    }

    // Automatically creates a board with all the five ships positioned.
    public static void generateBoard(char[][] board){
        placementRandomGeneration(board, 5);
        placementRandomGeneration(board, 4);
        placementRandomGeneration(board, 3);
        placementRandomGeneration(board, 3);
        placementRandomGeneration(board, 2);
    }

    // Prints a specified board and numbers representing coordinates on the x and y-axis
    public static void printBoard(char[][] board) {
        System.out.print("  ");
        for (int i = 0; i < board.length; i++) {
            System.out.printf("%3d",i);
        }
        System.out.println();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (j == 0)
                    System.out.printf("%-2d", i);
                System.out.printf("%3c",board[i][j]);
                if (j != board[0].length - 1)
                    continue;
                System.out.println("");
            }
        }
        return;
    }

    // Allows you to choose to place ships vertically or horizontally, and where.
    public static void placementSelection(char[][] board, int shipSize) {
        System.out.println("Choose vertical (1) or horizontal (2) placement.");
        int selection = Utilities.inputChoice(1, 2);
        switch (selection) {
            case 1:
                System.out.print("Enter X coordinate: ");
                int x1 = Utilities.inputChoice(0, board.length - 1);
                System.out.print("Enter Y coordinate: ");
                int y1 = Utilities.inputChoice(0, board.length - 1);
                if (checkVerticalObstruction(board, shipSize, x1, y1)) {
                    placeShipVertical(board, shipSize, x1, y1);
                } else {
                    placementSelection(board, shipSize);
                }
                return;
            case 2: 
                System.out.print("Enter X coordinate: ");
                int x2 = Utilities.inputChoice(0, board.length - 1);
                System.out.print("Enter Y coordinate: ");
                int y2 = Utilities.inputChoice(0, board.length - 1);
                if (checkHorizontalObstruction(board, shipSize, x2, y2)) {
                    placeShipHorizontal(board, shipSize, x2, y2);
                } else {
                    placementSelection(board, shipSize);
                }
                return;
            case -1: 
                placementSelection(board, shipSize);
                return;
        }
        return;
    }

    // Similar to placementSelection, but does everything with randomly generated inputs.
    public static void placementRandomGeneration(char[][] board, int shipSize) {
        int selection = ((int)(Math.random()*2)+1);
        switch (selection) {
            case 1:
                int x1 = ((int)(Math.random()*board.length));
                int y1 = ((int)(Math.random()*(board.length - shipSize)));
                if (checkVerticalObstruction(board, shipSize, x1, y1)) {
                    placeShipVertical(board, shipSize, x1, y1);
                } else {
                    placementRandomGeneration(board, shipSize);
                }
                return;
            case 2: 
                int x2 = ((int)(Math.random()*(board.length - shipSize)));
                int y2 = ((int)(Math.random()*board.length));
                if (checkHorizontalObstruction(board, shipSize, x2, y2)) {
                    placeShipHorizontal(board, shipSize, x2, y2);
                } else {
                    placementRandomGeneration(board, shipSize);
                }
                return;
            case -1: 
                placementRandomGeneration(board, shipSize);
                return;
        }
    }

    // Checks to see if there are other ships obstructing the ship being placed horizontally.
    public static boolean checkVerticalObstruction(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            if (board[y + i][x] == '#') {
                return false; 
            }
        } return true;
    }

    // Checks to see if there are other ships obstructing the ship being placed vertically.
    public static boolean checkHorizontalObstruction(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            if (board[y][x + i] == '#') {
                return false; 
            }
        } return true;
            
    }

    // Builds ships from top to bottom.
    public static void placeShipVertical(char[][] board, int shipSize, int x, int y) {
        for (int i = 0; i < shipSize; i++) {
            board[y + i][x] = '#';
        } return;
    }

    // Builds ships from left to right.
    public static void placeShipHorizontal(char[][] board, int shipSize, int x, int y) {
        for(int i = 0; i < shipSize; i++) {
            board[y][x + i] = '#';
        } return;
    }

}
