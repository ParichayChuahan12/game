package com.parichay.gaming.sprites;

import javax.swing.ImageIcon;

public class Player extends Sprite {

public Player() {
	h=200;
	w=200;
	x=100;
	y=500;
	image=new ImageIcon(Player.class.getResource("Player.gif"));
	
}
public void move() {
	if(x==0) {
		x=1500;
	}
	x=x+speed;
}
public boolean outofscreen() {
	return x>1500;
}

}
