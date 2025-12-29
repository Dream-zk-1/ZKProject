package game;

import java.awt.Graphics;
import java.awt.Rectangle;

public class Wall1 extends Tank{

	public Wall1(String img, int x, int y, GamePanel gamePanel) {
		super(img, x, y, gamePanel, img, img, img, img);
		// TODO 自动生成的构造函数存根
	}

	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		g.drawImage(img, x, y, null);
	}

	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return new Rectangle(x,y,width,height);
	}
	

	
}
