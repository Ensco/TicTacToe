package game;

import model.*;

public class TurnManager {
    GameState game;
    WinChecker winChecker;
    
    public TurnManager(GameState game, WinChecker winChecker){
        this.game = game;
        this.winChecker = winChecker;
    }

    //Places symbol of current player and switches and updates turn.
    public void playTurn(int row, int col){
        Player currentPlayer = game.getCurrPlayer();
        Map map = game.getMap();
        Symbol sym = currentPlayer.getSymbol();

        //Check if move is valid
        if(map.getCell(row,col) != Symbol.E){
            throw new IllegalArgumentException("Spot is already occupied");
        }

        //Place symbol
        try{
            map.placeSymbol(sym, row, col);
        } catch (IndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException("Invalid move! Outside the grid");
        }

        //Check for win
        if(winChecker.isGameWon(sym, row, col, map)) {
            game.setGameToWon();
        } else{game.nextTurn();}
    }
}
