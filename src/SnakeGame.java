import javax.swing.JFrame;

// Main class for the Snake game project.
// It just sets up the window and starts the game panel.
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

        // This helps the arrow keys work as soon as the window opens
        gamePanel.requestFocusInWindow();
    }
}
