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

    public StoryModeView(SceneManager manager) {
        this.manager = manager;

        setLayout(new BorderLayout());

        // Création du panneau des niveaux pour ce chapitre
        this.chapterView = new ChapterView(this.manager);
        this.chapterController = new ChapterController(this.manager, this.chapterView);
        add(this.chapterView, BorderLayout.CENTER);
    }
}