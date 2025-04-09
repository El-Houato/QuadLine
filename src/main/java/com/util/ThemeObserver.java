package com.util;

import com.util.theme.Theme; 

public interface ThemeObserver {
    void onThemeChanged(Theme newTheme);
}



// Tout ce qui peut etre amener a changer avec la modif de theme implements ThemeObserver