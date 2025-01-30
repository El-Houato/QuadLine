package com;

import com.controler.GameController;
import com.model.GameModel;
import com.view.GameRenderer;
import com.view.GameView;

public class GameEngine {
    private GameModel model;
    private GameView view;
    private GameController controller;
    private GameRenderer renderer;

    public GameEngine() {
        this.model = new GameModel();
        this.view = new GameView(model);
        this.controller = new GameController(model);
    }

    public void start() {
        System.out.println("Game started!");
        model.setState("Running");
    }

    public void update() {
        controller.update();
    }
}
