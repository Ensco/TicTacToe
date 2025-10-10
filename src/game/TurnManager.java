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
        if(map.getCell(row,col) != Symbol.EMPTY){
            System.err.println("You cant place your symbol here!");
            return;
        }

        //Place symbol
        try{
            map.placeSymbol(sym, row, col);
        } catch (IndexOutOfBoundsException e) {
            System.err.println("Invalid move! Outside the grid");
            return;
        }

        //Check for win
        if(winChecker.isGameWon(sym, row, col, map)) {
            System.out.println(currentPlayer.getName() + " won!");
            game.setGameToWon();
            return;
        }

        game.nextTurn();
    }
}
