package gui;

import player.Player;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

/**
 * Player info (lives, waves, money)
 *
 * Based on:
 * https://docs.oracle.com/javase/tutorial/uiswing/examples/components/LabelDemoProject/src/components/LabelDemo.java
 * https://www.jmdoudoux.fr/java/dej/chap-swing.htm
 */
public class InfoPanel extends JPanel {

    // Labels updated each tick
    private final JLabel moneyLabel;
    private final JLabel livesLabel;
    private final JLabel waveLabel;

    /**
     * creates a sing with player info
     * @param player player's info
     */
    public InfoPanel(Player player) {

        setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        setBackground(new Color(10, 20, 30));

        // font init
        Font infoFont = new Font("Arial", Font.BOLD, 16);

        moneyLabel = new JLabel("Argent : " + player.getMoney());
        moneyLabel.setFont(infoFont);
        moneyLabel.setForeground(Color.YELLOW);

        livesLabel = new JLabel("Vies : " + player.getLives());
        livesLabel.setFont(infoFont);
        livesLabel.setForeground(Color.RED);

        waveLabel = new JLabel("Manche : 1");
        waveLabel.setFont(infoFont);
        waveLabel.setForeground(Color.CYAN);

        // Add labels to the panel
        add(moneyLabel);
        add(livesLabel);
        add(waveLabel);

        
        setBorder(new EmptyBorder(5, 10, 5, 10));
    }

}