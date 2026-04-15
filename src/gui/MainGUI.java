package gui;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardRandom;
import player.Player;
import util.Position;

import java.util.Random;

public class MainGUI {

    public static void main(String[] args) {
    
        int width = 15;
        int height = 10;
        BoardRandom board = new BoardRandom(width, height);
        Player player = new Player(1000, 20);
        board.setPlayer(player);

        if (!board.getPath().isEmpty()) {
            Position startPos = board.getPath().get(0);
            Random rand = new Random();
            
            for (int i = 0; i < 5; i++) {
                double speed = 0.2 + rand.nextDouble() * 0.5;
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0: b = new L1RedBalloon(startPos, speed); break;
                    case 1: b = new L2BlueBalloon(startPos, speed); break;
                    default: b = new L4GreenBalloon(startPos, speed); break;
                }
                board.addBalloon(b);
            }
        }

        GameWindow window = new GameWindow(board, player);
        window.startGameLoop(100);
    }
}