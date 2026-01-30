package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {
	GamePanel gp;
	KeyHandler keyH;
	ArrayList<Integer[]> playerPos;
	int size;
	
	final int PLAYER_WIDTH = 20;
	
	public Player(GamePanel gp, KeyHandler keyH) {
		this.gp=gp;
		this.keyH=keyH;
		this.setDefaultValues();
		this.playerPos = new ArrayList<>();
		this.playerPos.add(new Integer[] {100,100});
		this.playerPos.add(new Integer[] {100,100});
		this.size=20;
	}
	
	public void setDefaultValues() {
		this.x=100;
		this.y=100;
		this.speed=3;
	}
	
	public void update() {
		if(this.playerPos.size()<this.size) this.playerPos.add(new Integer[] {100,100});
		Integer[] actual;
		Integer[] next;
		for (int i=0;i<this.playerPos.size()-1;i++) {
			next=this.playerPos.get(i+1);
			actual=this.playerPos.get(i);
			next[0]=actual[0];
			next[1]=actual[1];
		}
		this.playerPos.get(0)[0]=this.x;
		this.playerPos.get(0)[1]=this.y;
		
		if(keyH.upPressed||keyH.downPressed||keyH.leftPressed||keyH.rightPressed) {
			if(keyH.upPressed) {
				y-=speed;
			}if(keyH.downPressed) {
				y+=speed;
			}if(keyH.leftPressed) {
				x-=speed;
			}if(keyH.rightPressed) {
				x+=speed;
			}
		}
	}
	
	public void draw(Graphics2D g2) {
		g2.setColor(Color.yellow);
		g2.fillRect(x, y, PLAYER_WIDTH, PLAYER_WIDTH);
		g2.setColor(Color.green);
		Integer[] bodyPart;
		for (int i=1;i<this.playerPos.size();i++) {
			bodyPart = this.playerPos.get(i);
			g2.fillRect(bodyPart[0], bodyPart[1], PLAYER_WIDTH, PLAYER_WIDTH);
		}
	}
}
