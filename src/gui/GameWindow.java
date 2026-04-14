package demo;

import board.*;
import javax.swing.*;

public class GameWindow {

    public void start(Board board) {

        // The invokeLater method schedules a Runnable 
        // to be processed on the event dispatching thread
        // https://docs.oracle.com/javase/8/docs/api/javax/swing/package-summary.html
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // Creating instance of JFrame
                JFrame frame = new JFrame();

                // making the frame able to close
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                // 600 width and 400 height
                frame.setSize(600, 400);

                // making the frame visible
                frame.setVisible(true);
            }
        });
    }
}