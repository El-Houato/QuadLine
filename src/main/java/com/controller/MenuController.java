package com.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.view.MainMenuView;

public class MenuController implements ActionListener {

    private SceneManager manager;
    private MainMenuView view;

    public MenuController(SceneManager manager, MainMenuView view) {
        this.manager = manager;
        this.view = view;
        this.view.setController(this); // Lier le contrôleur à la vue
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GameMode mode = GameMode.valueOf(e.getActionCommand());
        manager.showScene(mode);
    }

}
