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

    //checks if the intended coordinates is at the edge of map and expands if so.
    public void expandIfNeeded(int row, int col){
        int lastRow = grid.size() - 1;
        int lastCol = grid.get(0).size() - 1;

        // Only expand if the cell is exactly on an edge
        if (row == 0){ 
            expandUp();
        } else if (row == lastRow) expandDown();

        if (col == 0){ 
            expandLeft();
        }else if (col == lastCol) expandRight();
    }

    public void setCell(int row, int col, Symbol symbol){
        grid.get(row).set(col,symbol);
    }

    //places symbol and expands if needed
    public void placeSymbol(Symbol symbol, int row, int col){
        int lastRow = grid.size() - 1;
        int lastCol = grid.get(0).size() - 1;

        if (row < 0 || row > lastRow || col < 0 || col > lastCol) {
            throw new IndexOutOfBoundsException("Target cell is outside the grid.");
        }
        
        setCell(row, col, symbol);
        expandIfNeeded(row, col);
    }

    public Symbol getCell(int row, int col){
        int lastRow = grid.size() - 1;
        int lastCol = grid.get(0).size() - 1;

        if (row < 0 || row > lastRow || col < 0 || col > lastCol) {
            return Symbol.EMPTY;
        }
        return grid.get(row).get(col);
    }

    public int getMapRows(){
        return grid.size();
    }

    public int getMapCols(){
        return grid.get(0).size();
    }

    public void drawMap(){
        for(int i = 0; i < grid.size(); i++){
            System.out.println();
            for(int j = 0; j < grid.get(0).size(); j++){
                Symbol cellValue = getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
        System.out.println();
    }
}
