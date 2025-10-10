package game;
import model.*;

/*Used to for game logic */
public class Game {

    Player player1;
    Player player2;
    Player currentPlayer;
    Player[] players = new Player[2];
    
    Map map;
    WinChecker winChecker;

    int round = 0;
    boolean gameWon = false;
   
    public Game(Player player1, Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.players = new Player[] {player1, player2};
        this.currentPlayer = players[round % players.length];
        
        this.map = new Map();
        this.winChecker = new WinChecker();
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
            if (winChecker.isGameWon(sym, row, col, map)) {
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
   
}
