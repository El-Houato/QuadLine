package com.controller;

import com.util.Observer;
import com.util.sound.SoundManager;
import com.view.GameView;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import com.core.Level;
import com.model.GameModel;
import com.util.Observable;

/**
 * <h1>GameController</h1>
 * <p>
 * The <code>GameController</code> class is responsible for managing the main
 * interactions between the game model and the game view.
 * It acts as a bridge in the MVC architecture, observing user actions and
 * updating the model and view accordingly.
 * </p>
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Observe and handle user actions from the view (e.g., grid clicks, menu
 * actions).</li>
 * <li>Update the <b>GameModel</b> based on user input or menu commands.</li>
 * <li>Update the <b>GameView</b> when the model changes (e.g., after a move,
 * hint, or level reset).</li>
 * <li>Coordinate with the <b>MenuController</b> for UI transitions (e.g.,
 * showing victory popup, switching scenes).</li>
 * <li>Trigger sound effects and music changes via <b>SoundManager</b> when
 * appropriate.</li>
 * </ul>
 * <h2>Usage:</h2>
 * <p>
 * The <code>GameController</code> should be instantiated with references to the
 * <b>GameModel</b>, <b>GameView</b>, and <b>MenuController</b>.
 * It registers itself and the menu controller as observers to the menu bar
 * component of the view.
 * </p>
 * <h2>Typical Workflow:</h2>
 * <ol>
 * <li>User interacts with the view (e.g., clicks on the grid or menu bar).</li>
 * <li>The controller receives the event via <code>update()</code>.</li>
 * <li>The controller updates the model or view as needed, and may notify the
 * menu controller.</li>
 * <li>Sound effects or music may be triggered based on the action.</li>
 * </ol>
 * 
 * @author Ouahid HOUAT
 * @version 2.0
 */
public class GameController implements Observer, Observable {

    private GameView gameView;
    private GameModel gameModel;

    private MenuController menuController;

    private final List<Observer> observers = new ArrayList<>();

    /**
     * Constructs a new GameController.
     * 
     * @param gameModel      The game model to control.
     * @param gameView       The game view to update.
     * @param menuController The menu controller for UI transitions.
     */
    public GameController(GameModel gameModel, GameView gameView, MenuController menuController) {
        this.gameView = gameView;
        this.gameModel = gameModel;
        this.menuController = menuController;
        this.gameView.getMenuBar().addObserver(this.menuController);
        this.gameView.getMenuBar().addObserver(this);
    }

    /**
     * Handles updates from observed objects (view or model).
     * Responds to user actions and model changes to update the game state, view, or
     * UI.
     *
     * @param o      The observable object.
     * @param arg    The argument passed by the observable (e.g., coordinates,
     *               level).
     * @param action The action/event type (e.g., "EXECUTE", "LOAD_LEVEL",
     *               "GAME_WON").
     */
    @Override
    public void update(Observable o, Object arg, String action) {
        if (action.equals("EXECUTE")) {
            Point coords = (Point) arg;
            int x = coords.x;
            int y = coords.y;

            this.gameModel.execute(y, x);

            // Notifie la vue pour qu'elle se mette à jour
            this.gameView.repaint();
        }
        if (action.equals("LOAD_LEVEL") && arg instanceof Level) {
            Level level = (Level) arg;
            this.gameView.setLevelView(level, this);
            this.gameView.repaint();
            this.menuController.showInGame();
            SoundManager.playMusic();
        }

        if (action.equals("GAME_WON")) {
            this.menuController.showVictoryPopup();

            // this.gameEngine.getLevel().emptyRedo();
            // this.gameEngine.getLevel().emptyUndo();
        }

        if (action.equals("HINT")) {
            System.out.println("HINTING");
            this.gameModel.askHint();
        }

        if (action.equals("HINT_FOUND")) {
            this.gameView.rerender();
        }

        if (action.equals("LEVEL_RESET")) {
            this.gameView.repaint();
        }

    }

    /**
     * Returns the list of observers registered to this controller.
     * 
     * @return The list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return this.observers;
    }
}