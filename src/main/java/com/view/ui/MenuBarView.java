package com.view.ui;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

import com.core.Level;

public class MenuBarView extends JMenu{
	private Level level;
	private JMenuItem undo;
	private JMenuItem redo;
	private JMenuItem exit;
	private JMenuItem settings;

	public MenuBarView (Level level) {
		this.level = level;
		this.undo = new JMenuItem("Undo");
		this.redo = new JMenuItem("Redo");
		this.exit = new JMenuItem("Exit");
		this.settings = new JMenuItem("Settings");
	}

	public JMenuItem getUndo() {
		return this.undo;
	}
	public JMenuItem getRedo() {
		return this.redo;
	}
	public JMenuItem getExit() {
		return this.exit;
	}
	public JMenuItem getSettings() {
		return this.settings;
	}
	public Level getLevel() {
		return this.level;
	}
}
