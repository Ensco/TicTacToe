package model;
import java.util.ArrayList;
public class Map {
    private int size = 4;
    //private Symbol [][] grid = new Symbol[size][size];

    private ArrayList<ArrayList<Symbol>> grid = new ArrayList<>();

    public Map(){
        for(int i = 0; i < size; i++){
            ArrayList<Symbol> row = new ArrayList<>();
            for(int j = 0; j < size; j++){
                row.add(Symbol.EMPTY);
            }
            grid.add(row);
        }
    }

    public void setCell(int row, int col, Symbol symbol){
        grid.get(row).set(col,symbol);
    }

    public Symbol getCell(int row, int col){
        return grid.get(row).get(col);
    }

    public int getMapSize(){
        return size;
    }

    public void drawMap(){
        for(int i = 0; i < size; i++){
            System.out.println();
            for(int j = 0; j < size; j++){
                Symbol cellValue = getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
        System.out.println();
    }
}
