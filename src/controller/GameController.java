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

    public Map getGameMap(){
        return game.getMap();
    }

    public Player getCurrentPlayer(){
        return game.getCurrPlayer();
    }

    public void playTurn(int row, int col){
       turnManager.playTurn(row, col); 
    }

    public void printError(String error){
        view.showError(error);
    }

    public void setGameToWon(){
        game.setGameToWon();
    }

    public void showMap(Map map){
        view.showMap(map);
    }
    
    public void showTurnInfo(String playerName){
        view.showTurnInfo(playerName);
    }

    public int scanValidInt(){
        int num = 0;
        boolean error = true;
        while(error){
            try{
                num = sc.nextInt(); 
                error = false;
            }catch(java.util.InputMismatchException e){
                printError("Invalid input. Enter a number.");
                sc.nextLine();
            }
        }
        return num;
    }

    public void startGame(){
        Map map = getGameMap();
        int userInputA = 0;
        int userInputB = 0;

        while(!game.getIsGameWon()){
            Player currentPlayer =  getCurrentPlayer();

            showMap(map);
            showTurnInfo(currentPlayer.getName());

            userInputA = scanValidInt();
            userInputB = scanValidInt();

            try{
            playTurn(userInputA, userInputB);
            } catch(IllegalArgumentException | IndexOutOfBoundsException e){
                printError(e.getMessage());
                continue;
            }
        }
        showMap(map);
        sc.close();
    }
    
}
