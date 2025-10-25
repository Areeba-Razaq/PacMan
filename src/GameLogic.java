//import javax.swing.*; // Import the JOptionPane class
//import java.awt.*;
//
//public class GameLogic {
//    private ClassicPacManGame game;
//    private int score = 0;
//    private int lives = 2; // Pac-Man has 2 chances
//    public boolean isGameOver = false;
//
//    public GameLogic(ClassicPacManGame game) {
//        this.game = game;
//    }
//
//    // Check if Pac-Man has collected any dots
//    public void checkDotCollection() {
//        int pacManX = game.getPacManX();
//        int pacManY = game.getPacManY();
//
//        if (ClassicPacManGame.maze[pacManY][pacManX] == 0) {
//            // Collect the dot (change the maze cell to 2 to represent a collected dot)
//            ClassicPacManGame.maze[pacManY][pacManX] = 2;
//            score += 10;  // Increase score by 10 for each dot collected
//        }
//    }
//
//    // Check if Pac-Man collides with any enemy
//    public void checkCollisionWithEnemies() {
//        if (isGameOver) return; // Don't check for collision if the game is over
//
//        int pacManX = game.getPacManX();
//        int pacManY = game.getPacManY();
//        Enemy[] enemies = game.getEnemies();
//
//        for (Enemy enemy : enemies) {
//            if (enemy.getX() == pacManX && enemy.getY() == pacManY) {
//                // Pac-Man collided with an enemy
//                lives--; // Decrease one life
//                if (lives <= 0) {
//                    gameOver(); // End the game if no lives are left
//                } else {
//                    game.resetPacMan(); // Reset Pac-Man to its starting position
//                }
//                break;
//            }
//        }
//    }
//
//    // Game Over logic: Show "Game Over" dialog and stop the game
//    private void gameOver() {
//        isGameOver = true; // Set the game over flag to true
//
//        // Display "Game Over" message using JOptionPane
//        JOptionPane.showMessageDialog(game, "Game Over! Your Score: " + score, "Game Over", JOptionPane.INFORMATION_MESSAGE);
//        game.resetGame();
//        // Optionally, you can stop the game loop here if you want
//        // This depends on how you handle your game loop and rendering.
//    }
//
//    // Getter for score
//    public int getScore() {
//        return score;
//    }
//
//    // Getter for lives
//    public int getLives() {
//        return lives;
//    }
//}
