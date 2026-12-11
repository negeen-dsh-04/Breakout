package breakout.model;

public class Brick {
    private final int x;
    private final int y;
    private boolean destroyed;

    public Brick(int row, int column) {
        x = GameSettings.BRICK_LEFT + column * (GameSettings.BRICK_WIDTH + GameSettings.BRICK_GAP);
        y = GameSettings.BRICK_TOP + row * (GameSettings.BRICK_HEIGHT + GameSettings.BRICK_GAP);
    }

    public void hit() {
        destroyed = true;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isDestroyed() { return destroyed; }
}
