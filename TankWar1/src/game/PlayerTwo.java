package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class PlayerTwo extends Tank {

	public PlayerTwo(String img, int x, int y, GamePanel gamePanel, String upImg, String leftImg, String rightImg,
			String downImg) {
		super(img, x, y, gamePanel, upImg, leftImg, rightImg, downImg);
		// TODO 自动生成的构造函数存根
	}
	//
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		switch(key) {
		case KeyEvent.VK_LEFT:
			left = true;
			break;
		case KeyEvent.VK_DOWN:
			down = true;
			break;
		case KeyEvent.VK_RIGHT:
			right = true;
			break;
		case KeyEvent.VK_UP:
			up = true;
			break;
		case KeyEvent.VK_K:
			attack();
		default:
			break;
		}
	}
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		switch(key) {
		case KeyEvent.VK_LEFT:
			left = false;
			break;
		case KeyEvent.VK_DOWN:
			down = false;
			break;
		case KeyEvent.VK_RIGHT:
			right = false;
			break;
		case KeyEvent.VK_UP:
			
			up = false;
			break;
		default:
			break;
		}
	}
	//调用
	public void move() {
		if(up) {
			upward();
		}
		else if(left) {
			leftward();
		}
		else if(right) {
			rightward();
		}
		else if(down) {
			downward();
		}
	}
	//道具
	public void hitDj() {
		ArrayList<Dj> djList = this.gamePanel.djList;
		ArrayList<Dj1> dj1List = this.gamePanel.dj1List;
		ArrayList<Bot> botList = this.gamePanel.botList;
		ArrayList<Bot1> bot1List = this.gamePanel.bot1List;
		for(Dj dj:djList) {
			if(this.getRec().intersects(dj.getRec())) {
				this.gamePanel.djList.remove(dj);	
				this.gamePanel.bot1List.removeAll(bot1List);
				this.gamePanel.botList.removeAll(botList);
				break;
			}
		}
		for(Dj1 dj1:dj1List) {
			if(this.getRec().intersects(dj1.getRec())) {
				this.gamePanel.dj1List.remove(dj1);
				//删普通墙
				this.gamePanel.wallList.remove(new Wall("images/walls.png",370,570,this.gamePanel));
				this.gamePanel.wallList.remove(new Wall("images/walls.png",370,540,this.gamePanel));
				this.gamePanel.wallList.remove(new Wall("images/walls.png",400,540,this.gamePanel));
				this.gamePanel.wallList.remove(new Wall("images/walls.png",430,540,this.gamePanel));
				this.gamePanel.wallList.remove(new Wall("images/walls.png",430,570,this.gamePanel));
				//变钢
				this.gamePanel.feList.add(new Fe("images/fe.png",370,570,this.gamePanel));
				this.gamePanel.feList.add(new Fe("images/fe.png",370,540,this.gamePanel));
				this.gamePanel.feList.add(new Fe("images/fe.png",400,540,this.gamePanel));
				this.gamePanel.feList.add(new Fe("images/fe.png",430,540,this.gamePanel));
				this.gamePanel.feList.add(new Fe("images/fe.png",430,570,this.gamePanel));
				
				break;
			}

		}
	}

	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		g.drawImage(img, x, y, null);
		this.move();
		this.hitDj();
	}

	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return new Rectangle(x,y,width,height);
	}

}
