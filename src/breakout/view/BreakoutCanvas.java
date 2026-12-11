package breakout.view;

import breakout.model.Brick;
import breakout.model.GameModel;
import breakout.model.GameSettings;
import breakout.model.GameState;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class BreakoutCanvas extends JPanel {
    private final GameModel model;
    private int highScore;

    public BreakoutCanvas(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(GameSettings.WIDTH, GameSettings.HEIGHT));
        setBackground(new Color(18, 24, 38));
        setFocusable(true);
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawHud(g);
        drawBricks(g);
        drawPaddleAndBall(g);
        drawMessage(g);
        g.dispose();
    }

    private void drawHud(Graphics2D g) {
        g.setColor(new Color(30, 39, 57));
        g.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HUD_HEIGHT);
        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + model.getScore(), 20, 23);
        g.drawString("Lives: " + model.getLives(), 360, 23);
        g.drawString("Best: " + highScore, 680, 23);
    }

    private void drawBricks(Graphics2D g) {
        Color[] colors = {new Color(239, 91, 91), new Color(244, 151, 77), new Color(239, 203, 87),
                new Color(82, 190, 143), new Color(88, 154, 224)};
        for (Brick brick : model.getBricks()) {
            if (!brick.isDestroyed()) {
                int row = (brick.getY() - GameSettings.BRICK_TOP) / (GameSettings.BRICK_HEIGHT + GameSettings.BRICK_GAP);
                g.setColor(colors[row]);
                g.fillRoundRect(brick.getX(), brick.getY(), GameSettings.BRICK_WIDTH, GameSettings.BRICK_HEIGHT, 6, 6);
            }
        }
    }

    private void drawPaddleAndBall(Graphics2D g) {
        g.setColor(new Color(91, 203, 225));
        g.fillRoundRect(model.getPaddle().getX(), model.getPaddle().getY(), GameSettings.PADDLE_WIDTH,
                GameSettings.PADDLE_HEIGHT, 8, 8);
        g.setColor(new Color(255, 246, 220));
        g.fillOval((int) model.getBall().getX(), (int) model.getBall().getY(), GameSettings.BALL_SIZE, GameSettings.BALL_SIZE);
    }

    private void drawMessage(Graphics2D g) {
        GameState state = model.getState();
        String message = null;
        if (state == GameState.READY) message = "Press SPACE to launch";
        if (state == GameState.PAUSED) message = "PAUSED  -  Press P to continue";
        if (state == GameState.GAME_OVER) message = "GAME OVER  -  Press R to play again";
        if (state == GameState.VICTORY) message = "YOU WIN!  -  Press R to play again";
        if (message != null) {
            g.setFont(new Font("SansSerif", Font.BOLD, 24));
            int width = g.getFontMetrics().stringWidth(message);
            g.setColor(new Color(0, 0, 0, 170));
            g.fillRoundRect((GameSettings.WIDTH - width) / 2 - 22, 275, width + 44, 54, 16, 16);
            g.setColor(Color.WHITE);
            g.drawString(message, (GameSettings.WIDTH - width) / 2, 310);
        }
    }
}
