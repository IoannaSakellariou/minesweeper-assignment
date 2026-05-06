//Ioanna Sakellariou 5125
import java.util.Scanner;

public class MineSweeper {
    private MineField minefield;
    private Player player1;
    private Player player2;

    public MineSweeper(int size, int numMines, String player1Name, String player2Name) {
        this.minefield = new MineField(size, numMines);
        this.player1 = new Player(player1Name);
        this.player2 = new Player(player2Name);
    }

    public void play(int numMines) {
        int minesFound = 0;
        minefield.print();
        System.out.println();
         
        while (minesFound < numMines) {
            if(player1.play(minefield)){ 
                minesFound++;
                System.out.println();
            }printGameStats(minesFound, numMines);
            if(minesFound == numMines){
                break;
            }if(player2.play(minefield)){
                minesFound++;
                System.out.println();
            }printGameStats(minesFound, numMines);
        } 
    }

    public void printGameStats(int minesFound, int numMines) {
        int minesHidden = numMines - minesFound;
        minefield.print();
        System.out.println("Mines found: " + minesFound + ", Mines left: " + minesHidden);
        player1.printStatus();
        player2.printStatus();

        if (minesFound == numMines){
            System.out.println("All mines have been found. Game over!");
            if (player1.getScore() > player2.getScore()) {
                System.out.println("Player " + player1.getName() + " wins!");
            }else if (player2.getScore() > player1.getScore()) {
                System.out.println("Player " + player2.getName() + " wins!");
            }else {
                System.out.println("It's a tie!");
            }
        }
    }
}
