package com.parichay.gaming;

import javax.swing.JFrame;

public class GameFrame extends JFrame {
	GameFrame(){
		
		
		setTitle("game for lodu");
		setSize(1500, 920);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Board board = new Board();
        add(board);
		setVisible(true);
		setLocationRelativeTo(null);
		setResizable(false);
		
	}

	public static void main(String[] args) {
	new GameFrame();
	

	}

}
