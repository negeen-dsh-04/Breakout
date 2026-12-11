package breakout.controller;

import breakout.model.GameModel;
import breakout.model.GameSettings;
import breakout.model.GameState;
import breakout.storage.HighScoreStorage;
import breakout.view.BreakoutCanvas;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class GameEngine {
    private final GameModel model;
    private final BreakoutCanvas canvas;
    private final HighScoreStorage scoreStorage;
    private final Timer timer;
    private boolean leftPressed;
    private boolean rightPressed;

    public GameEngine(GameModel model, BreakoutCanvas canvas, HighScoreStorage scoreStorage) {
        this.model = model;
        this.canvas = canvas;
        this.scoreStorage = scoreStorage;
        canvas.setHighScore(scoreStorage.loadHighScore());
        timer = new Timer(GameSettings.TICK_MS, event -> update());
        setUpKeys();
    }

    public void start() {
        timer.start();
    }

    private void setUpKeys() {
        InputMap input = canvas.getInputMap();
        ActionMap actions = canvas.getActionMap();
        bind(input, actions, "left-press", KeyEvent.VK_LEFT, true, () -> leftPressed = true);
        bind(input, actions, "left-release", KeyEvent.VK_LEFT, false, () -> leftPressed = false);
        bind(input, actions, "right-press", KeyEvent.VK_RIGHT, true, () -> rightPressed = true);
        bind(input, actions, "right-release", KeyEvent.VK_RIGHT, false, () -> rightPressed = false);
        bind(input, actions, "space", KeyEvent.VK_SPACE, true, this::onSpace);
        bind(input, actions, "pause", KeyEvent.VK_P, true, this::onPause);
        bind(input, actions, "reset", KeyEvent.VK_R, true, this::reset);
    }

    private void bind(InputMap input, ActionMap actions, String name, int key, boolean pressed, Runnable task) {
        input.put(KeyStroke.getKeyStroke(key, 0, !pressed), name);
        actions.put(name, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                task.run();
            }
        });
    }

    private void onSpace() {
        if (model.getState() == GameState.READY) {
            model.launch();
            model.setState(GameState.RUNNING);
        }
    }

    private void onPause() {
        if (model.getState() == GameState.RUNNING) model.setState(GameState.PAUSED);
        else if (model.getState() == GameState.PAUSED) model.setState(GameState.RUNNING);
    }

    private void reset() {
        model.reset();
        leftPressed = false;
        rightPressed = false;
        canvas.setHighScore(scoreStorage.loadHighScore());
    }

    private void update() {
        GameState state = model.getState();
        if (state == GameState.READY || state == GameState.RUNNING) {
            if (leftPressed) model.movePaddleLeft();
            if (rightPressed) model.movePaddleRight();
        }
        if (model.getState() == GameState.READY) {
            model.updateReadyBall();
        } else if (model.getState() == GameState.RUNNING) {
            model.moveBall();
        }

        if (model.getState() == GameState.GAME_OVER || model.getState() == GameState.VICTORY) {
            scoreStorage.saveHighScore(model.getScore());
        }
        canvas.setHighScore(scoreStorage.loadHighScore());
        canvas.repaint();
    }
}
