package com.model;

/**
 * <h1>ChapterModel</h1>
 * <p>
 * The <b>ChapterModel</b> class represents a chapter in a game or application.
 * Each chapter has a unique ID, a title, a description, and a completion
 * status.
 * This class provides methods to manage and retrieve chapter information.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Automatic unique ID generation for each chapter.</li>
 * <li>Ability to mark chapters as completed.</li>
 * <li>Customizable title and description.</li>
 * <li>Readable string representation of the chapter's state.</li>
 * </ul>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ChapterModel {
    private final int id;
    private static int idCounter = 0;
    private String title;
    private String description;
    private boolean isCompleted;

    /**
     * Constructs a new <b>ChapterModel</b> with the specified title and
     * description.
     * The chapter is assigned a unique ID and is marked as not completed by
     * default.
     * 
     * @param title       The title of the chapter.
     * @param description A brief description of the chapter.
     */
    public ChapterModel(String title, String description) {
        this.id = idCounter++;
        this.title = title;
        this.description = description;
        this.isCompleted = false; // Default state: not completed
    }

    /**
     * Returns the unique ID of the chapter.
     * 
     * @return The unique ID of the chapter.
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the title of the chapter.
     * 
     * @return The title of the chapter.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the description of the chapter.
     * 
     * @return The description of the chapter.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks whether the chapter is completed.
     * 
     * @return <code>true</code> if the chapter is completed, <code>false</code>
     *         otherwise.
     */
    public boolean isCompleted() {
        return isCompleted;
    }

    /**
     * Updates the title of the chapter.
     * 
     * @param title The new title of the chapter.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Updates the description of the chapter.
     * 
     * @param description The new description of the chapter.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Marks the chapter as completed.
     */
    public void markAsCompleted() {
        this.isCompleted = true;
    }

    /**
     * Returns a string representation of the chapter, including its ID, title,
     * and completion status.
     * 
     * @return A string representation of the chapter.
     */
    @Override
    public String toString() {
        return "Chapter " + id + ": " + title + " - " + (isCompleted ? "Completed" : "In Progress");
    }
}