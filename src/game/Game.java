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

    public void playTurn(int row, int col){
        try{
            if(map.getCell(row,col) != Symbol.EMPTY){
                System.out.println("You cant place your symbol here!");
                return;
            }else{
                map.setCell(row, col,currentPlayer.getSymbol());
            }
            if (checkWin(currentPlayer) == true) {
                System.out.println(currentPlayer.getName() + " won!");
                gameWon = true;
                return;
            }
            // if(row == map.getMapSize() - 1 || col == map.getMapSize() - 1 ||
            // row == ){
            //     expandMap();
            // }
            round++;
            switchTurn();
        } catch (Exception e) {
            System.out.println("Something went wrong, please try again");
        }
    }

    public void switchTurn(){
        currentPlayer = players[round % players.length];
    }

    // public void expandMap(){
    //     map.expand();
    // }

    public boolean checkWin(Player currentPlayer){
        int n = map.getMapSize();

        //checks rows and columns
        for(int i = 0; i < n; i++){
            if (map.getCell(i, 0) == currentPlayer.getSymbol() &&
                map.getCell(i, 1) == currentPlayer.getSymbol() &&
                map.getCell(i, 2) == currentPlayer.getSymbol()&&
                map.getCell(i, 3) == currentPlayer.getSymbol())
                    return true;
            if (map.getCell(0, i) == currentPlayer.getSymbol() &&
                map.getCell(1, i) == currentPlayer.getSymbol() &&
                map.getCell(2, i) == currentPlayer.getSymbol()&&
                map.getCell(3, i) == currentPlayer.getSymbol())
                    return true;
        }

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
}
