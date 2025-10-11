package controller;
import java.util.Scanner;

import game.TurnManager;
import model.*;
import view.*;
public class GameController {
    private final GameState game;
    private final TurnManager turnManager;
    private final ConsoleView view;
    private final Scanner sc;

    public GameController(GameState gameState, TurnManager turnManager, ConsoleView view) {
        this.game = gameState;
        this.turnManager = turnManager;
        this.view = view;
        this.sc = new Scanner(System.in);
    }

    public void startGame(){
        Map map = game.getMap();

        while(!game.getIsGameWon()){
            Player currentPlayer =  game.getCurrPlayer();

            view.showMap(map);
            view.showTurnInfo(currentPlayer.getName());;

            int a = sc.nextInt();
            int b = sc.nextInt();       

            try{
            turnManager.playTurn(a, b);
            } catch(Exception e){
                view.showError(e.getMessage());
                continue;
            }
            
            if (a == 9){
                game.setGameToWon();
            }
        }
        view.showMap(map);
        sc.close();

    }
    
}
