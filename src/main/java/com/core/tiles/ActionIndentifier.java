package com.core.tiles;

import java.util.Objects;

public class ActionIndentifier {
	public enum Action {
		ROTATION,
		TRANSLATION
	}

	private final int i;
	private final int j;
	private final Action action;

	public ActionIndentifier(int i, int j, Action action) {
		this.i = i;
		this.j = j;
		this.action = action;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		ActionIndentifier other = (ActionIndentifier) obj;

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
		return this.i + "_" + this.j + "-" + this.action;
	}
}