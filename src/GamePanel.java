import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.Timer;

// This panel handles most of the game: drawing, movement, and key input.
// For this first version, it just shows a snake that you can move around.
public class GamePanel extends JPanel implements ActionListener {

    // Board size settings
    public static final int TILE_SIZE = 25;
    public static final int BOARD_COLUMNS = 20;
    public static final int BOARD_ROWS = 20;
    public static final int PANEL_WIDTH = TILE_SIZE * BOARD_COLUMNS;
    public static final int PANEL_HEIGHT = TILE_SIZE * BOARD_ROWS;

    // How fast the snake moves (lower number = faster)
    private static final int TIMER_DELAY = 150;

    // The snake is a list of points. Index 0 is the head.
    private List<Point> snake;
    private String direction;
    private Timer timer;

    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new SnakeKeyAdapter());

        setupGame();

        // The timer makes the snake move every TIMER_DELAY milliseconds
        timer = new Timer(TIMER_DELAY, this);
        timer.start();
    }

    // Sets up the snake in the middle of the board
    private void setupGame() {
        snake = new ArrayList<Point>();

        int startRow = BOARD_ROWS / 2;
        int startColumn = BOARD_COLUMNS / 2;

        // Start with 3 pieces facing right
        snake.add(new Point(startColumn, startRow));       // head
        snake.add(new Point(startColumn - 1, startRow));   // body
        snake.add(new Point(startColumn - 2, startRow));   // tail

        direction = "RIGHT";
    }

    // Moves the snake one square in the current direction
    private void moveSnake() {
        Point head = snake.get(0);
        int newX = head.x;
        int newY = head.y;

        if (direction.equals("UP")) {
            newY--;
        } else if (direction.equals("DOWN")) {
            newY++;
        } else if (direction.equals("LEFT")) {
            newX--;
        } else if (direction.equals("RIGHT")) {
            newX++;
        }

        // For now the snake wraps around the edges.
        // Later this can be changed to game-over collision.
        if (newX < 0) {
            newX = BOARD_COLUMNS - 1;
        } else if (newX >= BOARD_COLUMNS) {
            newX = 0;
        }

        if (newY < 0) {
            newY = BOARD_ROWS - 1;
        } else if (newY >= BOARD_ROWS) {
            newY = 0;
        }

        Point newHead = new Point(newX, newY);

        // Add the new head and remove the last piece so it stays the same length
        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        moveSnake();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBoard(g);
        drawSnake(g);
        drawInstructions(g);
    }

    // Draws the grid lines so the board is easier to see
    private void drawBoard(Graphics g) {
        g.setColor(new Color(40, 40, 40));

        for (int x = 0; x <= PANEL_WIDTH; x += TILE_SIZE) {
            g.drawLine(x, 0, x, PANEL_HEIGHT);
        }

        for (int y = 0; y <= PANEL_HEIGHT; y += TILE_SIZE) {
            g.drawLine(0, y, PANEL_WIDTH, y);
        }
    }

    // Draws each part of the snake
    private void drawSnake(Graphics g) {
        for (int i = 0; i < snake.size(); i++) {
            Point segment = snake.get(i);

            if (i == 0) {
                g.setColor(new Color(0, 180, 0)); // head
            } else {
                g.setColor(new Color(0, 220, 0)); // body
            }

            g.fillRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            g.setColor(Color.BLACK);
            g.drawRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    // Shows basic controls on the screen
    private void drawInstructions(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString("Use arrow keys to move the snake", 10, PANEL_HEIGHT - 10);
    }

    // Handles arrow key input
    private class SnakeKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            // Don't let the snake turn directly back into itself
            if (key == KeyEvent.VK_UP && !direction.equals("DOWN")) {
                direction = "UP";
            } else if (key == KeyEvent.VK_DOWN && !direction.equals("UP")) {
                direction = "DOWN";
            } else if (key == KeyEvent.VK_LEFT && !direction.equals("RIGHT")) {
                direction = "LEFT";
            } else if (key == KeyEvent.VK_RIGHT && !direction.equals("LEFT")) {
                direction = "RIGHT";
            }
        }
    }
}
