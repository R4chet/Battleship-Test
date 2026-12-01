import java.util.Scanner;
import java.util.Arrays;

public class Mechanics {
    public static void targetOpponentSpace(char[][] trueBoard, char[][] hiddenBoard){
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.println("                  Enter the coordinates of the space you are attacking.");
        System.out.println("-------------------------------------------------------------------------------------------");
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
            targetOpponentSpace(trueBoard, hiddenBoard);
            return;
        }
        System.out.println("\n[[Preview of Oppenent's board]]");
        Board.printBoard(hiddenBoard);
        Utilities.enterToContinue();
        return;
    }

    public static void targetRandom(char[][] board) {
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
            targetRandom(board);
        }

        System.out.println("\n[[Preview of your board]]");
        Board.printBoard(board);
        return;
    }

    public static void targetNext(int coordinates) {

    }

    public static void computerTargetAlgorithm(char[][] board, int compressedCoordinates, boolean hit) {
        if (hit) {
            targetNext(compressedCoordinates);
        } else {
            targetRandom(board);
        }
        Utilities.enterToContinue();
        return;
    }
}
