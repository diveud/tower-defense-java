package demo;

import balloon.*;
import board.BoardLinear;
import game.GameManager;
import game.action.Action;
import player.Player;
import util.Position;
import util.Direction;
import util.listchooser.InteractiveListChooser;
import java.util.List;

public class MainBInteractive extends LivrableMainInteractive {

    private int nbPaths = 4;

    public static void main(String[] args) {
        MainBInteractive game = new MainBInteractive();
        if (args.length >= 3) {
            game.nbPaths = Integer.parseInt(args[2]);
        }
        game.startGame(args);1

    }

    @Override
    protected void initBoard(int width, int height) {
        this.board = new BoardLinear(width, height, this.nbPaths);
        this.player = new Player();
        this.board.setPlayer(this.player);
        this.manager = new GameManager(this.board, new InteractiveListChooser<Action>(), this.player);
    }

    @Override
    protected void spawnBalloons() {
        BoardLinear bl = (BoardLinear) this.board;
        List<Position> starts = bl.getPathStarts();
        List<Direction> directions = bl.getPathDirections();
        for (int i = 0; i < 15; i++) {
            int p = i % starts.size();
            this.board.addBalloon(new L2BlueBalloon(starts.get(p), 1.1 + (i * 0.5), directions.get(p)));
        }
    }
}