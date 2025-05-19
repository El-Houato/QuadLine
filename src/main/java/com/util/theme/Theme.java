package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.Icon;

/**
 * Represents a customizable visual theme for the application.
 * <p>
 * Each implementation of this interface provides visual and stylistic
 * resources such as colors, fonts, icons, and images to be used throughout
 * the UI. This enables dynamic theming of the game.
 */
public interface Theme {

    /**
     * Returns the name of the theme.
     *
     * @return The theme name.
     */
    String getThemeName();

    /**
     * Returns the background image used throughout the application.
     *
     * @return The {@link Image} used as the general background.
     */
    Image getBackgroundImage();

    /**
     * Returns the path or identifier for the image used on the home screen background.
     *
     * @return The path or name of the home background image.
     */
    String getHomeBackgroundImage();

    /**
     * Returns the color used for titles.
     *
     * @return The title text color.
     */
    Color getTitleColor();

    /**
     * Returns the font used for titles.
     *
     * @return The title font.
     */
    Font getTitleFont();

    /**
     * Returns the icon used for the "previous" navigation button.
     *
     * @return The icon for the previous button.
     */
    Icon getPrevButtonIcon();

    /**
     * Returns the icon used for the "next" navigation button.
     *
     * @return The icon for the next button.
     */
    Icon getNextButtonIcon();

    /**
     * Returns the main color used for level selection buttons.
     *
     * @return The background color of the button.
     */
    Color getButtonColor();

    /**
     * Returns the color of the text displayed on buttons.
     *
     * @return The button text color.
     */
    Color getButtonTextColor();

    /**
     * Returns the font used for text on buttons.
     *
     * @return The button font.
     */
    Font getButtonFont();

    /**
     * Returns the starting color of the button gradient.
     *
     * @return The start color of the gradient.
     */
    Color getButtonGradientStart();

    /**
     * Returns the ending color of the button gradient.
     *
     * @return The end color of the gradient.
     */
    Color getButtonGradientEnd();

    /**
     * Returns the starting color of the hover gradient for buttons.
     *
     * @return The start color of the hover gradient.
     */
    Color getButtonHoverGradientStart();

    /**
     * Returns the ending color of the hover gradient for buttons.
     *
     * @return The end color of the hover gradient.
     */
    Color getButtonHoverGradientEnd();

    /**
     * Returns the path to the icon used for the home navigation button.
     *
     * @return Path to the home button icon.
     */
    String getHomeButtonIconPath();

    /**
     * Returns the path to the icon used for the story mode button.
     *
     * @return Path to the story button icon.
     */
    String getStoryButtonIconPath();

    /**
     * Returns the path to the icon used for the challenge mode button.
     *
     * @return Path to the challenge button icon.
     */
    String getChallengeButtonIconPath();

    /**
     * Returns the path to the icon used for the survival mode button.
     *
     * @return Path to the survival button icon.
     */
    String getSurvivalButtonIconPath();

    /**
     * Returns the path to the icon used for the settings button.
     *
     * @return Path to the settings button icon.
     */
    String getSettingsButtonIconPath();

    /**
     * Returns the path to the image or resource used as the background for the navigation bar.
     *
     * @return Path to the navbar background image.
     */
    String getNavbarBackgroundPath();
}
