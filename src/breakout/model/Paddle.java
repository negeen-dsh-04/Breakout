package breakout.model;

public class Paddle {
    private int x;

    public Paddle() {
        reset();
    }

    public void moveLeft() {
        x = Math.max(0, x - GameSettings.PADDLE_STEP);
    }

    public void moveRight() {
        x = Math.min(GameSettings.WIDTH - GameSettings.PADDLE_WIDTH, x + GameSettings.PADDLE_STEP);
    }

    public void reset() {
        x = (GameSettings.WIDTH - GameSettings.PADDLE_WIDTH) / 2;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return GameSettings.PADDLE_Y;
    }

    public int getCenterX() {
        return x + GameSettings.PADDLE_WIDTH / 2;
    }
}
