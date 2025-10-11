package view;

import model.Map;
import model.Symbol;


public class ConsoleView {

    public void showWinner(String winningPlayer){
            System.out.println(winningPlayer + "won!");
    }


    public void showMap(Map grid){

        for(int i = 0; i < grid.getMapRows(); i++){
            System.out.println();
            for(int j = 0; j < grid.getMapCols(); j++){
                Symbol cellValue = grid.getCell(i,j);
                System.out.print(cellValue + " ");
            }
        }
        System.out.println();
    }

    public void showTurnInfo(String currentPlayerName){
        System.out.println("it's " + currentPlayerName + " turn. Write your coordinates!");
    }

    public void showError(String error){
        System.err.println(error);
    }
    
}
