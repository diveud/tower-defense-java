package demo;

import balloon.*;
import board.BoardRandom;
import game.GameManager;
import game.action.Action;
import player.Player;
import util.Position;
import util.listchooser.InteractiveListChooser;

public class MainAInteractive extends LivrableMainInteractive {

    public static void main(String[] args) {
        new MainAInteractive().startGame(args);
    }

    @Override
    protected void initBoard(int width, int height) {
        BoardRandom br = new BoardRandom(width, height);
        this.board = br;
        this.player = new Player();
        this.board.setPlayer(this.player);
        this.manager = new GameManager(this.board, new InteractiveListChooser<Action>(), this.player);

        if (br.getPath().isEmpty()) {
            System.out.println("Erreur : Pas de chemin généré !");
            System.exit(1);
        }
    }

    @Override
    protected void spawnBalloons() {
        BoardRandom br = (BoardRandom) this.board;
        Position startPos = br.getPath().get(0);
        for (int i = 0; i < 15; i++) {
            double speed = 1.1 + (i * 0.5);
            this.board.addBalloon(new L2BlueBalloon(startPos, speed));
        }
    }
}