package com.controller;

import javax.swing.JButton;

import com.model.SceneManager;
import com.util.Observable;
import com.util.Observer;
import com.util.sound.SoundManager;

public class ChapterController implements Observer {
    private SceneManager manager;

    public ChapterController(SceneManager manager) {
        this.manager = manager;
        this.manager.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("CHANGE_CHAPTER")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("NEXT_CHAPTER")) {
                    this.manager.nextChapter();
                } else if (buttonAction.equals("PREVIOUS_CHAPTER")) {
                    this.manager.previousChapter();
                }
                this.manager.getChapterView().updateNavigationButtons();
            }
        }

        if (action.equals("UPDATE_CHAPTER")) {
            if (arg instanceof Integer) {
                int chapterId = (Integer) arg;
                this.manager.getChapterView().updateChapter(chapterId);
                SoundManager.playMusicForChapter(chapterId);
            }
        }
    }
}