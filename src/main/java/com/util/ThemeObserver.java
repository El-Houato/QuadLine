package com.util;

import com.util.theme.Theme; 

public interface ThemeObserver {
    void onThemeChanged(Theme newTheme);
}