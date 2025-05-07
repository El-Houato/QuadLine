package com.util.theme;

import com.util.ThemeObserver;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {
    private Theme currentTheme;
    private final List<ThemeObserver> observers = new ArrayList<>();
    private boolean manualOverride = false;

    public ThemeManager() {
        initializeDefaultTheme(); 
    }

    private void initializeDefaultTheme() {
        if (manualOverride) return; // ne pas écraser un choix utilisateur
        Month currentMonth = LocalDate.now().getMonth();
        switch (currentMonth) {
            case FEBRUARY:
                currentTheme = new ValentineTheme();
                break;
            case OCTOBER:
                currentTheme = new HalloweenTheme();
                break;
            case DECEMBER:
                currentTheme = new ChristmasTheme();
                break;
            default:
                currentTheme = new DefaultTheme();
                break;
        }
        notifyObservers();
    }

    public void addObserver(ThemeObserver observer) {
        observers.add(observer);
        observer.onThemeChanged(currentTheme);
    }

    public void removeObserver(ThemeObserver observer) {
        observers.remove(observer);
    }

    public void setTheme(Theme newTheme) {
        this.currentTheme = newTheme;
        this.manualOverride = true; // le joueur a fait un choix explicite
        notifyObservers();
    }

    public Theme getCurrentTheme() {
        return currentTheme;
    }

    private void notifyObservers() {
        for (ThemeObserver observer : observers) {
            observer.onThemeChanged(currentTheme);
        }
    }

    public boolean isManualOverride() {
        return manualOverride;
    }
}
