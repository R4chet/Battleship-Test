import java.util.Scanner;
import java.util.Arrays;

public class Utilities {
    // This method prints a main menu for the player to navigate; allows them to start game or exit the program.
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
        System.out.println("Welcome to BATTLESHIP!");
        System.out.println("(1) Start");
        System.out.println("(0) Exit");
        System.out.println("===========================================================================================");
        Game.clearBoard(computerBoardHidden);
        Game.clearBoard(computerBoard);
        Game.clearBoard(playerBoard);
        int selection = inputChoice(0,1);
        switch (selection) {
            case 1:
                Board.boardCreation(playerBoard, computerBoard, computerBoardHidden);
                break;
            case 0:
                break;
            case -1:
                mainMenu(playerBoard, computerBoard, computerBoardHidden);
                break;
        }
        return;
    }

    // This method only receives integer inputs, within the minimum and maximum range of the argument;
    // Returns a sentinel value of -1 otherwise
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

    // Allows you to press enter to continue; allows player to pace themselves in the interface.
    public static void enterToContinue() {
        Scanner input = new Scanner(System.in);
        System.out.println("Press enter to continue.");
        input.nextLine();
        return;
    }
}
