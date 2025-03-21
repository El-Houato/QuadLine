package com.view;

import javax.swing.*;

import com.util.Observable;
import java.awt.*;

public class StoryModeView extends JPanel implements Observable {
    private ChapterView chapterView;
    private int chapterId;

    public StoryModeView() {
        this.chapterId = 0;
        // this.chapterId = this.manager.getChapterManager().getCurrentChapter().getId(); //TODO: Stocke l’ID du chapitre

        setLayout(new BorderLayout());

        // Création du panneau des niveaux pour ce chapitre
        this.chapterView = new ChapterView(this.chapterId);
        add(this.chapterView, BorderLayout.CENTER);
    }

    public ChapterView getChapterView() {
        return this.chapterView;
    }
}