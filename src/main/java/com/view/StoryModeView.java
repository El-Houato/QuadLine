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
        this.manager = manager;
        this.chapterId = this.manager.getChapterManager().getCurrentChapter().getId(); // Stocke l’ID du chapitre

        setLayout(new BorderLayout());

        // Création du panneau des niveaux pour ce chapitre
        this.chapterView = new ChapterView(this.manager, this.chapterId);
        add(this.chapterView, BorderLayout.CENTER);
    }

    public ChapterView getChapterView() {
        return this.chapterView;
    }
}