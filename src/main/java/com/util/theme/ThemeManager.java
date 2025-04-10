package com.util.theme;

import com.util.ThemeObserver;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {
    private Theme currentTheme;
    private final List<ThemeObserver> observers = new ArrayList<>();

    public ThemeManager(Theme initialTheme) {
        this.currentTheme = initialTheme;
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
        notifyObservers();
    }

    public Theme getCurrentTheme() {
        return currentTheme;
    }

    private void notifyObservers() {
        System.out.println("observer notified");
        for (ThemeObserver observer : observers) {
            observer.onThemeChanged(currentTheme);
        }
    }
}
