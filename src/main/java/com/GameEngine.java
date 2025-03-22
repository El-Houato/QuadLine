package com;

import javax.swing.SwingUtilities;

import com.controller.ChapterController;
import com.controller.GameController;
import com.controller.MenuController;
import com.model.GameModel;
import com.model.SceneManager;
import com.view.GameView;

public class GameEngine {
    private boolean isGameRunning = true;
    private final float fps = 60f;

    private GameModel model;
    private GameView view;

    private GameController controller;

    @SuppressWarnings("unused")
    private MenuController menuController;
    @SuppressWarnings("unused")
    private ChapterController chapterController;

    private SceneManager sceneManager;

    public GameEngine() {
        this.model = new GameModel();
        this.view = new GameView(this.model);
        this.controller = new GameController(this.model, this.view);

    }

    public void start() {
        SwingUtilities.invokeLater(() -> {
            this.sceneManager = new SceneManager();
            this.menuController = new MenuController(sceneManager);
            this.chapterController = new ChapterController(sceneManager);
        });

        this.controller.setState("Running");
        this.controller.startTestLevel();

        this.gameLoop();
    }

    public void gameLoop() {
        long lastTime = System.nanoTime();
        final double nsPerUpdate = 1_000_000_000.0 / this.fps;
        double delta = 0.0;

        while (this.isGameRunning) {
            long now = System.nanoTime();
            delta += (now - lastTime) / nsPerUpdate;
            lastTime = now;

            while (delta >= 1) {
                this.controller.update(1f / this.fps);
                delta -= 1;
            }

            try {
                // Avoid a 100% CPU using rate
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
