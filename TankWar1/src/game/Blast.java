package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.Image;

public class Blast extends GameObject{

	//爆炸图集
	static Image[] imgs = new Image[2];
	int explodeCount = 0;
	
	static {
		for(int i = 0; i < 2 ;i++) {
			imgs[i] = Toolkit.getDefaultToolkit().getImage("images/Explode"+(i+1)+".png");
		}
	}
	
	public Blast(String img, int x, int y, GamePanel gamePanel) {
		super(img, x, y, gamePanel);
		// TODO 自动生成的构造函数存根
	}

	@Override
	public void paintSelf(Graphics g) {
		// TODO 自动生成的方法存根
		if(explodeCount < 2) {
			g.drawImage(imgs[explodeCount], x, y, null);
			explodeCount++;
		}
	}

	@Override
	public Rectangle getRec() {
		// TODO 自动生成的方法存根
		return null;
	}

}
