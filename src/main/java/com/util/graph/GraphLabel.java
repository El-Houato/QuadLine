package com.util.graph;

import java.util.Objects;

/**
 * Represents a labeled connection in a graph, with coordinates and an action
 * type.
 * 
 * @author Maxence ABRILE
 * @since 2025-03-22
 */
public class GraphLabel {
	private static int labelsCount = 0;
	private final int id;

	/**
	 * Defines the possible actions associated with a graph label.
	 */
	public enum Action {
		// DIRECT ACTIONS
		DIRECT_CLOCKWISE_ROTATION,
		DIRECT_COUNTER_CLOCKWISE_ROTATION,
		DIRECT_WEAK_TRANSLATION,
		DIRECT_STRONG_TRANSLATION,

		// INDIRECT ACTIONS
		INDIRECT_CLOCKWISE_ROTATION,
		INDIRECT_COUNTER_CLOCKWISE_ROTATION,
		INDIRECT_WEAK_TRANSLATION,
		INDIRECT_STRONG_TRANSLATION;
	}

	private final int i;
	private final int j;
	private final Action action;
	private boolean isReversedAction = false;
	private boolean isRedoneAction = false;

	/**
	 * Getters and setters.
	 * 
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-26
	 */
	public boolean isRedoneAction() {
		return this.isRedoneAction;
	}

	public boolean isReversedAction() {
		return this.isReversedAction;
	}

	// Setters:
	public void setReversedAction(boolean isReversed) {
		this.isReversedAction = isReversed;
	}

	public void setIsRedoneAction(boolean isRedone) {
		this.isRedoneAction = isRedone;
	}

	/**
	 * Constructs a GraphLabel with the specified coordinates and action.
	 * 
	 * @param i      The x-coordinate
	 * @param j      The y-coordinate
	 * @param action The associated action
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public GraphLabel(int i, int j, Action action) {
		this.i = i;
		this.j = j;
		this.action = action;

		this.id = GraphLabel.labelsCount++;
	}

	public int getId() {
		return this.id;
	}

	public int[] getCoords() {
		return new int[] { this.i, this.j };
	}

	public int[] getRealCoords() {
		return new int[] { this.j / 2, this.i / 2 };
	}

	/**
	 * Checks if this GraphLabel is equal to another object.
	 * 
	 * @param obj The object to compare with
	 * @return True if both objects are equal, otherwise false
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || this.getClass() != obj.getClass())
			return false;
		GraphLabel other = (GraphLabel) obj;

		return (this.i == other.i
				&& j == other.j
				&& this.action == other.action);
	}

	/**
	 * Generates a hash code for this GraphLabel.
	 * 
	 * @return The hash code
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@Override
	public int hashCode() {
		return Objects.hash(this.i, this.j, this.action);
	}

	/**
	 * Returns a string representation of the GraphLabel.
	 * 
	 * @return The string representation
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@Override
	public String toString() {
		return "[(" + this.i + ", " + this.j + "): " + this.action + "]";
	}

	/**
	 * Creates a copy of this GraphLabel.
	 * 
	 * @return A new GraphLabel instance with the same properties
	 * 
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22
	 */
	public GraphLabel copy() {
		return new GraphLabel(this.i, this.j, this.action);
	}

	/**
	 * Returns a new GraphLabel with the reversed action.
	 * 
	 * @return A GraphLabel with the opposite action type
	 * 
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22
	 */
	public GraphLabel getReversedAction() {
		switch (this.action) {
			case DIRECT_CLOCKWISE_ROTATION:
				return new GraphLabel(this.i, this.j, Action.INDIRECT_CLOCKWISE_ROTATION);

			case DIRECT_COUNTER_CLOCKWISE_ROTATION:
				return new GraphLabel(this.i, this.j, Action.INDIRECT_COUNTER_CLOCKWISE_ROTATION);

			case DIRECT_WEAK_TRANSLATION:
				return new GraphLabel(this.i, this.j, Action.INDIRECT_WEAK_TRANSLATION);

			case DIRECT_STRONG_TRANSLATION:
				return new GraphLabel(this.i, this.j, Action.INDIRECT_STRONG_TRANSLATION);

			case INDIRECT_CLOCKWISE_ROTATION:
				return new GraphLabel(this.i, this.j, Action.DIRECT_CLOCKWISE_ROTATION);

			case INDIRECT_COUNTER_CLOCKWISE_ROTATION:
				return new GraphLabel(this.i, this.j, Action.DIRECT_COUNTER_CLOCKWISE_ROTATION);

			case INDIRECT_WEAK_TRANSLATION:
				return new GraphLabel(this.i, this.j, Action.DIRECT_WEAK_TRANSLATION);

			case INDIRECT_STRONG_TRANSLATION:
				GraphLabel reversedLabel = new GraphLabel(this.i, this.j, Action.DIRECT_STRONG_TRANSLATION);
				reversedLabel.setReversedAction(true);
				return reversedLabel;
		}

		return null;
	}

	/**
	 * Determines if the action of this GraphLabel is a direct action.
	 * 
	 * @return True if the action is direct, otherwise false
	 * 
	 * @author Sarah EL MAHBOUB
	 * @since 2025-03-22
	 */
	public boolean isDirectAction() {
		switch (this.action) {
			case DIRECT_CLOCKWISE_ROTATION:
			case DIRECT_COUNTER_CLOCKWISE_ROTATION:
			case DIRECT_WEAK_TRANSLATION:
			case DIRECT_STRONG_TRANSLATION:
				return true;
			default:
				return false;
		}
	}

	/**
	 * Determines if the action is a strong translation.
	 * 
	 * @return boolean
	 * 
	 * @author ABRILE Maxence
	 * @since 2025-05-10
	 */
	public boolean isStrongTranslation() {
		switch (this.action) {
			case DIRECT_STRONG_TRANSLATION:
			case INDIRECT_STRONG_TRANSLATION:
				return true;
			default:
				return false;
		}
	}

	/**
	 * Determines if the action is a strong translation.
	 * 
	 * @return boolean
	 * 
	 * @author ABRILE Maxence
	 * @since 2025-05-10
	 */
	public boolean isWeakTranslation() {
		switch (this.action) {
			case DIRECT_WEAK_TRANSLATION:
			case INDIRECT_WEAK_TRANSLATION:
				return true;
			default:
				return false;
		}
	}
}
