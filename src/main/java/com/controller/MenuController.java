package com.controller;

import javax.swing.JButton;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.util.Observer;

/**
 * <h1>MenuController</h1>
 * <p>
 * The <code>MenuController</code> manages the interactions within the menu
 * system of the game.
 * It observes changes in the {@link SceneManager} and reacts accordingly by
 * updating the game scene.
 * </p>
 * <p>
 * This controller listens for scene changes and triggers the appropriate
 * transitions between
 * different game modes.
 * </p>
 * 
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Observe changes in the {@link SceneManager} for game mode updates.</li>
 * <li>Change the current scene based on user actions (e.g., selecting a new
 * game mode).</li>
 * </ul>
 * 
 * <h2>Usage:</h2>
 * <p>
 * This class should be instantiated with a reference to a {@link SceneManager}.
 * Once instantiated,
 * it automatically subscribes as an observer to the {@link SceneManager} and
 * can react to scene changes.
 * </p>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class MenuController implements Observer {

    private SceneManager manager;

    /**
     * <h3>Constructor</h3>
     * <p>
     * Initializes the <code>MenuController</code> and subscribes it as an observer
     * to the
     * provided {@link SceneManager}.
     * </p>
     * <p>
     * This constructor allows the controller to be notified whenever there is a
     * change in the
     * scene or game mode in the {@link SceneManager}.
     * </p>
     * 
     * @param manager The {@link SceneManager} instance that manages game modes and
     *                scene transitions.
     */
    public MenuController(SceneManager manager) {
        this.manager = manager;

        // Registering as an observer to receive updates from the SceneManager
        this.manager.addObserver(this);
    }

    /**
     * <h3>Update</h3>
     * <p>
     * This method is triggered when the observed {@link SceneManager} notifies a
     * change.
     * It is responsible for handling the scene change.
     * </p>
     * <p>
     * If the action is "CHANGE_SCENE", the controller will check the provided
     * argument and
     * change the scene to the appropriate game mode.
     * </p>
     * 
     * @param o      The {@link Observable} object (in this case,
     *               {@link SceneManager}) notifying the change.
     * @param arg    The argument associated with the event (in this case, the
     *               {@link GameMode} to apply).
     * @param action The action that triggered the update, such as
     *               {@code "CHANGE_SCENE"}.
     */
    @Override
    public void update(Observable o, Object arg, String action) {
        // When the action is to change the scene, perform the update
        if (action.equals("CHANGE_SCENE")) {

            // Ensure the argument is of the correct type (GameMode)
            if (arg instanceof GameMode) {
                GameMode mode = (GameMode) arg;
                // Change the scene to the selected game mode
                this.manager.showScene(mode);

            }
        }

        if (action.equals("CHANGE_CHAPTER")) {
            if (arg instanceof JButton) {
                JButton button = (JButton) arg;
                String buttonAction = (String) button.getClientProperty("action");
                if (buttonAction.equals("NEXT_CHAPTER")) {
                    this.manager.nextChapter();
                } else if (buttonAction.equals("PREVIOUS_CHAPTER")) {
                    this.manager.previousChapter();
                }
            }
        }
    }
}
