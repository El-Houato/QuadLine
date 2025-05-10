package com.core.tiles;

import java.util.ArrayList;

import javax.swing.ImageIcon;

import com.core.graph.QuadLineGraph;
import com.view.ui.ImageLoader;

/**
 * <h1>ChameleonTile</h1>
 * <p>
 * The <b>ChameleonTile</b> class represents a dynamic tile that can change its
 * behavior
 * between multiple states. Each state corresponds to a specific type of tile,
 * such as:
 * </p>
 * <ul>
 * <li><b>RotationTile</b>: A tile that rotates objects.</li>
 * <li><b>WeakTranslationTile</b>: A tile that weakly translates objects.</li>
 * <li><b>StrongTranslationTile</b>: A tile that strongly translates
 * objects.</li>
 * </ul>
 * <p>
 * This tile is versatile and adapts its functionality based on its current
 * state,
 * making it a key element in dynamic gameplay scenarios.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Dynamic state transitions.</li>
 * <li>Integration with the <code>QuadLineGraph</code>.</li>
 * <li>Customizable behavior based on the current state.</li>
 * </ul>
 * 
 * @see Tile
 * @see RotationTile
 * @see WeakTranslationTile
 * @see StrongTranslationTile
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ChameleonTile extends Tile {

    /**
     * <h3>TileState</h3>
     * <p>
     * Enum representing the possible states of the <b>ChameleonTile</b>.
     * Each state corresponds to a specific type of tile behavior.
     * </p>
     */
    public enum TileState {
        ROTATION, WEAK_TRANSLATION, STRONG_TRANSLATION;
    }

    private final DirectionType directionType; // The type of direction associated with the tile
    private final Direction direction; // The direction the tile is facing
    private final ArrayList<Tile> tiles; // List of tiles representing the different states
    private Tile currentTile; // The current active tile representing the current state

    private TileState currentState; // The current state of the ChameleonTile
    /**
     * <p>
     * An array containing all possible values of the <code>TileState</code>
     * enumeration.
     * </p>
     * <p>
     * This is used to represent the different states that a tile can have and to
     * cycle through them.
     * </p>
     */
    private TileState[] states = TileState.values();

    /**
     * <h3>Constructor</h3>
     * <p>
     * Constructs a <b>ChameleonTile</b> with the specified position, number of
     * sides,
     * direction, and direction type.
     * </p>
     * 
     * @param i             The row position of the tile.
     * @param j             The column position of the tile.
     * @param sides         The number of sides of the tile.
     * @param dir           The initial direction of the tile.
     * @param directionType The type of direction associated with the tile.
     */
    public ChameleonTile(int i, int j, int sides, Direction dir, DirectionType directionType) {
        super(i, j, sides);
        this.direction = dir;
        this.directionType = directionType;

        // Initialize the list of tiles representing the states
        this.tiles = new ArrayList<>();
        this.tiles.add(new RotationTile(i, j, sides, this.directionType));
        this.tiles.add(new WeakTranslationTile(i, j, sides, this.direction));
        this.tiles.add(new StrongTranslationTile(i, j, sides, this.direction));

        // Set the initial state and corresponding tile
        this.currentTile = tiles.get(0);
        this.currentState = TileState.ROTATION;
    }

    /**
     * <h3>getType</h3>
     * <p>
     * Returns the type of the current tile.
     * </p>
     * 
     * @return The type of the current tile as a <code>String</code>.
     */
    @Override
    public String getType() {
        return this.currentTile.getType();
    }

    /**
     * <h3>bind</h3>
     * <p>
     * Binds the <b>ChameleonTile</b> to a graph. This method ensures that all
     * internal
     * tiles (representing the states) are also bound to the graph.
     * </p>
     * 
     * @param g The <code>QuadLineGraph</code> to bind the tile to.
     */
    @Override
    public void bind(QuadLineGraph g) {
        for (Tile tile : tiles) {
            // Share the same nodes across all internal tiles
            tile.nodes = this.nodes;
            tile.bind(g);
        }
    }

    /**
     * <h3>execute</h3>
     * <p>
     * Executes the behavior of the current tile and updates the state of the
     * <b>ChameleonTile</b> to the next one.
     * </p>
     * 
     * @param g The <code>QuadLineGraph</code> on which the tile operates.
     */
    @Override
    public void execute(QuadLineGraph g) {
        currentTile.execute(g); // Execute the behavior of the current tile
        updateState(); // Transition to the next state
    }

    /**
     * <h3>updateState</h3>
     * <p>
     * Updates the state of the <b>ChameleonTile</b> to the next one in the
     * sequence.
     * Cycles through the states in a circular manner.
     * </p>
     */
    private void updateState() {
        int currentIndex = currentState.ordinal(); // Get the index of the current state
        currentIndex = (currentIndex + 1) % states.length; // Move to the next state (circular)
        currentState = states[currentIndex]; // Update the current state
        currentTile = tiles.get(currentIndex); // Update the current tile
    }

    /**
     * <h3>getDirection</h3>
     * <p>
     * Returns the direction of the <b>ChameleonTile</b>.
     * </p>
     * 
     * @return The direction of the tile.
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * <h3>getDirectionType</h3>
     * <p>
     * Returns the direction type of the <b>ChameleonTile</b>.
     * </p>
     * 
     * @return The direction type of the tile.
     */
    public DirectionType getDirectionType() {
        return this.directionType;
    }

    /**
     * <h3>getCurrentTile</h3>
     * <p>
     * Returns the current active tile representing the current state.
     * </p>
     * 
     * @return The current active tile.
     */
    public Tile getCurrentTile() {
        return this.currentTile;
    }

    /**
     * <h3>getIcon</h3>
     * <p>
     * Returns the icon of the current tile.
     * </p>
     * 
     * @return The <code>ImageIcon</code> representing the current tile.
     */
    @Override
    public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

    @Override
    public void copyFrom(Tile other) {
        if (other instanceof ChameleonTile) {
            ChameleonTile otherChameleonTile = (ChameleonTile) other;
            this.currentState = otherChameleonTile.currentState;
            this.currentTile = otherChameleonTile.currentTile;
            
        }
    }
}