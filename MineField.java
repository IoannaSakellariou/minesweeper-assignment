//Ioanna Sakellariou 5125
import java.util.Random;

public class MineField{
    private int size;
    private int numMines;
    private Cell[][] cells;

    public MineField(int size, int numMines) {
        this.size = size;
        this.numMines = numMines;
        this.cells = new Cell[size][size];
        initializeCells();
        initializeMines();
    }

    public void initializeCells() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = new Cell(row, col);
               cells[row][col] = cell;

                if (row > 0) {
                    Cell neighbor = cells[row - 1][col];
                    cell.addNeighbor(neighbor);
                    neighbor.addNeighbor(cell);
                }
                if (col > 0) {
                    Cell neighbor = cells[row][col - 1];
                    cell.addNeighbor(neighbor);
                    neighbor.addNeighbor(cell);
                }
                if (row > 0 && col > 0) {
                    Cell neighbor = cells[row - 1][col - 1];
                    cell.addNeighbor(neighbor);
                    neighbor.addNeighbor(cell);
                }
                if (row > 0 && col < size - 1) {
                    Cell neighbor = cells[row - 1][col + 1];
                    cell.addNeighbor(neighbor);
                    neighbor.addNeighbor(cell);
                }
            }
        }
    }


    public void initializeMines() {
        Random rand = new Random();
        int minesPlaced = 0;
        while (minesPlaced < numMines) {
            int row = rand.nextInt(size);
            int col = rand.nextInt(size);
            Cell cell = cells[row][col];
            if (!cell.containsMine()) {
                cell.addMine();
                minesPlaced++;
            }
        }
        
    }

    public Cell getCell(int row, int column) {
        if (row < 0 || row >= size || column < 0 || column >= size) {
            return null;
        }
        return cells[row][column];
    }

    public void print() {
        System.out.print("\t");
        for (int column = 0; column < size; column++) {
            System.out.print(column + "  ");
        }
        System.out.println();
        System.out.println();
        for (int row = 0; row < size; row++) {
            System.out.print(row + "\t");
            for (int column = 0; column < size; column++) {
                System.out.print(cells[row][column].toString() + "  ");
            }
            System.out.println();
        }
    }

    public int getSize(){
        return size;
    }

    public static void main(String[] args) {
        Random rand = new Random();
        rand.setSeed(2023);
        MineField mineField = new MineField(10, 20);

        for (int row = 0; row < mineField.getSize() ; row++) {
            for (int col = 0; col < mineField.getSize(); col++) {
                mineField.cells[row][col].open();
            }
        }
        mineField.print();
    }
    
}

