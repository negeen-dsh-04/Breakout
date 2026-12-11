package breakout.model;

public final class GameSettings {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int HUD_HEIGHT = 35;
    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_STEP = 8;
    public static final int BALL_SIZE = 16;
    public static final int BALL_RADIUS = 8;
    public static final double BALL_SPEED = 6.0;
    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLS = 8;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_GAP = 6;
    public static final int BRICK_LEFT = 39;
    public static final int BRICK_TOP = 60;
    public static final int BRICK_POINTS = 100;
    public static final int START_LIVES = 3;
    public static final int TICK_MS = 1000 / 60;

    private GameSettings() {
    }
}
