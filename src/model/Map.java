package model;
public class Map {
    private Symbol [][] grid = new Symbol[3][3];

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

    public void drawMap(){
        for(int i = 0; i < grid.length; i++){
            System.out.println();
            for(int j = 0; j < grid.length; j++){
                Symbol cellValue = getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
    }
}
