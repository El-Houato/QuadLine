package com.model;

import java.util.ArrayList;
import java.util.List;

public class ChapterManager {
    private List<ChapterModel> chapters;

    // TODO: Stocker le dernier chapitre complété pour l'attribut currentChapterIndex
    private int currentChapterIndex = 0; // Indice du chapitre par défaut

    public ChapterManager() {
        chapters = new ArrayList<>();
        initializeChapters();
    }

    private void initializeChapters() {
        chapters.add(new ChapterModel("Le Début", "Alex reçoit un message mystérieux..."));
        chapters.add(new ChapterModel("La Piste", "Première enquête sur les documents laissés par Lemoine."));
        chapters.add(new ChapterModel("L'Organisation", "Le danger approche..."));
        chapters.add(new ChapterModel("Le Piège", "Un traître se révèle."));
        chapters.add(new ChapterModel("La Vérité", "Le dénouement final approche."));

    }

    // Obtenir un chapitre par ID
    public ChapterModel getChapter(int id) {
        return (id >= 0 && id < chapters.size()) ? chapters.get(id) : null;
    }

    // Passer au chapitre suivant
    public boolean nextChapter() {
        if (currentChapterIndex < chapters.size() - 1) {
            currentChapterIndex++;
            return true;
        }
        return false; // Déjà au dernier chapitre
    }

    // Récupérer le chapitre actuel
    public ChapterModel getCurrentChapter() {
        return chapters.get(currentChapterIndex);
    }

    public List<ChapterModel> getAllChapters() {
        return chapters;
    }
}
