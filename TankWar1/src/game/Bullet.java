package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;

public class Bullet extends GameObject{
	
	//尺寸
	int width = 5;
	int height = 5;
	//速度
	int speed = 9;
	//方向
	Direction direction;
	
	
	public Bullet(String img, int x, int y, GamePanel gamePanel,Direction direction) {
		super(img, x, y, gamePanel);
		this.direction = direction;
		// TODO 自动生成的构造函数存根
	}
	//画出四个方向的子弹
	public void upward() {
		y -= speed;
	}
	public void downward() {
		y += speed;
	}
	public void leftward() {
		x -= speed;
	}
	public void rightward() {
		x += speed;
	}
	//调用
	public void go() {
		switch(direction) {
		case UP:
			upward();
			break;
		case DOWN:
			downward();
			break;
		case LEFT:
			leftward();
			break;
		case RIGHT:
			rightward();
			break;
		}
		this.hitWall();
		this.moveToBorder();
		this.hitBase();
	}
	
	public void hitBot() {
		ArrayList<Bot> bots = this.gamePanel.botList;
		for(Bot bot:bots) {
			if(this.getRec().intersects(bot.getRec())) {
				this.gamePanel.blastList.add(new Blast("",bot.x,bot.y,this.gamePanel));
				this.gamePanel.botList.remove(bot);
				this.gamePanel.removeList.add(this);
				break;
			}
		}
	}
	public void hitBot1() {
		ArrayList<Bot1> bot1s = this.gamePanel.bot1List;
		
		for(Bot1 bot1:bot1s) {
			if(this.getRec().intersects(bot1.getRec())) {				
				this.gamePanel.removeList.add(this);					
				this.gamePanel.bot1List.remove(bot1);
				this.gamePanel.botList.add(new Bot("images/BotUp.png",bot1.x,bot1.y,this.gamePanel,
						"images/BotUp.png","images/BotLeft.png",
						"images/BotRight.png","images/BotDown.png"));
				//this.gamePanel.blastList.add(new Blast("",bot1.x,bot1.y,this.gamePanel));
				break;
			}
		}
	}
	
	//子弹与墙壁碰撞检测
	public void hitWall() {
		//围墙列表
		ArrayList<Wall> walls = this.gamePanel.wallList;
		ArrayList<Wall1> wall1s = this.gamePanel.wall1List;
		ArrayList<Grass> grasss = this.gamePanel.grassList;
		ArrayList<Fe> fes = this.gamePanel.feList;
		ArrayList<Water> waters = this.gamePanel.waterList;
		//遍历列表
		for(Wall wall:walls) {
			//与每一个围墙进行碰撞检测
			if(this.getRec().intersects(wall.getRec())) {
				//删去围墙和子弹
				this.gamePanel.wallList.remove(wall);
				this.gamePanel.removeList.add(this);
				//停止循环
				break;
			}
		}
		for(Wall1 wall1:wall1s) {
			//与每一个围墙进行碰撞检测
			if(this.getRec().intersects(wall1.getRec())) {
				//删去围墙和子弹
				this.gamePanel.wall1List.remove(wall1);
				this.gamePanel.removeList.add(this);
				//停止循环
				break;
			}
		}
		//钢
		for(Fe fe:fes) {
			if(this.getRec().intersects(fe.getRec())) {
				this.gamePanel.removeList.add(this);
				break;
			}
		}

	}
	
	public void hitBase() {
		ArrayList<Base> baseList = this.gamePanel.baseList;
		for(Base base:baseList) {
			if(this.getRec().intersects(base.getRec())) {
				this.gamePanel.baseList.remove(base);
				this.gamePanel.removeList.add(this);
				break;
			}
		}
	}
	
	public void moveToBorder() {
		if(x < 0 || x + width > this.gamePanel.getWidth()) {
			this.gamePanel.removeList.add(this);
		}
		if(y < 0 || y + height > this.gamePanel.getHeight()) {
			this.gamePanel.removeList.add(this);
		}
	}
	
	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		g.drawImage(img, x, y,  null);
		this.go();
		this.hitBot();
		this.hitBot1();
		this.hitWall();
		this.hitBase();
	}


	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return new Rectangle(x, y, width, height);
	}
	

}
