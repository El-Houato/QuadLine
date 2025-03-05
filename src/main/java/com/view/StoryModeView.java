package com.view;

import javax.swing.*;
import com.controller.ChapterController;
import com.model.SceneManager;
import com.util.Observable;
import java.awt.*;

public class StoryModeView extends JPanel implements Observable {
    private ChapterView chapterView;
    private ChapterController chapterController;
    private SceneManager manager;
    private int chapterId;

    public StoryModeView(SceneManager manager) {
        this.manager = manager;
        this.chapterId = 0; // Stocke l’ID du chapitre

        setLayout(new BorderLayout());

        // Création du panneau des niveaux pour ce chapitre
        this.chapterView = new ChapterView(this.manager, this.chapterId);
        this.chapterController = new ChapterController(this.manager, this.chapterView);
        add(this.chapterView, BorderLayout.CENTER);
    }
}