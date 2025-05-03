package com;

import java.util.ArrayList;
import java.util.List;

import com.model.ChapterModel;
import com.util.Observable;
import com.util.Observer;

/**
 * <h1>ChapterManager</h1>
 * <p>
 * The <b>ChapterManager</b> class is responsible for managing the chapters of
 * the game. It provides functionality to navigate between chapters, retrieve
 * chapter details, and notify observers of changes.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Stores and initializes a list of chapters.</li>
 * <li>Supports navigation to the next and previous chapters.</li>
 * <li>Provides access to the current chapter and all chapters.</li>
 * <li>Implements the <code>Observable</code> interface to notify
 * observers.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * ChapterManager chapterManager = new ChapterManager();
 * ChapterModel currentChapter = chapterManager.getCurrentChapter();
 * System.out.println("Current Chapter: " + currentChapter.getTitle());
 * </pre>
 * 
 * @author
 * @version 1.0
 */
public class ChapterManager implements Observable {
    private List<ChapterModel> chapters; // List of all chapters
    private final List<Observer> observers = new ArrayList<>(); // List of observers
    private int currentChapterIndex = 0; // Index of the current chapter

    /**
     * Constructs a new <b>ChapterManager</b> and initializes the chapters.
     */
    public ChapterManager() {
        chapters = new ArrayList<>();
        initializeChapters();
    }

    /**
     * Initializes the list of chapters with predefined data.
     */
    private void initializeChapters() {
        chapters.add(new ChapterModel("The Beginning", "Alex receives a mysterious message..."));
        chapters.add(new ChapterModel("The Trail", "First investigation into the documents left by Lemoine."));
        chapters.add(new ChapterModel("The Organization", "Danger is approaching..."));
        chapters.add(new ChapterModel("The Trap", "A traitor is revealed."));
        chapters.add(new ChapterModel("The Truth", "The final resolution is near."));
    }

    /**
     * Retrieves the index of the current chapter.
     * 
     * @return The index of the current chapter.
     */
    public int getCurrentChapterIndex() {
        return currentChapterIndex;
    }

    /**
     * Retrieves a chapter by its ID.
     * 
     * @param id The ID of the chapter to retrieve.
     * @return The chapter with the specified ID, or <code>null</code> if the ID is
     *         invalid.
     */
    public ChapterModel getChapter(int id) {
        return (id >= 0 && id < chapters.size()) ? chapters.get(id) : null;
    }

    /**
     * Advances to the next chapter if possible.
     * 
     * @return <code>true</code> if the chapter was successfully advanced,
     *         <code>false</code> if already at the last chapter.
     */
    public boolean nextChapter() {
        if (currentChapterIndex < chapters.size() - 1) {
            currentChapterIndex++;
            return true;
        }
        return false; // Already at the last chapter
    }

    /**
     * Moves to the previous chapter if possible.
     * 
     * @return <code>true</code> if the chapter was successfully moved back,
     *         <code>false</code> if already at the first chapter.
     */
    public boolean previousChapter() {
        if (currentChapterIndex > 0) {
            currentChapterIndex--;
            return true;
        }
        return false; // Already at the first chapter
    }

    /**
     * Retrieves the current chapter.
     * 
     * @return The current chapter.
     */
    public ChapterModel getCurrentChapter() {
        return chapters.get(currentChapterIndex);
    }

    /**
     * Retrieves all chapters.
     * 
     * @return A list of all chapters.
     */
    public List<ChapterModel> getAllChapters() {
        return chapters;
    }

    /**
     * Retrieves the total number of chapters.
     * 
     * @return The total number of chapters.
     */
    public int getNumberOfChapters() {
        return chapters.size();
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