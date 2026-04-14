package game;
import board.Board;
import game.action.Action;

/**
 * Direct the game operations such as tower placement and evolution management, player's choices etc..
 * Use the Action Pattern and ListChooser interfaces.
 */
public class GameManager {
    private final Board board;
    private final ListChooser<Action> actionChooser;

    /**
     * Constructor for the GameManager.
     * * @param board The game board to manage.
     * @param actionChooser The selection strategy (Random or Interactive) for actions.
     */
    public GameManager(Board board, ListChooser<Action> actionChooser) {
        this.board = board;
        this.actionChooser = actionChooser;
    }
}
