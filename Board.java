package com.parichay.gaming;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;

import com.parichay.gaming.sprites.Enemy;
import com.parichay.gaming.sprites.Player;

@SuppressWarnings("serial")
public class Board extends JPanel {
	Timer timer;
    BufferedImage backgroundImage;
    Player player;
    Enemy enemies[]=new Enemy[4];

    public Board() {
        setSize(1500, 920);
        loadBackgroundImage();
        player=new Player();
        forenemy();
        loop();
        
        bindEvents();
        setFocusable(true);
    }
    private void restartGame() {
        player = new Player();
        forenemy();
        timer.start();
    }
    private void restartWithDelay() {
        Timer restartTimer = new Timer(1000, e -> restartGame()); // 3 second delay
        restartTimer.setRepeats(false);
        restartTimer.start();
    }

    private void gameover(Graphics pen) {
    	if(player.outofscreen()) {
    		pen.setFont(new Font("times",Font.BOLD,100));
			pen.setColor(Color.RED);
			
			pen.drawString("WIN",600,900/2);
			timer.stop();
			restartWithDelay();
			return;
			
    	}
    	for(Enemy enemy :enemies) {
    		if(collide(enemy)) {
    			pen.setFont(new Font("times",Font.BOLD,100));
    			pen.setColor(Color.RED);
    			pen.drawString("game over",600,900/2);
    			timer.stop();
    			restartWithDelay();
    			
    		}
    	}
    }
    
    private boolean collide(Enemy enemy) {
    	int disx=Math.abs(player.x-enemy.x);
    	int disy=Math.abs(player.y-enemy.y);
    	int maxh=Math.max(player.h,enemy.h);
    	int maxw=Math.max(player.w,enemy.w);
    	return disx<=maxw-50&&disy<=maxh-100;
    }
    
    
    
    private void bindEvents() {
        setFocusable(true);
        requestFocusInWindow();

        addKeyListener(new KeyListener() {
            
            @Override
            public void keyTyped(KeyEvent e) {
                // Not used in this case
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    player.speed = 0;  // Stop moving when key is released
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    player.speed = -10; // Move left
                } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    player.speed = 30;  // Move right
                }
            }
        });
    }


    private void loadBackgroundImage() {
        try {
            
            backgroundImage = ImageIO.read(Board.class.getResource("game.jpg"));
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            System.out.println("Error loading background image.");
        }
    }
    private void loop() {
    	timer = new Timer(50,(e)->repaint());
    	timer.start();
    }
    private void forenemy() {
    	int gap=300;
    	int x=400;
    	int speed=5;
    	for(int i =0;i<enemies.length;i++) {
    		enemies[i]=new Enemy(x,speed);
    		x=x+gap;
    		speed=speed+5;
    	}
    }
    private void printenemy(Graphics pen) {
    	for(Enemy enemy:enemies) {
    		enemy.draw(pen);
    		enemy.move();
    	}
    }

    @Override
    public void paintComponent(Graphics pen) {
        super.paintComponent(pen);
        
            pen.drawImage(backgroundImage, 0, 0, 1500, 920, null);
            player.draw(pen);
            player.move();
            printenemy(pen);
            gameover(pen);
     
    }
}
