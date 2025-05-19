package com.util;

import com.util.theme.Theme;

/**
 * Observer interface for receiving updates when the theme changes.
 * <p>
 * Implementing classes should define how they react to theme updates, such as
 * updating colors,*
*/
public interface ThemeObserver {
    void onThemeChanged(Theme newTheme);
}