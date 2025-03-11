package com.view.ui;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import com.core.Level;

public class MenuBarView extends JMenuBar{
	private Level level;
	private JMenuItem undo;
	private JMenuItem redo;
	private JMenuItem exit;
	private JMenuItem settings;

	public MenuBarView (Level level) {
		JMenu menu = new JMenu();
		this.level = level;
		this.undo = new JMenuItem("Undo");
		this.redo = new JMenuItem("Redo");
		this.exit = new JMenuItem("Exit");
		this.settings = new JMenuItem("Settings");
		menu.add(this.undo);
		menu.add(this.redo);
		menu.add(this.exit);
		menu.add(this.settings);
		this.add(menu);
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
