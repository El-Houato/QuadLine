package com.util.theme;

import com.util.ThemeObserver;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The {@code ThemeManager} class is responsible for managing the active UI theme in the application.
 * It can automatically select a theme based on the current month or allow users to manually override the theme.
 * <p>
 * It also supports an observer mechanism to notify registered components of theme changes.
 * </p>
 */
public class ThemeManager {

    /**
     * The currently active theme.
     */
    public Theme currentTheme;

    /**
     * A list of registered {@link ThemeObserver}s that will be notified when the theme changes.
     */
    private final List<ThemeObserver> observers = new ArrayList<>();

    /**
     * A flag indicating whether the user has manually selected a theme, overriding the default logic.
     */
    private boolean manualOverride = false;

    /**
     * A map of all available themes by name.
     */
    private static final Map<String, Theme> availableThemes = Map.of(
            "Default", new DefaultTheme(),
            "Christmas", new ChristmasTheme(),
            "Halloween", new HalloweenTheme(),
            "Valentine", new ValentineTheme()
    );

    /**
     * Constructs a new {@code ThemeManager} and initializes the default theme based on the current month.
     */
    public ThemeManager() {
        initializeDefaultTheme();
    }

    /**
     * Initializes the default theme depending on the current month.
     * <ul>
     *     <li>February → ValentineTheme</li>
     *     <li>October → HalloweenTheme</li>
     *     <li>December → ChristmasTheme</li>
     *     <li>All other months → DefaultTheme</li>
     * </ul>
     * Also resets the manual override flag and notifies observers.
     */
    private void initializeDefaultTheme() {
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
        notifyObservers();
    }

    /**
     * Registers a new {@link ThemeObserver} to receive updates when the theme changes.
     * The observer is immediately notified with the current theme.
     *
     * @param observer the observer to add
     */
    public void addObserver(ThemeObserver observer) {
        observers.add(observer);
        observer.onThemeChanged(currentTheme);
    }

    /**
     * Removes a previously registered {@link ThemeObserver}.
     *
     * @param observer the observer to remove
     */
    public void removeObserver(ThemeObserver observer) {
        observers.remove(observer);
    }

    /**
     * Sets a new theme and notifies all observers. This marks the selection as a manual override.
     *
     * @param newTheme the new {@link Theme} to apply
     */
    public void setTheme(Theme newTheme) {
        this.currentTheme = newTheme;
        this.manualOverride = true;
        notifyObservers();
    }

    /**
     * Returns the currently active theme.
     *
     * @return the current {@link Theme}
     */
    public Theme getCurrentTheme() {
        return currentTheme;
    }

    /**
     * Notifies all registered observers that the theme has changed.
     */
    private void notifyObservers() {
        for (ThemeObserver observer : observers) {
            observer.onThemeChanged(currentTheme);
        }
    }

    /**
     * Indicates whether the current theme was manually set by the user.
     *
     * @return {@code true} if manually overridden, {@code false} otherwise
     */
    public boolean isManualOverride() {
        return manualOverride;
    }

    /**
     * Returns a map of all available themes keyed by their display name.
     *
     * @return a {@link Map} of theme names to {@link Theme} instances
     */
    public Map<String, Theme> getAvailableThemes() {
        return availableThemes;
    }
}
