package com.controller;

import com.model.SceneManager;
import com.util.Observable;
import com.util.Observer;
import com.view.ChapterView;

public class ChapterController implements Observer {
    private SceneManager manager;
    private ChapterView chapterView;

    public ChapterController(SceneManager manager, ChapterView chapterView) {
        this.manager = manager;
        this.chapterView = chapterView;
        this.manager.addObserver(this);
    }

    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("UPDATE_CHAPTER")) {
            if (arg instanceof Integer) {
                int chapterId = (Integer) arg;
                chapterView.updateChapter(chapterId);
            }
        }
    }
}