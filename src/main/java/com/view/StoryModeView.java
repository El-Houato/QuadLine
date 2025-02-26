package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.util.Observable;
import java.awt.*;

public class StoryModeView extends JPanel implements Observable {
    private ChapterView chapterView;

    private SceneManager manager;
    private int chapterId;

    public StoryModeView(SceneManager manager) {
        this.chapterId = 0; // Stocke l’ID du chapitre
        this.manager = manager;

        chapterView = new ChapterView(manager, chapterId);
        this.manager.addObserver(chapterView);

        setLayout(new BorderLayout());
        add(chapterView, BorderLayout.CENTER);

    }

}
