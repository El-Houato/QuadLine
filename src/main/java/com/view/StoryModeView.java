package com.view;

import javax.swing.*;

import com.util.Observable;
import com.util.Observer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>StoryModeView</h1>
 * <p>
 * The <b>StoryModeView</b> class represents the UI for the story mode of the
 * game.
 * It displays the chapters and their associated levels, allowing players to
 * navigate
 * through the story.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Displays the levels for a specific chapter.</li>
 * <li>Supports dynamic chapter selection.</li>
 * <li>Implements the <code>Observable</code> interface to notify observers of
 * changes.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * StoryModeView storyModeView = new StoryModeView(0);
 * JFrame frame = new JFrame();
 * frame.add(storyModeView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @author Marc Younan
 * @version 1.0
 */
public class StoryModeView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();
    private ChapterView chapterView; // View for the current chapter
    private int chapterId; // ID of the current chapter

    /**
     * Constructs a new <b>StoryModeView</b> for the specified chapter ID.
     * 
     * @param id The ID of the chapter to display.
     */
    public StoryModeView(int id) {
        this.chapterId = id;

        setLayout(new BorderLayout());

        // Create the panel for the levels of this chapter
        this.chapterView = new ChapterView(this.chapterId);
        add(this.chapterView, BorderLayout.CENTER);
    }

    /**
     * Retrieves the ChapterView associated with this StoryModeView.
     * 
     * @return The ChapterView for the current chapter.
     */
    public ChapterView getChapterView() {
        return this.chapterView;
    }

    /**
     * Retrieves the list of observers registered to this observable object.
     * 
     * @return A list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}