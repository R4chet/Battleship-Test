import java.util.Scanner;
import java.util.Arrays;

public class Game {
    public static void main(String[] args) {
        System.out.println("===========================================================================================");
        System.out.println("                                 [[Pre-launch Settings]]");
        System.out.println("===========================================================================================");
        System.out.println("Enter the dimensions of the board (min 10; max 100): ");
        int dimension;
        do {
            dimension = Utilities.inputChoice(10, 100);
        } while (dimension == -1);

        char[][] playerBoard = new char[dimension][dimension];
        char[][] computerBoard = new char[dimension][dimension];
        char[][] computerBoardHidden = new char[dimension][dimension];
        clearBoard(computerBoardHidden);
        clearBoard(computerBoard);
        clearBoard(playerBoard);
        
        Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
        
    }

    // Fills board with '.' which signify unknown spaces.
    public static void clearBoard(char[][] currentBoard) {
        for (int i = 0; i < currentBoard.length; i++) {
            for (int j = 0; j < currentBoard.length; j++) {
                currentBoard[j][i] = '.';
            }
        }
        return;
    }

    // Begins the round function after everything is set.
    public static void gameStart(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        System.out.println("Setting up oppenent's board...");
        System.out.println("Hiding opponent's ships...");
        System.out.println("Setup complete.\n\n\n\n\n\n\n\n\n\n\n");

        Utilities.enterToContinue();
        round(playerBoard, computerBoard, computerBoardHidden);
        Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
        return;
    }

    // Allows the player and computer to take turns attacking each other's ships.
    // Also checks to see who wins.
    public static void round(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        // PLAYER TURN
        actionMenu(playerBoard, computerBoard, computerBoardHidden);
        if (checkRemainingShipParts(computerBoard) == 0 && checkRemainingShipParts(playerBoard) == 0) {
            return;
        } else if (checkRemainingShipParts(computerBoard) == 0) {
            System.out.println("===========================================================================================");
            System.out.println("                                     [[YOU WIN]]");
            System.out.println("===========================================================================================");
            Utilities.enterToContinue();
            Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
            return;
        }

        // COMPUTER TURN
        switch ((int)(Math.random()*3) + 1) {
            case 1:
                Mechanics.artilleryRandom(playerBoard);
                break;
            case 2:
                Mechanics.torpedoLaunchRandom(playerBoard);
                break;
            case 3:
                Mechanics.clusterBombRandom(playerBoard);
                break;
        }
        Utilities.enterToContinue();
        if (checkRemainingShipParts(playerBoard) == 0) {
            System.out.println("===========================================================================================");
            System.out.println("                                     [[YOU LOSE]]");
            System.out.println("===========================================================================================");
            Utilities.enterToContinue();
            Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
            return;
        } else {
            // Recursive loop until last one standing.
            round(playerBoard, computerBoard, computerBoardHidden);
        }
    }

    // A menu that lets the player choose between attacking, viewing the enemy's board, 
    // and some Quality of Life options.
    public static void actionMenu(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("===========================================================================================");
        System.out.println("                                     [ACTION MENU]");
        System.out.println("===========================================================================================");
        System.out.println("[Your Board]");
        Board.printBoard(playerBoard);
        System.out.println("\nSelect an action: ");
        System.out.println("(1) Attack");
        System.out.println("(2) View Opponent's board");
        System.out.println("(3) Destroy all enemy ships [CHEAT]");
        System.out.println("(4) Self-destruct ships");
        System.out.println("(5) Skip turn");
        System.out.println("(0) Quit to menu");
        System.out.println("===========================================================================================");
        int selection;
        do {
            selection = Utilities.inputChoice(0, 5);
        } while (selection == -1);

        switch (selection) {
            case 1:
                System.out.println("===========================================================================================");
                System.out.println("(1) Artillery Shell");
                System.out.println("(2) Torpedo");
                System.out.println("(3) Clusterbomb");
                System.out.println("===========================================================================================");
                do {
                    selection = Utilities.inputChoice(1, 3);
                } while (selection == -1);
                if (selection == 1) {
                    Mechanics.artillery(computerBoard, computerBoardHidden);
                    System.out.println("\n[[Preview of Oppenent's board]]");
                    Board.printBoard(computerBoardHidden);
                    Utilities.enterToContinue();
                }
                if (selection == 2) {
                    Mechanics.torpedoLaunch(computerBoard, computerBoardHidden);
                    System.out.println("\n[[Preview of Oppenent's board]]");
                    Board.printBoard(computerBoardHidden);
                    Utilities.enterToContinue();
                }
                if (selection == 3) {
                    Mechanics.clusterBomb(computerBoard, computerBoardHidden);
                    System.out.println("\n[[Preview of Oppenent's board]]");
                    Board.printBoard(computerBoardHidden);
                    Utilities.enterToContinue();
                }
                break;
            case 2:
                System.out.println("-------------------------------------------------------------------------------------------");
                System.out.println("[Opponent's Board]");
                Board.printBoard(computerBoardHidden);
                Utilities.enterToContinue();
                System.out.println("-------------------------------------------------------------------------------------------");
                actionMenu(playerBoard, computerBoard, computerBoardHidden);
                break;
            case 3:
                clearBoard(computerBoard);
                System.out.println("\n[[All enemy ships destroyed.]]\n");
                Utilities.enterToContinue();
                break;
            case 4:
                clearBoard(playerBoard);
                System.out.println("\n[[All allied ships destroyed.]]\n");
                Utilities.enterToContinue();
                break;
            case 5:
                break;
            case 0:
                clearBoard(computerBoardHidden);
                clearBoard(computerBoard);
                clearBoard(playerBoard);
                return;
        }
        return;
    }

    // Checks how many remaining ships there are in the specified board.
    public static int checkRemainingShipParts(char[][] board) {
        int count = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == '#') {
                count++;
                }
            }
        }
        return count;
    }
}