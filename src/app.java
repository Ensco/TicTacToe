import model.*;
import view.ConsoleView;
import controller.GameController;
import game.*;
public class app {
    public static void main(String[] args) {

        Player p1 = new Player("Player 1", Symbol.X);
        Player p2 = new Player("Player 2", Symbol.O);

        GameState game = new GameState(p1,p2);
        WinChecker winChecker = new WinChecker();
        TurnManager turnManager = new TurnManager(game, winChecker);

        ConsoleView view = new ConsoleView();
        GameController controller = new GameController(game, turnManager, view);

        controller.startGame();

    }

}
