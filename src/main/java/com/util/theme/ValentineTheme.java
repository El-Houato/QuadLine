package com.util.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * {@code ValentineTheme} is a concrete implementation of the {@link Theme} interface,
 * representing a Valentine's Day inspired theme for the user interface.
 * <p>
 * This theme features pink tones, heart-inspired colors, and romantic fonts and icons.
 */
public class ValentineTheme implements Theme {

    /**
     * Returns the name of the theme.
     *
     * @return The string "Valentine".
     */
    @Override
    public String getThemeName() {
        return "Valentine";
    }

    /**
     * Returns the background image used throughout the app.
     *
     * @return The Valentine background image.
     */
    @Override
    public Image getBackgroundImage() {
        return Toolkit.getDefaultToolkit().createImage("assets/image/ValentineBackground.png");
    }

    /**
     * Returns the path to the animated background image for the home screen.
     *
     * @return The path to the Valentine-themed GIF background.
     */
    @Override
    public String getHomeBackgroundImage() {
        return "assets/image/ValentineHomeBackground.gif";
    }

    /**
     * Returns the color used for titles in this theme.
     *
     * @return White color for titles.
     */
    @Override
    public Color getTitleColor() {
        return new Color(255, 255, 255);
    }

    /**
     * Returns the font used for titles.
     *
     * @return A bold Segoe Script font of size 38.
     */
    @Override
    public Font getTitleFont() {
        return new Font("Segoe Script", Font.BOLD, 38);
    }

    /**
     * Returns the icon for the "previous" button.
     *
     * @return Scaled Valentine-themed left arrow icon.
     */
    @Override
    public Icon getPrevButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/valentineLeft.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the icon for the "next" button.
     *
     * @return Scaled Valentine-themed right arrow icon.
     */
    @Override
    public Icon getNextButtonIcon() {
        return new ImageIcon(new ImageIcon("assets/image/buttons/valentineRight.png")
                .getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
    }

    /**
     * Returns the background color for buttons.
     *
     * @return A light pink color.
     */
    @Override
    public Color getButtonColor() {
        return new Color(255, 182, 193);
    }

    /**
     * Returns the text color used on buttons.
     *
     * @return A dark red color.
     */
    @Override
    public Color getButtonTextColor() {
        return new Color(139, 0, 0);
    }

    /**
     * Returns the font used for buttons.
     *
     * @return A plain Verdana font of size 20.
     */
    @Override
    public Font getButtonFont() {
        return new Font("Verdana", Font.PLAIN, 20);
    }

    /**
     * Returns the file path for the home navigation button icon.
     *
     * @return Path to the Valentine-themed home button icon.
     */
    @Override
    public String getHomeButtonIconPath() {
        return "assets/image/buttons/HomeButton.svg";
    }

    /**
     * Returns the file path for the story mode button icon.
     *
     * @return Path to the Valentine-themed story button icon.
     */
    @Override
    public String getStoryButtonIconPath() {
        return "assets/image/buttons/StoryButton.svg";
    }

    /**
     * Returns the file path for the challenge mode button icon.
     *
     * @return Path to the Valentine-themed challenge button icon.
     */
    @Override
    public String getChallengeButtonIconPath() {
        return "assets/image/buttons/TrialButton.svg";
    }

    /**
     * Returns the file path for the survival mode button icon.
     *
     * @return Path to the Valentine-themed survival button icon.
     */
    @Override
    public String getSurvivalButtonIconPath() {
        return "assets/image/buttons/RushButton.svg";
    }

    /**
     * Returns the file path for the settings button icon.
     *
     * @return Path to the Valentine-themed settings button icon.
     */
    @Override
    public String getSettingsButtonIconPath() {
        return "assets/image/buttons/SettingsButton.svg";
    }

    /**
     * Returns the starting color of the gradient used on buttons.
     *
     * @return A hot pink color.
     */
    @Override
    public Color getButtonGradientStart() {
        return new Color(255, 105, 180);
    }

    /**
     * Returns the ending color of the gradient used on buttons.
     *
     * @return A soft pink color.
     */
    @Override
    public Color getButtonGradientEnd() {
        return new Color(255, 182, 193);
    }

    /**
     * Returns the starting color of the hover gradient for buttons.
     *
     * @return A lavender blush color.
     */
    @Override
    public Color getButtonHoverGradientStart() {
        return new Color(255, 240, 245);
    }

    /**
     * Returns the ending color of the hover gradient for buttons.
     *
     * @return A pastel pink color.
     */
    @Override
    public Color getButtonHoverGradientEnd() {
        return new Color(255, 192, 203);
    }

    /**
     * Returns the file path to the navigation bar background.
     *
     * @return Path to the Valentine-themed navbar image.
     */
    @Override
    public String getNavbarBackgroundPath() {
        return "assets/image/ValentinenavBar.png";
    }
}
