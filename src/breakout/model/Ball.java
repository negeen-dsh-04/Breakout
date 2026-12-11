package breakout.model;

public class Ball {
    private double x;
    private double y;
    private double velocityX;
    private double velocityY;

    public void attachTo(Paddle paddle) {
        x = paddle.getCenterX() - GameSettings.BALL_RADIUS;
        y = GameSettings.PADDLE_Y - GameSettings.BALL_SIZE;
        velocityX = 0;
        velocityY = 0;
    }

    public void launch() {
        velocityX = 2.0;
        velocityY = -Math.sqrt(GameSettings.BALL_SPEED * GameSettings.BALL_SPEED - velocityX * velocityX);
    }

    public void move() {
        x += velocityX;
        y += velocityY;
    }

    public void reverseX() {
        velocityX = -velocityX;
    }

    public void reverseY() {
        velocityY = -velocityY;
    }

    public void bounceOffPaddle(Paddle paddle) {
        double offset = (x + GameSettings.BALL_RADIUS - paddle.getCenterX()) / (GameSettings.PADDLE_WIDTH / 2.0);
        offset = Math.max(-1.0, Math.min(1.0, offset));
        double angle = Math.toRadians(offset * 60.0);
        velocityX = GameSettings.BALL_SPEED * Math.sin(angle);
        velocityY = -GameSettings.BALL_SPEED * Math.cos(angle);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocityX() { return velocityX; }
    public double getVelocityY() { return velocityY; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
}
