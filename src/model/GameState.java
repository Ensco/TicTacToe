package model;

/*Used for containing game state*/
public class GameState {

    Player player1;
    Player player2;
    Player currentPlayer;
    Player[] players = new Player[2];
    
    Map map;
    int round = 0;
    boolean isGameWon = false;
   
    public GameState(Player player1, Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.players = new Player[] {player1, player2};
        this.currentPlayer = players[round % players.length];
        
        this.map = new Map();

    }

    public boolean getIsGameWon(){
        return isGameWon;
    }

    public void setGameToWon(){
        this.isGameWon = true;
    }

    public void renderMap(){
        map.drawMap();
    }

    public Player getCurrPlayer(){
        return currentPlayer;
    }

    public Map getMap(){
        return map;
    }

    public void nextTurn(){
        round++;
        currentPlayer = players[round % players.length];
    }
   
}
