import model.*;
import game.*;
import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player p1 = new Player("Player 1", Symbol.X);
        Player p2 = new Player("Player 2", Symbol.O);

        GameState game = new GameState(p1,p2);
        WinChecker winChecker = new WinChecker();
        TurnManager turnManager = new TurnManager(game, winChecker);

        while(!game.getGameState()){
            game.renderMap();
            System.out.println("it's " + game.getCurrPlayer().getName() + " turn. Write your coordinates!");


            int a = sc.nextInt();
            int b = sc.nextInt();       

            turnManager.playTurn(a, b);
            
            if (a == 9){
                game.setGameStateToWin();
            }
        }
        game.renderMap();

        sc.close();

    }

}
