package breakout.model;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {
    private final Paddle paddle = new Paddle();
    private final Ball ball = new Ball();
    private final List<Brick> bricks = new ArrayList<>();
    private GameState state = GameState.READY;
    private int score;
    private int lives = GameSettings.START_LIVES;

    public GameModel() {
        createBricks();
        ball.attachTo(paddle);
    }

    private void createBricks() {
        bricks.clear();
        for (int row = 0; row < GameSettings.BRICK_ROWS; row++) {
            for (int column = 0; column < GameSettings.BRICK_COLS; column++) {
                bricks.add(new Brick(row, column));
            }
        }
    }

    public void reset() {
        paddle.reset();
        ball.attachTo(paddle);
        createBricks();
        score = 0;
        lives = GameSettings.START_LIVES;
        state = GameState.READY;
    }

    public void updateReadyBall() {
        ball.attachTo(paddle);
    }

    public boolean moveBall() {
        ball.move();
        if (ball.getX() < 0) {
            ball.setX(0);
            ball.reverseX();
        } else if (ball.getX() + GameSettings.BALL_SIZE > GameSettings.WIDTH) {
            ball.setX(GameSettings.WIDTH - GameSettings.BALL_SIZE);
            ball.reverseX();
        }
        if (ball.getY() < GameSettings.HUD_HEIGHT) {
            ball.setY(GameSettings.HUD_HEIGHT);
            ball.reverseY();
        }

        Rectangle ballBox = new Rectangle((int) ball.getX(), (int) ball.getY(), GameSettings.BALL_SIZE, GameSettings.BALL_SIZE);
        Rectangle paddleBox = new Rectangle(paddle.getX(), paddle.getY(), GameSettings.PADDLE_WIDTH, GameSettings.PADDLE_HEIGHT);
        if (ball.getVelocityY() > 0 && ballBox.intersects(paddleBox)) {
            ball.setY(paddle.getY() - GameSettings.BALL_SIZE);
            ball.bounceOffPaddle(paddle);
        }

        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                Rectangle brickBox = new Rectangle(brick.getX(), brick.getY(), GameSettings.BRICK_WIDTH, GameSettings.BRICK_HEIGHT);
                if (ballBox.intersects(brickBox)) {
                    brick.hit();
                    score += GameSettings.BRICK_POINTS;
                    ball.reverseY();
                    if (getRemainingBricks() == 0) {
                        state = GameState.VICTORY;
                    }
                    break;
                }
            }
        }

        if (ball.getY() + GameSettings.BALL_SIZE > GameSettings.HEIGHT) {
            lives--;
            if (lives == 0) {
                state = GameState.GAME_OVER;
            } else {
                state = GameState.READY;
                ball.attachTo(paddle);
            }
            return true;
        }
        return false;
    }

    public void launch() {
        ball.launch();
    }

    public void movePaddleLeft() { paddle.moveLeft(); }
    public void movePaddleRight() { paddle.moveRight(); }
    public void setState(GameState state) { this.state = state; }
    public GameState getState() { return state; }
    public Paddle getPaddle() { return paddle; }
    public Ball getBall() { return ball; }
    public List<Brick> getBricks() { return Collections.unmodifiableList(bricks); }
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getRemainingBricks() {
        int remaining = 0;
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) remaining++;
        }
        return remaining;
    }
}
