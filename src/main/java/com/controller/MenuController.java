package com.controller;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;

public class MenuController implements Observer {

    private SceneManager manager;

    public MenuController(SceneManager manager) {
        this.manager = manager;

        this.manager.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("CHANGE_SCENE")) {

            if (arg instanceof GameMode) {
                GameMode mode = (GameMode) arg;
                this.manager.showScene(mode);
                SoundManager.playMusicForScene(mode, true);
            }

        }

    }

}
