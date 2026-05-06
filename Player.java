//Ioanna Sakellariou 5125
import java.util.Scanner;
public class Player {
    private String name;
    private int score;
    
    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public boolean play(MineField minefield) {
        Scanner scanner = new Scanner(System.in);
        System.out.println( "Player " + name + ", give the cordinates for a cell to open: ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();
        Cell cell = minefield.getCell(row, col);
        while(cell.isOpen()) {
            System.out.println("This cell is already opened. "+"Player " + name + " choose another cell.");
            row = scanner.nextInt();
            col = scanner.nextInt();
            cell = minefield.getCell(row, col);
        }
        cell.open();
        if (cell.containsMine()) {
            score++;
            System.out.println("You found a mine!");
            return true;
        }
        return false;
    }

    public void printStatus() {
        System.out.println("Player " + name + ": " + score + " mines found");
    }

    public String getName() {
        return name;
    }
    
    public int getScore() {
        return score;
    }
}
