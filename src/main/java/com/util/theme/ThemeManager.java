package com.util.theme;

import com.util.ThemeObserver;
import com.util.json.JSONFileManager;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ThemeManager {
    private Theme currentTheme;
    private final List<ThemeObserver> observers = new ArrayList<>();
    private boolean manualOverride = false;

    public ThemeManager() {
        initializeDefaultTheme();
    }

    private static final Map<String, Theme> availableThemes = Map.of(
            "Default", new DefaultTheme(),
            "Christmas", new ChristmasTheme(),
            "Halloween", new HalloweenTheme(),
            "Valentine", new ValentineTheme()
    );

    private void initializeDefaultTheme() {
        String savedThemeName = readTheme();
        if (savedThemeName != null && availableThemes.containsKey(savedThemeName)) {
            currentTheme = availableThemes.get(savedThemeName);
            manualOverride = true;
        } else {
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
            manualOverride = false;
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

    private static String readTheme() {
        JSONFileManager reader = new JSONFileManager("assets/save/settings.json");
        String theme = (String) reader.read("settings.theme");
        return theme;
    }

    public void SaveTheme(String theme) {
        JSONFileManager writer = new JSONFileManager("assets/save/settings.json");
        writer.loadFile();
        writer.writeLine("settings.theme", theme);
    }

    public Map<String, Theme> getAvailableThemes() {
        return availableThemes;
    }
}
