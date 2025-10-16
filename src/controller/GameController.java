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

    public int scanValidInt(){
        int num = 0;
        boolean error = true;
        while(error){
            try{
                num = sc.nextInt(); 
                error = false;
            }catch(java.util.InputMismatchException e){
                view.showError("Invalid input. Enter a number.");
                sc.nextLine();
            }
        }
        return num;
    }

    public void startGame(){
        Map map = game.getMap();
        int userInputA = 0;
        int userInputB = 0;

        while(!game.getIsGameWon()){
            Player currentPlayer =  game.getCurrPlayer();

            view.showMap(map);
            view.showTurnInfo(currentPlayer.getName());

            userInputA = scanValidInt();
            userInputB = scanValidInt();

            try{
            turnManager.playTurn(userInputA, userInputB);
            } catch(IllegalArgumentException | IndexOutOfBoundsException e){
                view.showError(e.getMessage());
                continue;
            }
        }
        view.showMap(map);
        sc.close();
    }
    
}
