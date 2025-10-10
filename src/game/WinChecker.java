package game;

import model.Map;
import model.Symbol;

public class WinChecker {
    private static final int WIN_LENGTH = 4; //win condition, default is connect 4
    

     public boolean isGameWon(Symbol sym,int row,int col, Map map){
        
        if( checkHorizontal(sym, row, col, map)||
        checkVertical(sym, row, col, map)||
        checkUpperLeftDiagonal(sym, row, col, map)||
        checkUpperRightDiagonal(sym, row, col, map))
            return true;

        return false;
    }

    private boolean checkUpperRightDiagonal(Symbol sym, int row, int col, Map map){
        int connectedCounter = 1;
        
        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            //check upper-right diagonal until 4 positions or hits edge 
            int currentCol = col + offset;
            int currentRow = row - offset;
            if(currentCol >= map.getMapCols() || currentRow < 0){
                break;
            }
            if(map.getCell(currentRow, currentCol) == sym){
                connectedCounter++;
            }
        }

        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            //check lower-left diagonal until 4 positions or hits edge 
            int currentCol = col - offset;
            int currentRow = row + offset;
            if(currentCol < 0 || currentRow >= map.getMapRows()){
                break;
            }
            if(map.getCell(currentRow, currentCol) == sym){
                connectedCounter++;
            }
        }
        return connectedCounter >= WIN_LENGTH;
    }

    private boolean checkUpperLeftDiagonal(Symbol sym, int row, int col, Map map){
        int connectedCounter = 1;

        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            //check lower-right diagonal until 4 positions or hits edge 
            int currentCol = col + offset;
            int currentRow = row + offset;
            if(currentCol >= map.getMapCols() || currentRow >= map.getMapRows()){
                break;
            }
            if(map.getCell(currentRow, currentCol) == sym){
                connectedCounter++;
            }
        }

        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            //check upper-left diagonal until 4 positions or hits edge 
            int currentCol = col - offset;
            int currentRow = row - offset;
            if(currentCol < 0 || currentRow < 0){
                break;
            }
            if(map.getCell(currentRow, currentCol) == sym){
                connectedCounter++;
            }
        }
        return connectedCounter >= WIN_LENGTH;
    }

    private boolean checkHorizontal(Symbol sym, int row, int col, Map map){
        int connectedCounter = 1;
        // check down until 4 positions or hits edge
        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            int currentCol = col - offset;
            if(currentCol < 0){
                break;
            }
            if(map.getCell(row,currentCol) == sym){
                 connectedCounter++;
            } else break;
        }
        // check right until 4 positions or hits edge
        for(int offset = 1 ; offset <= WIN_LENGTH; offset++){
            int currentCol = col + offset;
            if(currentCol >= map.getMapCols()){
                break;
            }
            if(map.getCell(row,currentCol) == sym){ 
                connectedCounter++;
            } else break;
        }

        return connectedCounter >= WIN_LENGTH;
    }

    private boolean checkVertical(Symbol sym, int row, int col, Map map){
        int connectedCounter = 1;

        // check up until 4 positions or hits edge
        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            int currentRow = row - offset;
            if(currentRow < 0){ 
                break;
            }
            if(map.getCell(currentRow,col) == sym){
                 connectedCounter++;
            } else break;
        }

        // check down until 4 positions or hits edge
        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            int currentRow = row + offset;
            if(currentRow >= map.getMapRows()){
                break;
            }
            if(map.getCell(currentRow,col) == sym){
                 connectedCounter++;
            } else break;
        }
        return connectedCounter >= WIN_LENGTH;
    }


}
