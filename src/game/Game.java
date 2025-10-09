package game;
import model.*;

/*Used to for game logic */
public class Game {

    Player player1;
    Player player2;
    Player currentPlayer;
    Map map;
    Player[] players = new Player[2];
    int round = 0;
    boolean gameWon = false;
    private static final int WIN_LENGTH = 4; //win condition, default is connect 4

    public Game(Player player1, Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.map = new Map();
        this.players = new Player[] {player1, player2};
        this.currentPlayer = players[round % 2];
    }

    public boolean getGameState(){
        return gameWon;
    }

    public void setGameStateToWin(){
        this.gameWon = true;
    }

    public void renderMap(){
        map.drawMap();
    }

    public Player getCurrPlayer(){
        return currentPlayer;
    }

    //Places symbol of current player and switches and updates turn.
    public void playTurn(int row, int col){
        Symbol sym = currentPlayer.getSymbol();
        try{
            if(map.getCell(row,col) != Symbol.EMPTY){
                System.out.println("You cant place your symbol here!");
                return;
            }else{
                map.placeSymbol(sym, row, col);
            }
            if (isGameWon(sym, row, col)) {
                System.out.println(currentPlayer.getName() + " won!");
                gameWon = true;
                return;
            }
            nextTurn();
        } catch (Exception e) {
            System.out.println("Something went wrong, please try again");
            System.err.println(e);
        }
    }

    public void nextTurn(){
        round++;
        currentPlayer = players[round % players.length];
    }
    public boolean isGameWon(Symbol sym,int row,int col){
        
        if( checkHorizontal(sym, row, col)||
        checkVertical(sym, row, col)||
        checkUpperLeftDiagonal(sym, row, col)||
        checkUpperRightDiagonal(sym, row, col))
            return true;

        return false;
    }

    private boolean checkUpperRightDiagonal(Symbol sym, int row, int col){
        int connectedCounter = 1;
        
        for(int offset = 1; offset <= WIN_LENGTH; offset++){
            //check upper-right diagonal until 4 positions or hits edge 
            int currentCol = col + offset;
            int currentRow = row - offset;
            if(currentCol > map.getMapCols() || currentRow < 0){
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

    private boolean checkUpperLeftDiagonal(Symbol sym, int row, int col){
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

    private boolean checkHorizontal(Symbol sym, int row, int col){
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

    private boolean checkVertical(Symbol sym, int row, int col){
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
