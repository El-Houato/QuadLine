package com.controller;

import javax.swing.JButton;

import com.SceneManager;
import com.util.Observable;
import com.util.Observer;

public class ChapterController implements Observer {
    private SceneManager manager;

    public ChapterController(SceneManager manager) {
        this.manager = manager;
        this.manager.addObserver(this);
    }

    @Override // TODO : Corriger la gestion des changements de chapitre
    public void update(Observable o, Object arg, String action) {
        if (action.equals("CHANGE_CHAPTER")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("NEXT_CHAPTER")) {
                    // this.manager.nextChapter();
                } else if (buttonAction.equals("PREVIOUS_CHAPTER")) {
                    // this.manager.previousChapter();
                }
                // this.manager.getChapterView().updateNavigationButtons();
            }
        }

        if (action.equals("UPDATE_CHAPTER")) {
            if (arg instanceof Integer) {
                int chapterId = (Integer) arg;
                // TODO: Update la manière dont on change de chapitre
                // this.manager.getChapterView().updateChapter(chapterId);
            }
        }
    }
}