package com.model;

public class ChapterModel {
    private final int id;
    private static int idCounter = 0;
    private String title;
    private String description;
    private boolean isCompleted;

    public ChapterModel(String title, String description) {
        this.id = idCounter++;
        this.title = title;
        this.description = description;
        this.isCompleted = false; // Par défaut, un chapitre n'est pas terminé
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    } 

    @Override
    public String toString() {
        return "Chapter " + id + ": " + title + " - " + (isCompleted ? "Completed" : "In Progress");
    }
}
