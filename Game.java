//Ioanna Sakellariou 5125
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give the board size: ");
        int size = scanner.nextInt();

        System.out.println("Give the number of mines: ");
        int numMines = scanner.nextInt();

        System.out.println("Give the names of the players: ");
        String player1Name = scanner.next();
        String player2Name = scanner.next();

        MineSweeper mineSweeper = new MineSweeper(size, numMines, player1Name, player2Name);
        mineSweeper.play(numMines);

    }
    
}