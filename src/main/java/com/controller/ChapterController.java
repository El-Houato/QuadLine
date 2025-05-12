package com.controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;

import com.ChapterManager;
import com.GameEngine;
import com.util.Observable;
import com.util.Observer;
import com.view.ChapterView;

/**
 * <h1>ChapterController</h1>
 * <p>
 * The <code>ChapterController</code> class is responsible for managing the
 * interactions
 * between the game engine, the chapter manager, and the chapter view in the
 * story mode.
 * It acts as a mediator to handle user actions and update the chapter state
 * accordingly.
 * </p>
 * 
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Listen for changes in the observable objects and respond to
 * chapter-related actions.</li>
 * <li>Handle navigation between chapters (e.g., next chapter, previous
 * chapter).</li>
 * <li>Update the chapter view to reflect the current chapter state.</li>
 * </ul>
 * 
 * <h2>Usage:</h2>
 * <p>
 * The <code>ChapterController</code> is instantiated with a reference to the
 * game engine.
 * It observes changes in the game state and updates the chapter view based on
 * user actions.
 * </p>
 * 
 * <h2>Key Methods:</h2>
 * <ul>
 * <li><code>update(Observable o, Object arg, String action)</code>: Responds to
 * observable
 * changes and performs actions such as navigating between chapters.</li>
 * </ul>
 * 
 * <h2>Integration:</h2>
 * <p>
 * This class integrates with the <code>GameEngine</code>,
 * <code>ChapterManager</code>, and
 * <code>ChapterView</code> to ensure seamless chapter navigation and updates in
 * the story mode.
 * </p>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ChapterController implements Observer, Observable {
    private GameEngine gameEngine;
    private ChapterManager manager;
    private ChapterView chapterView;
    private final List<Observer> observers = new ArrayList<>();

    public ChapterController(GameEngine gameEngine) {
        this.gameEngine = gameEngine; // Initialize the game engine
        this.manager = this.gameEngine.getChapterManager(); // Get the chapter manager
        this.chapterView = this.gameEngine.getStoryModeView().getChapterView();
    }

    /**
     * <h2>update</h2>
     * <p>
     * This method is called when the observable object notifies its observers of a
     * change.
     * It handles chapter navigation based on the action received from the
     * observable.
     * </p>
     * 
     * @param o      The observable object that triggered the update.
     * @param arg    The argument passed by the observable (e.g., button action).
     * @param action The action that triggered the update (e.g., "CHANGE_CHAPTER").
     */
    @Override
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

    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }
}