import java.util.Scanner;
import java.util.Arrays;

public class Game {
    public static void main(String[] args) {
        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];
        char[][] computerBoardHidden = new char[10][10];
        int hit;

        clearBoard(playerBoard);
        clearBoard(computerBoard);
        clearBoard(computerBoardHidden);
        Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
        
    }

    public static void clearBoard(char[][] currentBoard) {
        char[][] emptyBoard = {
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray(),
            "..........".toCharArray()
        };
        Utilities.copyBoard(emptyBoard, currentBoard);
    }

    public static void gameStart(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        System.out.println("Setting up oppenent's board...");
        System.out.println("Hiding opponent's ships...");
        System.out.println("Setup complete.\n\n\n\n\n\n\n\n\n\n\n");

        Utilities.enterToContinue();
        round(playerBoard, computerBoard, computerBoardHidden);
        return;
    }

    public static void round(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        actionMenu(playerBoard, computerBoard, computerBoardHidden);
        if (checkRemainingShipParts(computerBoard) == 0) {
            System.out.println("===========================================================================================");
            System.out.println("                                     [[YOU WIN]]");
            System.out.println("===========================================================================================");
            Utilities.enterToContinue();
            return;
        }

        Mechanics.targetRandom(playerBoard);
        Utilities.enterToContinue();
        if (checkRemainingShipParts(playerBoard) == 0) {
            System.out.println("===========================================================================================");
            System.out.println("                                     [[YOU LOSE]]");
            System.out.println("===========================================================================================");
            Utilities.enterToContinue();
            return;
        } else {
            round(playerBoard, computerBoard, computerBoardHidden);
        }
    }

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
        System.out.println("(0) Quit to menu");
        int selection;
        do {
            selection = Utilities.inputChoice(0, 2);
        } while (selection == -1);

        switch (selection) {
            case 1:
                Mechanics.targetOpponentSpace(computerBoard, computerBoardHidden);
                break;
            case 2:
                System.out.println("-------------------------------------------------------------------------------------------");
                System.out.println("[Opponent's Board]");
                Board.printBoard(computerBoardHidden);
                Utilities.enterToContinue();
                System.out.println("-------------------------------------------------------------------------------------------");
                actionMenu(playerBoard, computerBoard, computerBoardHidden);
                break;
            case 0:
                clearBoard(computerBoardHidden);
                clearBoard(computerBoard);
                clearBoard(playerBoard);
                Utilities.mainMenu(playerBoard, computerBoard, computerBoardHidden);
                break;
        }
        return;
    }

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