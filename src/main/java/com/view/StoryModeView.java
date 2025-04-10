package com.view;

import javax.swing.*;

import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StoryModeView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private ChapterView chapterView;
    private int chapterId;

    public StoryModeView(int id) {
        this.chapterId = id;

        setLayout(new BorderLayout());

        // Création du panneau des niveaux pour ce chapitre
        this.chapterView = new ChapterView(this.chapterId);
        add(this.chapterView, BorderLayout.CENTER);
    }

    public ChapterView getChapterView() {
        return this.chapterView;
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}