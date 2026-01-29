package com.parichay.gaming.sprites;

import javax.swing.ImageIcon;

public class Enemy extends Sprite {
	public Enemy(int x,int speed) {
		h=200;
		w=200;
		this.x=x;
		this.speed=speed;
		y=100;
		image=new ImageIcon(Player.class.getResource("enemy.gif"));
		
	}
	public void move() {
		if(y>900) {
			y=0;
		}
    y=y+speed;
	}
}
