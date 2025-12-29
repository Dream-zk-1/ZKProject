/**
 * 
 */
package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.*;
import java.awt.Point;

/**
 * @author 梦言
 *
 */
public class Bot extends Tank{

	 int moveTime = 0;

	public Bot(String img, int x, int y, GamePanel gamePanel, String upImg, String leftImg, String rightImg,
			String downImg) {
		super(img, x, y, gamePanel, upImg, leftImg, rightImg, downImg);
		// TODO 自动生成的构造函数存根
	}
	
	public Direction getRandomDirection() {
		Random random = new Random();
		int rnum = random.nextInt(4);
		switch(rnum) {
		case 0:
			return Direction.DOWN;
		case 1:
			return Direction.LEFT;
		case 2:
			return Direction.RIGHT;
		case 3:
			return Direction.UP;
		default:
			return null;
		}
	}
	
	public void go() {
		attack();
		if(moveTime >= 20) {
			direction = getRandomDirection();
			moveTime = 0;
		}else {
			moveTime++;
		}
		switch(direction) {
		case DOWN:
			downward();
			break;
		case LEFT:
			leftward();
			break;
		case RIGHT:
			rightward();
			break;
		case UP:
			upward();
			break;
		
		}
	}

	public void attack() {
		Point p = getHeadPoint();
		Random random = new Random();
		int rnum = random.nextInt(400);
		if(rnum < 4) {
			this.gamePanel.bulletList.add(new EnemyBullet("images/botzD.png",p.x,p.y,this.gamePanel,direction));
		}
	}
	public void hitPlayer() {
		ArrayList<Tank> players = this.gamePanel.playerList;		
		for(Tank player:players) {
			if(this.getRec().intersects(player.getRec())) {
				this.gamePanel.playerList.remove(player);
				this.gamePanel.blastList.add(new Blast("",player.x,player.y,this.gamePanel));
				player.alive = false;
				break;
			}
		}
	}
	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		g.drawImage(img, x, y, null);
		go();
		this.hitPlayer();
	}

	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return new Rectangle(x,y,width,height) ;
	}

}
