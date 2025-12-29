package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;

public class EnemyBullet extends Bullet{

	public EnemyBullet(String img, int x, int y, GamePanel gamePanel, Direction direction) {
		super(img, x, y, gamePanel, direction);
		// TODO 自动生成的构造函数存根
	}
	
	public void hitPlayer() {
		ArrayList<Tank> players = this.gamePanel.playerList;
		
		for(Tank player:players) {
			if(this.getRec().intersects(player.getRec())) {
				this.gamePanel.blastList.add(new Blast("",player.x,player.y,this.gamePanel));
				this.gamePanel.playerList.remove(player);
				this.gamePanel.removeList.add(this);
				player.alive = false;
				break;
			}
		}
	}
	
	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		g.drawImage(img, x, y,  null);
		this.go();
		this.hitPlayer();
	}

	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return new Rectangle(x, y, width, height);
	}
}
