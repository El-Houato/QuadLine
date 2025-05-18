package com.view;

import javax.swing.*;
import com.util.Observable;
import com.util.Observer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>MainMenuView</h1>
 * <p>
 * The <b>MainMenuView</b> class represents the main menu screen of the game.
 * It features an animated background with moving squares and a decorative
 * title.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Animated background with squares moving in random directions.</li>
 * <li>Decorative title displayed at the top of the screen.</li>
 * <li>Implements the <code>Observable</code> interface to notify observers if
 * needed.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * MainMenuView mainMenuView = new MainMenuView();
 * JFrame frame = new JFrame();
 * frame.add(mainMenuView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class MainMenuView extends JPanel implements Observable {
    private final List<Observer> observers = new ArrayList<>();

    /**
     * Constructs a new <b>MainMenuView</b> and initializes its components.
     */
    public MainMenuView() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));

        // Decorative title
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);
    }

    /**
     * Retrieves the list of observers registered to this observable object.
     * 
     * @return A list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}