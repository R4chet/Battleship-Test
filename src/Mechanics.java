import java.util.Scanner;
import java.util.Arrays;

public class Mechanics {
    // This method allows the player to target spaces on the opponent's board.
    public static void artillery(char[][] trueBoard, char[][] hiddenBoard){
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("                  Enter the coordinates of the space you are attacking.");
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("Artillery shells are guaranteed to hit, if the targeted space contains an enemy ship. It \nalso gives information on where the enemy isn't if you missed.");
        Board.printBoard(hiddenBoard);
        int x;
        int y;
        do {
            System.out.print(  "X: ");
            x = Utilities.inputChoice(0, 9);
        } while (x == -1);
        
        do {
            System.out.print(  "Y: ");
            y = Utilities.inputChoice(0, 9);
        } while (y == -1);
        
        if(trueBoard[y][x] == '#') {
            System.out.println("Successful hit! You've managed to damage one of the opponent's ships.");
            trueBoard[y][x] = 'X';
            hiddenBoard[y][x] = 'X';
        } else if (trueBoard[y][x] == '.') {
            System.out.println("You missed! Better luck next time.");
            trueBoard[y][x] = 'o';
            hiddenBoard[y][x] = 'o';
        } else if (trueBoard[y][x] == 'o' || trueBoard[y][x] == 'X') {
            System.out.println("This space has already been targeted previously. Please enter a different coordinate.");
            artillery(trueBoard, hiddenBoard);
            return;
        }
        return;
    }
    
    // This method allows the player to target the first ship part along the y-axis they choose.
    public static void torpedoLaunch(char[][] board, char[][] hiddenBoard) {
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("                  Enter the coordinates of the region you are launching from.");
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("Torpedoes launch from any position in the x-axis, and have a chance to miss targets. They \nalso have a chance to explode against debris.");
        Board.printBoard(hiddenBoard);
        int count = 0;
        int x;
        int y = board.length-1;
        int i = 0;
        int coinFlip = (int)(Math.random()*2) + 1; 
        System.out.println("[[Torpedo]]");
        System.out.print("X: ");
        do {
            x = Utilities.inputChoice(0, board.length);
        } while (x == -1);

        while (i <= y) {
            if (board[y-i][x] == 'X') {
                if (coinFlip < 1.75) {
                    System.out.println("Torpedo has crashed against debris.");
                    break;
                }
            } else if (board[y - i][x] == '#' && (int)(Math.random()*2) + 1 > 1.10) {
                board[y-i][x] = 'X';
                hiddenBoard[y-i][x] = 'X';
                System.out.println("Torpedo has hit an enemy vessel.");
                count++;
                break;
            } 
            i++;
        }

        if (count == 0) 
            System.out.println("The torpedo failed to hit targets.");
        return;
    }
    
    // This method allows the player to target ships within a 3x3 space with an 80% chance of success per tile.
    public static void clusterBomb (char[][] board, char[][] hiddenBoard) {
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("                  Enter the coordinates of the region you are attacking.");
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("Cluster bombs have a chance to damage targets in a 3x3 area, but does not give away \npositions of missed targets. ");
        Board.printBoard(hiddenBoard);
        int x;
        int y;
        int count = 0;
        System.out.print("X: ");
        do {
            x = Utilities.inputChoice(1, board.length - 2);
        } while (x == -1);
        System.out.print("Y: ");
        do {
            y = Utilities.inputChoice(1, board.length - 2);
        } while (y == -1);

        x -= 1;
        y -= 1;

        for (int i = y; i <= y + 2; i++) {
            for (int j = x; j <= x + 2; j++) {
                if (board[i][j] == '#' && Math.random() > 0.20) {
                    board[i][j] = 'X';
                    hiddenBoard[i][j] = 'X';
                    count++;
                }
            }
        }

        if (count > 0) {
            System.out.println("The Clusterbomb successfully damanged " + count + " target(s).");
        } else {
            System.out.println("The Clusterbomb failed to damage any targets.");
        }
    }
    
    // This method allows the computer to target spaces on the player's board.
    public static void artilleryRandom(char[][] board) {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("===========================================================================================");
        System.out.println("                                   [[Opponent's Turn]]");
        System.out.println("===========================================================================================");
        System.out.println("The Opponent uses an Artillery Shell");
        int x;
        int y;
        do {
            x = (int)(Math.random()*board.length);
        } while (x == -1);
        
        do {
            y = (int)(Math.random()*board.length);
        } while (y == -1);
        
        if(board[y][x] == '#') {
            System.out.println("The Opponent successfully hit your ship at (" + x + ", " + y + ")");
            board[y][x] = 'X';
        } else if (board[y][x] == '.') {
            System.out.println("Your opponent missed.");
            board[y][x] = 'o';
        } else if (board[y][x] == 'o') {
            artilleryRandom(board);
        }

        System.out.println("\n[[Preview of your board]]");
        Board.printBoard(board);
        return;
    }

    // This method allows the computer to target the first ship part along the y-axis they choose.
    public static void torpedoLaunchRandom(char[][] board) {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("===========================================================================================");
        System.out.println("                                   [[Opponent's Turn]]");
        System.out.println("===========================================================================================");
        System.out.println("The Opponent uses a Torpedo");
        int count = 0;
        int x = (int)(Math.random() * board.length);
        int y = board.length-1;
        int i = 0;
        int coinFlip = (int)(Math.random()*2) + 1; 

        while (i <= y) {
            if (board[y-i][x] == 'X') {
                if (coinFlip < 1.75) {
                    System.out.println("The opponent's Torpedo has crashed against debris.");
                    break;
                }
            } else if (board[y - i][x] == '#' && (int)(Math.random()*2) + 1 > 1.10) {
                board[y-i][x] = 'X';
                System.out.println("The opponent's Torpedo has hit an allied vessel.");
                count++;
                break;
            } 
            i++;
        }

        if (count == 0) 
            System.out.println("The enemy's Torpedo failed to hit allied vessels.");
        return;
    }

    // This method allows the player to target ships within a 3x3 space with an 80% chance of success per tile.
    public static void clusterBombRandom (char[][] board) {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("===========================================================================================");
        System.out.println("                                   [[Opponent's Turn]]");
        System.out.println("===========================================================================================");
        System.out.println("The Opponent uses a Clusterbomb");
        int x = (int)(Math.random()*(board.length-2)+1);
        int y = (int)(Math.random()*(board.length-2)+1);
        int count = 0;

        x -= 1;
        y -= 1;

        for (int i = y; i <= y + 2; i++) {
            for (int j = x; j <= x + 2; j++) {
                if (board[i][j] == '#' && Math.random() > 0.20) {
                    board[i][j] = 'X';
                    count++;
                }
            }
        }

        if (count > 0) {
            System.out.println("The opponent's Clusterbomb damanged " + count + " allied vessel(s).");
        } else {
            System.out.println("The opponen's Clusterbomb failed to damage any targets.");
        }
    }

}
