package com;

import java.util.ArrayList;
import java.util.List;

import com.model.ChapterModel;
import com.util.Observable;
import com.util.Observer;

public class ChapterManager implements Observable {
    private List<ChapterModel> chapters;

    private final List<Observer> observers = new ArrayList<>();

    // TODO: Stocker le dernier chapitre complété pour l'attribut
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

    public int getCurrentChapterIndex() {
        return currentChapterIndex;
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

    public boolean previousChapter() {
        if (currentChapterIndex > 0) {
            currentChapterIndex--;
            return true;
        }
        return false; // Déjà au premier chapitre
    }

    // Récupérer le chapitre actuel
    public ChapterModel getCurrentChapter() {
        return chapters.get(currentChapterIndex);
    }

    public List<ChapterModel> getAllChapters() {
        return chapters;
    }

    public int getNumberOfChapters() {
        return chapters.size();
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}
