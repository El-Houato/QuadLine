package com.view.ui;

import javax.swing.ImageIcon;
import java.awt.Point;
import com.core.tiles.Tile;

public class TileModel {
	private ImageIcon icon;
	private String pos;
	private Tile tile;
	private Point point;

	public TileModel(ImageIcon icon, int x, int y, Tile tile) {
		this.icon = icon;
		this.pos = "Pos: ( "+ x + ", "+ y + " )";
		this.tile = tile;
	}

	//Getters
	public Tile getTile() {
		return this.tile;
	}
	public Point getPoint() {
		return this.point;
	}
	public ImageIcon getIcon() {
		return this.icon;
	}
	public String getPos() {
		return this.pos;
	}

	//Setter
	public void setPoint(Point p) {
		this.point = p;
	}
}
