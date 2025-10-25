//
//import java.awt.*;
//import java.util.Random;
//
//public class Enemy {
//    private int x, y;
//    private static final int TILE_SIZE = 32;
//    private static final int COLS = 21;
//    private static final Random random = new Random();
//    private final int rowStart, rowEnd;
//
//    public Enemy(int x, int y, int rowStart, int rowEnd) {
//        this.x = x;
//        this.y = y;
//        this.rowStart = rowStart;
//        this.rowEnd = rowEnd;
//    }
//
//    // Move the enemy randomly within the maze's allowed spaces
//    public void move() {
//        int dx = 0, dy = 0;
//        boolean moved = false;
//
//        // Try moving until a valid move is found
//        while (!moved) {
//            int direction = random.nextInt(4); // 0 - left, 1 - right, 2 - up, 3 - down
//
//            switch (direction) {
//                case 0: // Left
//                    dx = -1;
//                    dy = 0;
//                    break;
//                case 1: // Right
//                    dx = 1;
//                    dy = 0;
//                    break;
//                case 2: // Up
//                    dx = 0;
//                    dy = -1;
//                    break;
//                case 3: // Down
//                    dx = 0;
//                    dy = 1;
//                    break;
//            }
//
//            // Calculate the potential new position
//            int newX = x + dx;
//            int newY = y + dy;
//
//            // Make sure the new position is within the enemy's allowed row range
//            if (newY >= rowStart && newY <= rowEnd && newX >= 0 && newX < COLS && ClassicPacManGame.maze[newY][newX] == 0) {
//                // Valid move, update the enemy's position
//                x = newX;
//                y = newY;
//                moved = true;
//            }
//        }
//    }
//
//    public void draw(Graphics g) {
//        g.setColor(Color.RED);
//        g.fillArc(x * TILE_SIZE + (TILE_SIZE / 4), y * TILE_SIZE + (TILE_SIZE / 6),
//                TILE_SIZE, TILE_SIZE, 45, 270);
//    }
//
//
//}
//

//import java.awt.*;
//import java.util.Random;
//
//public class Enemy {
//    private int x, y;
//    private static final int TILE_SIZE = 32;
//    private static final int COLS = 21;
//    private static final Random random = new Random();
//    private final int rowStart, rowEnd;
//    private static final int ROWS = 15;
//
//    public Enemy(int x, int y, int rowStart, int rowEnd) {
//        this.x = x;
//        this.y = y;
//        this.rowStart = rowStart;
//        this.rowEnd = rowEnd;
//    }
//
//    // Getters for the enemy's position
//    public int getX() {
//        return x;
//    }
//
//    public int getY() {
//        return y;
//    }
//
//    // Move the enemy randomly within the maze's allowed spaces
//    public void move() {
//        int dx = 0, dy = 0;
//        boolean moved = false;
//
//        while (!moved) {
//            int direction = random.nextInt(4);
//
//            switch (direction) {
//                case 0: dx = -1; dy = 0; break;
//                case 1: dx = 1; dy = 0; break;
//                case 2: dx = 0; dy = -1; break;
//                case 3: dx = 0; dy = 1; break;
//            }
//
//            int newX = x + dx;
//            int newY = y + dy;
//
//            if (newX >= 0 && newX < COLS && newY >= 0 && newY < ROWS && ClassicPacManGame.maze[newY][newX] == 0) {
//                if (newY >= rowStart && newY <= rowEnd) {
//                    x = newX;
//                    y = newY;
//                    moved = true;
//                }
//            }
//        }
//    }
//
//
//    // Draw the enemy
//    public void draw(Graphics g) {
//        g.setColor(Color.RED);
//        g.fillArc(x * TILE_SIZE + (TILE_SIZE / 4), y * TILE_SIZE + (TILE_SIZE / 6),
//                TILE_SIZE, TILE_SIZE, 45, 270);
//    }
//}

