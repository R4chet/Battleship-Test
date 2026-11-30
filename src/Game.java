import java.util.Scanner;
import java.util.Arrays;

public class Game {
    public static void main(String[] args) {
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
        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];
        Board.copyBoard(emptyBoard, playerBoard);
        Board.copyBoard(emptyBoard, computerBoard);
        Utilities.mainMenu(playerBoard);
    }
}
