package model;
import java.util.ArrayList;
public class Map {
    private int initialSize = 4;
    private ArrayList<ArrayList<Symbol>> grid = new ArrayList<>();

    public Map(){
        for(int i = 0; i < initialSize; i++){
            ArrayList<Symbol> row = new ArrayList<>();
            for(int j = 0; j < initialSize; j++){
                row.add(Symbol.EMPTY);
            }
            grid.add(row);
        }
    }

    // public void expandMap(){
    //     size++;
    //     for(ArrayList<Symbol> row :grid){
    //         row.add(Symbol.EMPTY);
    //     }

    //     ArrayList<Symbol> newRow = new ArrayList<>();
    //     for (int j = 0; j < size; j++) {
    //         newRow.add(Symbol.EMPTY);
    //     }
    //     grid.add(newRow);
    // }

    private void expandUp(){
        int cols = grid.get(0).size();
        ArrayList<Symbol> newRow = new ArrayList<>();
        for (int i = 0; i < cols; i++) newRow.add(Symbol.EMPTY);
        grid.add(0, newRow);
    }

    private void expandDown(){
        int cols = grid.get(0).size();
        ArrayList<Symbol> newRow = new ArrayList<>();
        for (int i = 0; i < cols; i++) newRow.add(Symbol.EMPTY);
        grid.add(newRow);
    }

    private void expandLeft(){
        for (ArrayList<Symbol> row : grid) {
            row.add(0, Symbol.EMPTY);
        }
    }

    private void expandRight(){
        for (ArrayList<Symbol> row : grid) {
            row.add(Symbol.EMPTY);
        }
    }

    public void expand(int row, int col){
        int lastRow = grid.size() - 1;
        int lastCol = grid.get(0).size() - 1;

        // Only expand if the cell is exactly on an edge
        if (row == 0){ 
        expandUp();
        row++;
        } else if (row == lastRow) expandDown();

        if (col == 0){ 
            expandLeft();
            col++;
        }else if (col == lastCol) expandRight();
    }

    public void setCell(int row, int col, Symbol symbol){
        int lastRow = grid.size() - 1;
        int lastCol = grid.get(0).size() - 1;

        if (row < 0 || row > lastRow || col < 0 || col > lastCol) {
            throw new IndexOutOfBoundsException("Target cell is outside the grid.");
        }

        expand(row, col);

        //sets the cell to intended vale
        grid.get(row).set(col,symbol);
    }

    public Symbol getCell(int row, int col){
        return grid.get(row).get(col);
    }

    public int getMapSize(){
        return grid.size();
    }

    public void drawMap(){
        for(int i = 0; i < grid.size(); i++){
            System.out.println();
            for(int j = 0; j < grid.size(); j++){
                Symbol cellValue = getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
        System.out.println();
    }
}
