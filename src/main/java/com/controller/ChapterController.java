package com.controller;

import javax.swing.JButton;

import com.ChapterManager;
import com.util.Observable;
import com.util.Observer;
import com.view.ChapterView;

public class ChapterController implements Observer {
    private ChapterManager manager;
    private ChapterView chapterView;

    public ChapterController(ChapterManager manager, ChapterView chapterView) {
        this.manager = manager;
        this.chapterView = chapterView;
    }

    @Override // TODO : Corriger la gestion des changements de chapitre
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
                this.chapterView.updateChapter(this.manager.getCurrentChapterIndex());
            }
        }
    }
}