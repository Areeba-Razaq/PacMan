//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.KeyAdapter;
//import java.awt.event.KeyEvent;
//
//public class Walls extends JPanel {
//
//    // Grid dimensions
//    private static final int WIDTH = 18;
//    private static final int HEIGHT = 18;
//    private static final int CELL_SIZE = 25;
//    private static final int PACMAN_SIZE = 30;
//
//    // 2D array representing the grid
//    private static char[][] grid = new char[HEIGHT][WIDTH];
//
//    // Pac-Man starting position
//    private int pacmanX = 1;
//    private int pacmanY = 1;
//
//    public Walls() {
//        // Initialize the grid with walls ('W') and paths (' ')
//        initializeGrid();
//
//        // Set up key listener for Pac-Man movement
//        addKeyListener(new KeyAdapter() {
//            @Override
//            public void keyPressed(KeyEvent e) {
//                int keyCode = e.getKeyCode();
//                if (keyCode == KeyEvent.VK_UP) {
//                    movePacman(0, -1);
//                } else if (keyCode == KeyEvent.VK_DOWN) {
//                    movePacman(0, 1);
//                } else if (keyCode == KeyEvent.VK_LEFT) {
//                    movePacman(-1, 0);
//                } else if (keyCode == KeyEvent.VK_RIGHT) {
//                    movePacman(1, 0);
//                }
//            }
//        });
//
//        // Set focusable to receive key events
//        setFocusable(true);
//        requestFocusInWindow();
//    }
//
//    // Initialize the grid with walls and paths
//    private void initializeGrid() {
//        // Create an empty grid of spaces (' ')
//        for (int i = 0; i < HEIGHT; i++) {
//            for (int j = 0; j < WIDTH; j++) {
//                grid[i][j] = ' ';  // All spaces initially
//            }
//        }
//
//        // Add walls ('W') to the grid (you can modify this as needed)
//        // Top and bottom borders
//        for (int i = 0; i < WIDTH; i++) {
//            grid[0][i] = 'W'; // top row of walls
//            grid[HEIGHT - 1][i] = 'W'; // bottom row of walls
//        }
//
//        // Left and right borders
//        for (int i = 0; i < HEIGHT; i++) {
//            grid[i][0] = 'W'; // left column of walls
//            grid[i][WIDTH - 1] = 'W'; // right column of walls
//        }
//
//        // Add some random walls inside the grid (to create a maze-like pattern)
//        for (int i = 4; i < 7; i++) {
//            for (int j = 6; j < 14; j++) {
//                grid[i][j] = 'W'; // Create random walls
//            }
//        }
//    }
//
//    // Paint method to render the grid
////    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//        drawGrid(g);
//        drawPacman(g);
//    }
//
//    // Method to draw the grid
////    private void drawGrid(Graphics g) {
////        int gap = 5; // Gap between the cells
////        int cellSizeWithGap = CELL_SIZE - gap; // Adjust the cell size to fit with the gap
////
////        for (int i = 0; i < HEIGHT; i++) {
////            for (int j = 0; j < WIDTH; j++) {
////                // If it's a wall, draw a filled rectangle (black) as a hurdle
////                if (grid[i][j] == 'W') {
////                    g.setColor(Color.YELLOW); // Wall color
////                    g.fillRect(j * CELL_SIZE + gap / 2, i * CELL_SIZE + gap / 2, cellSizeWithGap, cellSizeWithGap);
////                } else { // If it's an empty space, draw a rectangle with a background color
////                    g.setColor(new Color(0x123456)); // Background color
////                    g.fillRect(j * CELL_SIZE + gap / 2, i * CELL_SIZE + gap / 2, cellSizeWithGap, cellSizeWithGap);
////                }
////
////                // Optional: Draw the grid lines around each cell (adjusted for the gap)
////                g.setColor(Color.GRAY);
////                g.drawRect(j * CELL_SIZE + gap / 2, i * CELL_SIZE + gap / 2, cellSizeWithGap, cellSizeWithGap);
////            }
////        }
////    }
//    private void drawGrid(Graphics g) {
//        int hGap = 5; // Horizontal gap between the cells
//        int vGap = 10; // Vertical gap between the cells
//        int cellWidthWithGap = CELL_SIZE - hGap; // Adjust the cell width to account for the horizontal gap
//        int cellHeightWithGap = CELL_SIZE - vGap; // Adjust the cell height to account for the vertical gap
//
//        for (int i = 0; i < HEIGHT; i++) {
//            for (int j = 0; j < WIDTH; j++) {
//                // If it's a wall, draw a filled rectangle (black) as a hurdle
//                if (grid[i][j] == 'W') {
//                    g.setColor(new Color(173, 216, 230)); // Wall color
//                    g.fillRect(j * (CELL_SIZE) + hGap / 2, i * (CELL_SIZE) + vGap / 2, cellWidthWithGap, cellHeightWithGap);
//                } else { // If it's an empty space, draw a rectangle with a background color
//                    g.setColor(new Color(0x123456)); // Background color
//                    g.fillRect(j * (CELL_SIZE) + hGap / 2, i * (CELL_SIZE) + vGap / 2, cellWidthWithGap, cellHeightWithGap);
//                }
//
//                // Optional: Draw the grid lines around each cell (adjusted for the gap)
//                g.setColor(Color.GRAY);
//                g.drawRect(j * (CELL_SIZE) + hGap / 2, i * (CELL_SIZE) + vGap / 2, cellWidthWithGap, cellHeightWithGap);
//            }
//        }
//    }
//
//
//
//    // Method to draw Pac-Man
//    private void drawPacman(Graphics g) {
//        g.setColor(Color.YELLOW);
//        g.fillArc(pacmanX * CELL_SIZE + (CELL_SIZE - PACMAN_SIZE) / 2,
//                pacmanY * CELL_SIZE + (CELL_SIZE - PACMAN_SIZE) / 2,
//                PACMAN_SIZE, PACMAN_SIZE, 45, 270); // Create a Pac-Man shape
//    }
//
//    // Method to move Pac-Man
//    private void movePacman(int dx, int dy) {
//        int newX = pacmanX + dx;
//        int newY = pacmanY + dy;
//
//        // Check if the new position is within bounds and not a wall
//        if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && grid[newY][newX] != 'W') {
//            pacmanX = newX;
//            pacmanY = newY;
//        }
//        repaint();
//    }
//
//}

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Walls extends JPanel {

    // Grid dimensions
    private static final int ROWS = 20;
    private static final int COLS = 20;
    private static final int CELL_SIZE = 30;

    // Grid to represent the maze
    private int[][] grid = new int[ROWS][COLS];

    // Pac-Man position
    private int pacmanX = 1;
    private int pacmanY = 1;

    // Constructor to initialize the grid with walls and empty spaces
    public Walls() {
        // Fill grid with 0 (empty) and 1 (wall)
        // 1 represents a wall
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (i == 0 || j == 0 || i == ROWS - 1 || j == COLS - 1) {
                    grid[i][j] = 1;  // Wall on the border
                } else {
                    grid[i][j] = 0;  // Empty space
                }
            }
        }

        // Adding some internal walls (example)
        grid[5][5] = 1;
        grid[5][6] = 1;
        grid[6][5] = 1;
        grid[6][6] = 1;

        // Add some random walls
        grid[10][10] = 1;
        grid[12][12] = 1;
    }

    // Method to update Pac-Man's position based on key press
    public void movePacMan(int direction) {
        switch (direction) {
            case KeyEvent.VK_UP:
                if (pacmanY > 0 && grid[pacmanY - 1][pacmanX] != 1) {
                    pacmanY--;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (pacmanY < ROWS - 1 && grid[pacmanY + 1][pacmanX] != 1) {
                    pacmanY++;
                }
                break;
            case KeyEvent.VK_LEFT:
                if (pacmanX > 0 && grid[pacmanY][pacmanX - 1] != 1) {
                    pacmanX--;
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (pacmanX < COLS - 1 && grid[pacmanY][pacmanX + 1] != 1) {
                    pacmanX++;
                }
                break;
        }
    }

    // Method to draw the game grid and the Pac-Man (called by the main frame's paint method)
    public void drawGame(Graphics g) {
        // Draw the grid (walls and empty spaces)
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (grid[i][j] == 1) { // Wall
                    g.setColor(Color.BLUE);
                    g.fillRect(j * CELL_SIZE, i * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }

        // Draw Pac-Man (yellow circle)
        g.setColor(Color.YELLOW);
        g.fillArc(pacmanX * CELL_SIZE + (CELL_SIZE / 4), pacmanY * CELL_SIZE + (CELL_SIZE / 4),
                CELL_SIZE / 2, CELL_SIZE / 2, 45, 270);
    }
    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
        drawGame(g);
//                Hurdles.paintComponent(g);
    }
    public static void main(String[] args){
        Walls w = new Walls();
        w.movePacMan(1);
        JFrame f = new JFrame();
        f.add(w);
        f.pack();
        f.setVisible(true);

//        w.paintComponent();
    }
}
