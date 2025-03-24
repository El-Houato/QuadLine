package com.controller;

import com.core.Level;
import com.model.UndoRedoModel;
import com.view.InGameMenuBarView;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuBarController {
	private InGameMenuBarView menu;

	public MenuBarController(InGameMenuBarView menu) {
		this.menu = menu;
		this.menu.getHome().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Pop up opened!");
			}
		});
	}
}
