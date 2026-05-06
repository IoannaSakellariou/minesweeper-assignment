//Ioanna Sakellariou 5125
import java.util.ArrayList;

public class Cell {
    private int row;
    private int column;
    private boolean containsMine;
    private boolean isOpen;
    private int neighborMines; //counter
    private ArrayList<Cell> neighborCells = new ArrayList<Cell>();

    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        this.containsMine = false;
        this.isOpen = false;
        this.neighborMines = 0;
        
    }

    public void addNeighbor(Cell neighbor) {
        neighbor.neighborCells.add(this);
    }

    public void addMine() {  
        this.containsMine = true;
        for (Cell neighbor : this.neighborCells) {
            if (!neighbor.containsMine) {
                neighbor.neighborMines++;           
            }
        }
    }

    public void open() {
        this.isOpen = true;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public boolean containsMine() {
        return this.containsMine;
    }

    @Override
    public String toString() {
        if (!this.isOpen) {
            return "-";
        } else if (this.isOpen && this.containsMine) {
            return "*";
        }else {
            return Integer.toString(neighborMines); //returns number of mines in neighboring cells
        }
    }  
}

