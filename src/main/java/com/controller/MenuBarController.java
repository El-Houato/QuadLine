package com.controller;

import com.core.Level;
import com.view.ui.LevelPanel;
import com.view.ui.MenuBarView;
import com.view.ui.UndoRedoUI;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuBarController {
	private MenuBarView menu;
	private UndoRedoUI undoRedo;
	private Level level;

	public MenuBarController(MenuBarView menu, LevelPanel levelPanel) {
		this.menu = menu;
		this.level = this.menu.getLevel();
		this.undoRedo = levelPanel.getUndoRedo();
		this.menu.getExit().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Pop up opened!");
			}
		});
		this.menu.getUndo().addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					MenuBarController.this.undoRedo.undoAction();
					System.out.println("Action undone!");
			}
		});
		this.menu.getRedo().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				MenuBarController.this.undoRedo.redoAction();
				System.out.println("Action redone!");
			}
		});
	}
}
