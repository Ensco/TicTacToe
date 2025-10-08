import model.*;
import game.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Player p1 = new Player("Player 1", Symbol.X);
        Player p2 = new Player("Player 2", Symbol.O);

        Game game = new Game(p1,p2);

        while(!game.getGameState()){
            game.drawBoard();
            System.out.println("it's " + game.getCurrPlayer().getName() + " turn. Write your coordinates!");

            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();       

            game.playTurn(a, b);
            
            if (a == 9){
                game.setGameStateToWin();
            }
        }
        game.drawBoard();

    }

}
