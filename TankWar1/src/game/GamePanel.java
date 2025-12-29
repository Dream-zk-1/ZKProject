 package game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class GamePanel extends JFrame{
	
	//窗口长宽
	int width = 800;
	int hight = 610;
	//定义双缓存图片
	Image offScreemImage = null;
	//指针图片
	Image select = Toolkit.getDefaultToolkit().getImage("images/woTankRight.png");
	//指针初始纵坐标
	int y = 475;
	//游戏模式 0 游戏开始， 1 单人模式， 2 双人模式
	public int state = 0;
	//游戏是否开始
	private boolean start = false;
	//临时变量
	private int a = 1;
	//重绘次数
	int count = 0;
	//已生成敌人数量
	int enemyCount = 0;
	
	BufferedImage bg = null;
	BufferedImage bg2 = null;
	BufferedImage bg3 = null;
	BufferedImage bg4 = null;
	
	//添加元素列表
	ArrayList<Bullet> bulletList = new ArrayList<Bullet>();
	ArrayList<Bot> botList = new ArrayList<Bot>();
	ArrayList<Bot1> bot1List = new ArrayList<Bot1>();
	ArrayList<Bullet> removeList = new ArrayList<Bullet>();
	ArrayList<Tank> playerList = new ArrayList<Tank>();
	ArrayList<Wall> wallList = new ArrayList<Wall>();
	ArrayList<Wall1> wall1List = new ArrayList<Wall1>();
	ArrayList<Grass> grassList = new ArrayList<Grass>();
	ArrayList<Fe> feList = new ArrayList<Fe>();
	ArrayList<Water> waterList = new ArrayList<Water>();
	ArrayList<Base> baseList = new ArrayList<Base>();
	ArrayList<Blast> blastList = new ArrayList<Blast>();
	ArrayList<Dj> djList = new ArrayList<Dj>();
	ArrayList<Dj1> dj1List = new ArrayList<Dj1>();
	//PlayerOne
	PlayerOne playerOne = new PlayerOne("images/woTankUp.png",330,570,this,
			"images/woTankUp.png","images/woTankLeft.png",
			"images/woTankRight.png","images/woTankDown.png");
	//Player2
	PlayerTwo playerTwo = new PlayerTwo("images/Player2Up.png",470,570,this,
			"images/Player2Up.png","images/Player2Left.png",
			"images/Player2Right.png","images/Player2Down.png");
	//Bot
	Bot bot = new Bot("images/BotUp.png",500,110,this,
			"images/BotUp.png","images/BotLeft.png",
			"images/BotRight.png","images/BotDown.png");
	//Bot1
	Bot1 bot1 = new Bot1("images/bot1Up.jpg",500,110,this,
			"images/bot1Up.jpg","images/bot1Left.jpg",
			"images/bot1Right.jpg","images/bot1Down.jpg");
	//Base
	Base base = new Base("images/home.png",400,570,this);
	
	//Dj
	Dj dj = new Dj("images/Dj.png",550,570,this);
	//Dj1
	Dj1 dj1 = new Dj1("images/Dj1.png",550,570,this);
	
	//窗口的启动方法
	public void launch() {
		//标题
		setTitle("坦克大战");
		//窗口初始大小
		setSize(width,hight);
		//使屏幕居中
		setLocationRelativeTo(null);
		//添加关闭事件
		setDefaultCloseOperation(3);
		//用户不能调整大小
		setResizable(false);
		//使窗口可见
		setVisible(true);
		//添加键盘监视器
		this.addKeyListener(new GamePanel.KeyMonitor());
		
		//添加围墙
		for(int i = 0;i < 27;i++) {
			wallList.add(new Wall("images/walls.png",i*30,170,this));
		}
		
		
		int g1 = 355;
		int g2 = 445;
		for(int i = 0;i < 6;i++) {
			grassList.add(new Grass("images/Grass.png",g1-=30,525,this));
		}
		for(int i = 0;i < 6;i++) {
			grassList.add(new Grass("images/Grass.png",g2+=30,525,this));
		}
		for(int i = 0;i < 27;i++) {
			if(i < 3) {
				wallList.add(new Wall("images/walls.png",i*30,495,this));
			}
			else if(i > 2 && i < 23) {
				grassList.add(new Grass("images/Grass.png",i*30,495,this));
			}
			else {
				wallList.add(new Wall("images/walls.png",i*30,495,this));
			}
			
		}
		for(int i = 0;i < 27;i++) {
			if(i < 3) {
				wallList.add(new Wall("images/walls.png",i*30,465,this));
			}
			else if(i > 2 && i < 5) {
				grassList.add(new Grass("images/Grass.png",i*30,465,this));
			}
			else if(i > 4 && i < 11) {
				wall1List.add(new Wall1("images/walls1.png",i*30,465,this));
			}
			else if(i > 10 && i < 15) {
				feList.add(new Fe("images/fe.png",i*30,465,this));
			}
			else if(i > 14 && i < 21) {
				wall1List.add(new Wall1("images/walls1.png",i*30,465,this));
			}
			else if(i > 20 && i < 23) {
				grassList.add(new Grass("images/Grass.png",i*30,465,this));
			}
			else {
				wallList.add(new Wall("images/walls.png",i*30,465,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 4 && i < 21) {
				wallList.add(new Wall("images/walls.png",i*30,435,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 4 && i < 9) {
				wallList.add(new Wall("images/walls.png",i*30,405,this));
			}
			else if(i> 8 && i < 11) {
				feList.add(new Fe("images/fe.png",i*30,405,this));
			}
			else if(i > 12 && i < 14) {
				wallList.add(new Wall("images/walls.png",i*30,405,this));
			}
			else if(i > 15 && i < 18) {
				feList.add(new Fe("images/fe.png",i*30,405,this));
			}
			else if(i > 17 && i < 21) {
				wallList.add(new Wall("images/walls.png",i*30,405,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 2 && i < 9) {
				wallList.add(new Wall("images/walls.png",i*30,375,this));
			}
			else if(i > 8 && i < 13) {
				feList.add(new Fe("images/fe.png",i*30,375,this));
			}
			else if(i > 12 && i < 14) {
				wallList.add(new Wall("images/walls.png",i*30,375,this));
			}
			else if(i > 13 && i < 18) {
				feList.add(new Fe("images/fe.png",i*30,375,this));
			}
			else if(i > 17 && i < 24) {
				wallList.add(new Wall("images/walls.png",i*30,375,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 1 && i <8) {
				wall1List.add(new Wall1("images/walls1.png",i*30,345,this));
			}
			else if(i > 7 && i < 10) {
				wallList.add(new Wall("images/walls.png",i*30,345,this));
			}
			else if(i > 9 && i < 22) {
				waterList.add(new Water("images/water.png",i*30,345,this));
			}
			else  {
				wallList.add(new Wall("images/walls.png",i*30,345,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i < 2) {
				wallList.add(new Wall("images/walls.png",i*30,315,this));
			}
			else if(i > 1 && i < 8) {
				
			}
			else if(i > 7 && i < 10) {
				wallList.add(new Wall("images/walls.png",i*30,315,this));
			}
			else if(i > 9 && i < 12) {
				grassList.add(new Grass("images/Grass.png",i*30,315,this));
			}
			else if(i > 11 && i < 16) {
				feList.add(new Fe("images/fe.png",i*30,315,this));
			}
			else if(i > 15 && i < 18) {
				grassList.add(new Grass("images/Grass.png",i*30,315,this));
			}
			else if(i > 17 && i < 20) {
				wallList.add(new Wall("images/walls.png",i*30,315,this));
			}
			else if(i > 19 && i < 22) {
				
			}
			else {
				wallList.add(new Wall("images/walls.png",i*30,315,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i < 2) {
				wallList.add(new Wall("images/walls.png",i*30,285,this));
			}
			else if(i > 1 && i < 8) {
				
			}
			else if(i > 7 && i < 10) {
				wallList.add(new Wall("images/walls.png",i*30,285,this));
			}
			else if(i > 9 && i < 16) {
				grassList.add(new Grass("images/Grass.png",i*30,285,this));
			}
			else if(i > 15 && i < 18) {
				wallList.add(new Wall("images/walls.png",i*30,285,this));
			}
			else if(i > 17 && i < 24) {
				
			}
			else {
				wallList.add(new Wall("images/walls.png",i*30,285,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 0 && i < 2) {
				wallList.add(new Wall("images/walls.png",i*30,255,this));
			}
			else if(i > 1 && i < 8) {
				
			}
			else if(i > 7 && i < 10) {
				wallList.add(new Wall("images/walls.png",i*30,255,this));
			}
			else if(i > 10 && i < 15) {
				grassList.add(new Grass("images/Grass.png",i*30,255,this));
			}
			else if(i > 15 && i < 18) {
				wallList.add(new Wall("images/walls.png",i*30,255,this));
			}
			else if(i > 17 && i < 24) {
				
			}
			else if(i > 23){
				wallList.add(new Wall("images/walls.png",i*30,255,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 1 && i < 4) {
				wallList.add(new Wall("images/walls.png",i*30,225,this));
			}
			else if(i > 5 && i < 8) {
				wallList.add(new Wall("images/walls.png",i*30,225,this));
			}
			else if(i > 11 && i < 14) {
				grassList.add(new Grass("images/Grass.png",i*30,225,this));
			}
			else if(i > 17 && i < 20) {
				wallList.add(new Wall("images/walls.png",i*30,225,this));
			}
			else if(i > 21 && i < 24) {
				wallList.add(new Wall("images/walls.png",i*30,225,this));
			}
		}
		for(int i = 0;i < 27;i++) {
			if(i > 3 && i < 6) {
				wallList.add(new Wall("images/walls.png",i*30,195,this));
			}
			else if(i > 19 && i < 22) {
				wallList.add(new Wall("images/walls.png",i*30,195,this));
			}
		}
		//grassList.add(new Grass("images/Grass.png",90,465,this));
		//grassList.add(new Grass("images/Grass.png",690,465,this));
		
		//基地围墙
		wallList.add(new Wall("images/walls.png",370,570,this));
		wallList.add(new Wall("images/walls.png",370,540,this));
		wallList.add(new Wall("images/walls.png",400,540,this));
		wallList.add(new Wall("images/walls.png",430,540,this));
		wallList.add(new Wall("images/walls.png",430,570,this));
		//添加基地
		baseList.add(base);
		//
		//dj1List.add(dj1);
		//重绘
		while(true) {
			//游戏胜利判定
			if((botList.size() + bot1List.size()) == 0 && enemyCount == 10) {
				state = 5;
			}
			//游戏失败判定
			if((playerList.size() == 0 && (state == 1 || state == 2)) || baseList.size() == 0) {
				state = 4;
			}
			//添加电脑坦克
			if(count % 100 == 1 && enemyCount < 5 && (state == 1 || state == 2)) {
				Random random = new Random();
				int rnum = random.nextInt(700);
				botList.add(new Bot("images/BotUp.png",rnum+50,110,this,
						"images/BotUp.png","images/BotLeft.png",
						"images/BotRight.png","images/BotDown.png"));
				enemyCount++;
			}
			else if(count % 100 == 1 && (enemyCount >= 5 && enemyCount < 10) && (state == 1 || state == 2)) {
				Random random = new Random();
				int rnum = random.nextInt(700);
				bot1List.add(new Bot1("images/Bot1Up.png",rnum+50,110,this,
						"images/Bot1Up.png","images/Bot1Left.png",
						"images/Bot1Right.png","images/Bot1Down.png"));
				enemyCount++;
			}
			//添加道具
			
			if(count % 100 == 1 && (state == 1 || state == 2) ) {
				Random random = new Random();
				int rnum = random.nextInt(500);
				djList.add(new Dj("images/Dj.png",rnum+50,rnum+50,this));
				Timer timer = new Timer();
			    timer.schedule(new TimerTask() {
			    	public void run() {
			    		System.out.println("-------任务执行--------");
			    		djList.removeAll(djList);
			    		/*dj1List = djList;
			    		for(Dj dj1:dj1List) {
			    			dj1List.remove(dj1);
			    		}*/
			    		
			    	}
			    }, 4500);
				
			}
			if(count % 100 == 1 && (state == 1 || state == 2) ) {
				Random random = new Random();
				int rnum = random.nextInt(500);
				djList.add(new Dj("images/Dj1.png",rnum+50,rnum+50,this));
				Timer timer = new Timer();
			    timer.schedule(new TimerTask() {
			    	public void run() {
			    		System.out.println("-------任务执行--------");
			    		dj1List.removeAll(dj1List);
			    	}
			    }, 4500);				
			}
			repaint();
			try {
				bg = ImageIO.read(new File("images/BackGround.jpg"));
				bg2 = ImageIO.read(new File("images/Title.png"));
				bg3 = ImageIO.read(new File("images/over.png"));
				bg4 = ImageIO.read(new File("images/win.png"));
				Thread.sleep(25);
			}catch(Exception e){
				e.printStackTrace();
			}

		}
	}
	
	//paint()方法
	@Override
	public void paint(Graphics g) {
		//System.out.print(bulletList.size());
		//创建和容器一样大小的Image图片
		if(offScreemImage == null) {
			offScreemImage = this.createImage(width, hight);
		}
		//获取该图片的画笔
		Graphics gImage = offScreemImage.getGraphics();
		//设置背景颜色
		gImage.setColor(Color.gray);
		//填充整个画布
		gImage.fillRect(0, 0, width, hight);
		//改变画笔颜色
		gImage.setColor(Color.blue);
		//改变文字大小和样式
		gImage.setFont(new Font("仿宋",Font.BOLD,50));
		//state = 0，游戏未开始
		if(state == 0) {
			//添加文字
			/*gImage.drawString("选择游戏模式", 220, 100);
			gImage.drawString("单人模式", 220, 200);
			gImage.drawString("双人模式", 220, 300);
			gImage.drawString("按1，2选择模式，按回车开始游戏", 0, 400);*/
			gImage.drawImage(bg2,0,0,null);
			
			//绘制指针
			//gImage.drawImage(select, 160, y, null);
			gImage.drawImage(select, 180, y, null);
		}//state == 1/2，游戏开始
		else if(state == 1 || state == 2) {
			/*gImage.drawString("游戏开始", 220, 100);
			if(state == 1) {
				gImage.drawString("单人模式", 220, 200);
			}
			else {
				gImage.drawString("双人模式", 220, 200);
			}*/
			gImage.drawImage(bg,0,0,null);
			gImage.setFont(new Font("仿宋",Font.BOLD,30));
			gImage.setColor(Color.red);
			gImage.drawString("剩余敌人" + (botList.size() + bot1List.size()), 0, 50);
			
			
			//添加游戏元素
			for(Tank player:playerList) {
				player.paintSelf(gImage);
			}
			//playerOne.paintSelf(gImage);
			//playerOne.move();
			for(Bullet bullet:bulletList) {
				bullet.paintSelf(gImage);	
			}
			bulletList.removeAll(removeList);
			for(Bot bot: botList) {
				bot.paintSelf(gImage);
			}
			for(Bot1 bot1: bot1List) {
				bot1.paintSelf(gImage);
			}
			
			for(Wall wall:wallList) {
				wall.paintSelf(gImage);
			}
			for(Wall1 wall1:wall1List) {
				wall1.paintSelf(gImage);
			}
			for(Grass grass:grassList) {
				grass.paintSelf(gImage);
			}
			for(Fe fe:feList) {
				fe.paintSelf(gImage);
			}
			for(Water water:waterList) {
				water.paintSelf(gImage);
			}
			for(Base base:baseList) {
				base.paintSelf(gImage);
			}
			for(Blast blast:blastList) {
				blast.paintSelf(gImage);
			}
			for(Dj dj:djList) {
				dj.paintSelf(gImage);
			}
			for(Dj1 dj1:dj1List) {
				dj1.paintSelf(gImage);
			}
			//重绘一次
			count++;
		}
		else if (state == 3) {
			gImage.drawString("游戏暂停", 220, 100);
		}
		else if (state == 4) {
			//gImage.drawString("游戏失败", 220, 100);
			gImage.drawImage(bg3,0,0,null);
		}
		else if (state == 5) {
			//gImage.drawString("游戏胜利", 220, 100);
			gImage.drawImage(bg4,0,0,null);
		}
		/**将缓存区绘制好的图形整个绘制到容器的画布中*/
		g.drawImage(offScreemImage, 0, 0, null);
	}
	
	//键盘监视器
	class KeyMonitor extends KeyAdapter{
		//按下键盘
		@Override
		public void keyPressed(KeyEvent e) {
			//返回键值
			//System.out.println(e.getKeyChar());
			int key = e.getKeyCode();
			switch(key) {
			case KeyEvent.VK_1:
				a = 1;
				y = 475;
				break;
			case KeyEvent.VK_2:
				a = 2;
				y = 560;
				break;
			case KeyEvent.VK_ENTER:
				state = a;
				playerList.add(playerOne);
				//playerTwo
				if(state == 2) {
					playerList.add(playerTwo);
					playerTwo.alive = true;
				}
				playerOne.alive = true;
				
				break;
			case KeyEvent.VK_P:
				if(state != 3) {
					a = state;
					state = 3;
				}
				else{
					state = a;
					if(a == 0) {
						a = 1;
					}
				}
			default:
				playerOne.keyPressed(e);
				playerTwo.keyPressed(e);
			}
		}
		//松开键盘
		@Override
		public void keyReleased(KeyEvent e) {
			playerOne.keyReleased(e);
			playerTwo.keyReleased(e);
		}
	}
	
	//main
	public static void main(String[] args) {
		GamePanel gp = new GamePanel();
		gp.launch();
	}

}
