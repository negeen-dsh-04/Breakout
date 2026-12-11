package breakout;

import breakout.controller.GameEngine;
import breakout.model.GameModel;
import breakout.storage.HighScoreStorage;
import breakout.storage.InMemoryScoreStorage;
import breakout.view.BreakoutCanvas;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HighScoreStorage scoreStorage = new InMemoryScoreStorage();
            GameModel model = new GameModel();
            BreakoutCanvas canvas = new BreakoutCanvas(model);
            GameEngine engine = new GameEngine(model, canvas, scoreStorage);

            JFrame window = new JFrame("Breakout");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);
            window.add(canvas);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
            canvas.requestFocusInWindow();
            engine.start();
        });
    }
}
