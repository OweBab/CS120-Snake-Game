import javax.swing.JFrame;

/**
 * SnakeGame is the main entry point for the CS 120 Snake Game project.
 * It creates the game window and adds the game panel.
 */
public class SnakeGame {

    public static void main(String[] args) {
        JFrame frame = new JFrame("CS120 Snake Game");
        GamePanel gamePanel = new GamePanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(gamePanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Make sure the panel has focus so arrow keys work right away
        gamePanel.requestFocusInWindow();
    }
}
