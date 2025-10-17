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

    private int scanValidInt(){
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
        while(!game.getIsGameWon()){
            try{
            playSingleTurn();
            } catch(Exception e){continue;}
        }
       endGame();
    }

    private void playSingleTurn(){
            
        Player currentPlayer =  game.getCurrPlayer();

        view.showMap(game.getMap());
        view.showTurnInfo(currentPlayer.getName());

        int userInputA = scanValidInt();
        int userInputB = scanValidInt();

        try{
        turnManager.playTurn(userInputA, userInputB);
        } catch(IllegalArgumentException | IndexOutOfBoundsException e){
            view.showError(e.getMessage());
        }
    }

    private void endGame(){

        view.showMap(game.getMap());
        view.showWinner(game.getCurrPlayer().getName());
        sc.close();

    }
    
}
