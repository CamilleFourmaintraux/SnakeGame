package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;

public class GamePanel extends JPanel implements Runnable{
	private static final long serialVersionUID = 1L;
	
	final int SCREEN_HEIGHT = 576;
	final int SCREEN_WIDTH = 768;
	
	final int FPS=60;
	
	KeyHandler keyH = new KeyHandler();
	Thread gameThread;
	Player player = new Player(this,this.keyH);
	
	public GamePanel() {
		this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}
	
	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}

	/*@Override
	public void run() {
		double drawInterval = 1000000000/FPS; //On update l'écran tous les 0.01666 secondes.
		double nextDrawTime = System.nanoTime()+drawInterval;
		
		while(gameThread!=null) {
			
			this.update();
			this.repaint();
			
			try {
				double remainingTime = nextDrawTime - System.nanoTime();
				remainingTime = remainingTime/1000000;
				if(remainingTime<0) {
					remainingTime=0;
				}
				Thread.sleep((long)remainingTime);
				
				nextDrawTime+=drawInterval;
				
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
	}*/
	
	@Override
	public void run() {
		double drawInterval = 1000000000/FPS;  //1s en nanosec / nombre de frame par s
		double delta=0;
		long lastTime=System.nanoTime();
		long currentTime;
		long timer=0;
		int drawCount=0;
		
		while(gameThread!=null) {
			
			currentTime=System.nanoTime();
			
			delta+=(currentTime-lastTime)/drawInterval;
			timer+=(currentTime-lastTime);
			lastTime = currentTime;
			
			if(delta >=1) {
				this.update();
				this.repaint();
				delta--;
				drawCount++;
			}
			
			if(timer>=1000000000) {
				System.out.println("FPS:"+drawCount);
				drawCount=0;
				timer=0;
			}
		}
	}
	
	public void update() {
		player.update();
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		
		player.draw(g2);
		
		g2.dispose();
	}
}
