package com.core.graph;

import java.awt.Point;
import java.util.Objects;

public class GraphLabel {
	public enum Action {
		// DIRECT
		DIRECT_ROTATION,
		DIRECT_TRANSLATION,

		// INDIRECT
		INDIRECT_ROTATION,
		INDIRECT_TRANSLATION
	}

	private final int i;
	private final int j;
	private final Action action;
	private boolean isReversedAction = false;
	private boolean isRedoneAction = false;

	//Getters:
	public Point getPos() {
		return new Point(this.i, this.j);
	}
	public boolean getIsRedoneAction() {
		return this.isRedoneAction;
	}
	public boolean getIsReversedAction() {
		return this.isReversedAction;
	}
	//Setters:
	public void setReversedAction(boolean isReversed) {
		this.isReversedAction = isReversed;
	}
	public void setIsRedoneAction(boolean isRedone) {
		this.isRedoneAction = isRedone;
	}

	public GraphLabel(int i, int j, Action action) {
		this.i = i;
		this.j = j;
		this.action = action;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || this.getClass() != obj.getClass()) return false;
		GraphLabel other = (GraphLabel) obj;

		return (
			this.i == other.i
			&& j == other.j
			&& this.action == other.action
		);
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.i, this.j, this.action);
	}

	@Override
	public String toString() {
		return "[(" + this.i + ", " + this.j + "): " + this.action + "]";
	}

	public GraphLabel getReversedAction() {
		Action resAction = this.action;
		switch (this.action) {
			case DIRECT_ROTATION: 
				resAction = Action.INDIRECT_ROTATION; 
				break;

			case DIRECT_TRANSLATION:
				resAction = Action.INDIRECT_TRANSLATION;
				break;

			case INDIRECT_ROTATION: 
				resAction = Action.DIRECT_ROTATION; 
				break;

			case INDIRECT_TRANSLATION:
				resAction = Action.DIRECT_TRANSLATION;
				break;
		}
		GraphLabel reversedLabel = new GraphLabel(this.i, this.j, resAction);
		reversedLabel.setReversedAction(true);
		return reversedLabel;
	}


}