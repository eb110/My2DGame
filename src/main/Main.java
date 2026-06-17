package src.main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("2D Adventure");

        //Game screen
        //GamePanel has extra configuration in our custom GamePanel class
        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        //sizes the window to the GamePanel size
        window.pack();

        //window will be displayed at the center of the screen
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.startGameThread();
    }
}
