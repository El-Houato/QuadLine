package com.util.theme;

import java.util.ArrayList;
import java.util.List;

import com.util.ThemeObserver;

public class ThemeManager {

    private static Theme currentTheme = new DefaultTheme(); // Thème par défaut
    private static final List<ThemeObserver> observers = new ArrayList<>();

    public static Theme getCurrentTheme() {
        return currentTheme;
    }

    public static void setTheme(Theme newTheme) {
        currentTheme = newTheme;
        notifyObservers();
    }

    public static void addObserver(ThemeObserver observer) {
        observers.add(observer);
    }

    private static void notifyObservers() {
        for (ThemeObserver obs : observers) {
            obs.onThemeChanged(currentTheme);
        }
    }
}
