package com.view.ui;

import javax.swing.ImageIcon;
import java.awt.Point;
import com.core.tiles.Tile;

public class TileModel {
	private ImageIcon icon;
	private String pos;
	private String text;
	private Tile tile;
	private Point point;
	boolean empty;

	public TileModel() {
		this.empty = true;
	}

	public TileModel(ImageIcon icon, int x, int y, Tile tile) {
		this.icon = icon;
		this.pos = "Pos: ( "+ x + ", "+ y + " )";
		this.tile = tile;
		this.empty = false;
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
	public String getText() {
		return this.text;
	}
	public boolean getEmpty() {
		return this.empty;
	}

	//Setter
	public void setPoint(Point p) {
		this.point = p;
	}
	public void setIcon(ImageIcon i) {
		this.icon = i;
	}
	public void setPos(String p) {
		this.pos = p;
	}
	public void setTile(Tile t) {
		this.tile = t;
	}
	public void notEmpty() {
		this.empty = false;
	}
	public void setText(String t) {
		this.text = t;
	}
}
