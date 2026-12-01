import java.util.Scanner;
import java.util.Arrays;

public class Utilities {
    public static void mainMenu(char[][] playerBoard, char[][] computerBoard, char[][] computerBoardHidden) {
        System.out.print("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("===========================================================================================");
        System.out.println(" ______   _______ __________________ _        _______  _______          _________ _______");
        System.out.println("(  ___ \\ (  ___  )\\__   __/\\__   __/( \\      (  ____ \\(  ____ \\|\\     /|\\__   __/(  ____ ) ");
        System.out.println("| (   ) )| (   ) |   ) (      ) (   | (      | (    \\/| (    \\/| )   ( |   ) (   | (    )|");
        System.out.println("| (__/ / | (___) |   | |      | |   | |      | (__    | (_____ | (___) |   | |   | (____)|");
        System.out.println("|  __ (  |  ___  |   | |      | |   | |      |  __)   (_____  )|  ___  |   | |   |  _____)");
        System.out.println("| (  \\ \\ | (   ) |   | |      | |   | |      | (            ) || (   ) |   | |   | (");
        System.out.println("| )___) )| )   ( |   | |      | |   | (____/\\| (____/\\/\\____) || )   ( |___) (___| )");
        System.out.println("|/ \\___/ |/     \\|   )_(      )_(   (_______/(_______/\\_______)|/     \\|\\_______/|/\n");
        
        System.out.println("===========================================================================================");
        System.out.println("Welcome to a modified version of BATTLESHIP!");
        System.out.println("(1) Start");
        System.out.println("(0) Exit");
        System.out.println("===========================================================================================");
        int selection = inputChoice(0,1);
        switch (selection) {
            case 1:
                Board.boardCreation(playerBoard, computerBoard, computerBoardHidden);
                return;
            case 0:
                return;
            case -1:
                mainMenu(playerBoard, computerBoard, computerBoardHidden);
                return;
        }
    }

    public static int inputChoice(int min, int max) {
        int choice;
        Scanner input = new Scanner(System.in);
        if (input.hasNextInt() == true) {
            choice = input.nextInt();
        } else {
            System.out.println("Error: Invalid selection. Please try again.");
            return -1;
        }
        
        if (choice >= min && choice <= max) {
            return choice;
        } else {
            System.out.println("Error: Invalid selection. Please try again.");
            return -1;
        }
    }

    public static int coordinateCompression(int x, int y) {
        return x + y;
    }   
    
    public static int coordinateDecryptX(int coordinate, char[][] board) {
        return coordinate % board.length;
    }

    public static int coordinateDecryptY(int coordinate, char[][] board) {
        return coordinate / board.length;
    }

    public static void copyBoard(char[][] copiedBoard, char[][] currentBoard) {
        for (int i = 0; i < copiedBoard.length ; i++) {
            for (int j = 0; j < copiedBoard[0].length; j++) {
                currentBoard[i][j] = copiedBoard[i][j];
            }
        }
        return;
    }

    public static void enterToContinue() {
        Scanner input = new Scanner(System.in);
        System.out.println("Press enter to continue.");
        input.nextLine();
        return;
    }
}
