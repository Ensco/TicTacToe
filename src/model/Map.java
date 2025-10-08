package model;
public class Map {
    private int size = 4;
    private Symbol [][] grid = new Symbol[size][size];

    public Map(){
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid.length; j++){
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public void setCell(int row, int col, Symbol symbol){
        grid[row][col] = symbol;
    }

    public Symbol getCell(int row, int col){
        return grid[row][col];
    }

    public int getMapSize(){
        return size;
    }

    public void drawMap(){
        for(int i = 0; i < grid.length; i++){
            System.out.println();
            for(int j = 0; j < grid.length; j++){
                Symbol cellValue = getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
        System.out.println();
    }
}
