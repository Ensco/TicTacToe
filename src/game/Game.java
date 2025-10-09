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

    public void drawBoard(){
        map.drawMap();
    }

    public Player getCurrPlayer(){
        return currentPlayer;
    }

    //Places symbol of current player and switches and updates turn.
    public void playTurn(int row, int col){
        try{
            if(map.getCell(row,col) != Symbol.EMPTY){
                System.out.println("You cant place your symbol here!");
                return;
            }else{
                map.placeSymbol(row, col,currentPlayer.getSymbol());
            }
            if (isGameWon(currentPlayer, row, col)) {
                System.out.println(currentPlayer.getName() + " won!");
                gameWon = true;
                return;
            }
            round++;
            switchTurn();
        } catch (Exception e) {
            System.out.println("Something went wrong, please try again");
        }
    }

    public void switchTurn(){
        currentPlayer = players[round % players.length];
    }
    public boolean isGameWon(Player currentPlayer,int row,int col){
        
        if( checkHorizontal(currentPlayer, row, col)||
        checkVertical(currentPlayer, row, col))
            return true;

        //checks diagonals
        if (map.getCell(0, 0) == currentPlayer.getSymbol() &&
            map.getCell(1, 1) == currentPlayer.getSymbol() &&
            map.getCell(2, 2) == currentPlayer.getSymbol()&&
            map.getCell(3, 3) == currentPlayer.getSymbol())
                return true;

        if (map.getCell(0, 3) == currentPlayer.getSymbol() &&
            map.getCell(1, 2) == currentPlayer.getSymbol() &&
            map.getCell(2, 1) == currentPlayer.getSymbol()&&
            map.getCell(3, 0) == currentPlayer.getSymbol())
                    return true;
        

        return false;
    }

    private boolean checkHorizontal(Player player, int row, int col){
        int connectedCounter = 1;
        // check down until 4 positions or hits edge
        for(int offset = 1; offset <= 4; offset++){
            int currentCol = col - offset;
            if(currentCol < 0){
                break;
            }
            if(map.getCell(row,currentCol) == player.getSymbol()){
                 connectedCounter++;
            } else break;
        }
        // check right until 4 positions or hits edge
        for(int offset = 1 ; offset <= 4; offset++){
            int currentCol = col + offset;
            if(currentCol > map.getMapCols()){
                break;
            }
            if(map.getCell(row,currentCol) == player.getSymbol()){ 
                connectedCounter++;
            } else break;
        }

        return connectedCounter >= 4;
    }

    private boolean checkVertical(Player player, int row, int col){
        Symbol sym = player.getSymbol();
        int connectedCounter = 1;

        // check up until 4 positions or hits edge
        for(int offset = 1; offset <= 4; offset++){
            int currentRow = row - offset;
            if(currentRow < 0){ 
                break;
            }
            if(map.getCell(currentRow,col) == sym){
                 connectedCounter++;
            } else break;
        }

        // check down until 4 positions or hits edge
        for(int offset = 1; offset <= 4; offset++){
            int currentRow = row + offset;
            if(currentRow >= map.getMapRows()){
                break;
            }
            if(map.getCell(currentRow,col) == sym){
                 connectedCounter++;
            } else break;
        }
        return connectedCounter >= 4;
    }
}
