package Dynamic_beat;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.util.ArrayList;

import javax.swing.ImageIcon;

// 游戏类，负责控制游戏的运行
// 继承自Thread类
public class Game extends Thread {
	// 所需要操作的所有元素
	private Image gameInfoImage = new ImageIcon(Main.class.getResource("../images/gameInfo.png")).getImage();
	private Image judgementLineImage = new ImageIcon(Main.class.getResource("../images/judgementLine.png")).getImage();
	private Image noteRouteLineImage = new ImageIcon(Main.class.getResource("../images/noteRouteLine.png")).getImage();
	// private Image noteBasicImage = new
	// ImageIcon(Main.class.getResource("../images/noteBasic.png")).getImage();
	// 载入S、D、F、等的图像
	private Image noteRouteSImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteDImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteFImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteSpace1Image = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteSpace2Image = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteJImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteKImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
	private Image noteRouteLImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();

	// 对用户操作的评价的背景图
	private Image blueFlareImage;
	// 评价的图片
	private Image judgeImage;
	private Image keyPadSImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadDImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadFImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadSpace1Image = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadSpace2Image = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadJImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadKImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	private Image keyPadLImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	// 等级和歌曲名以及歌曲的位置
	private String titleName;
	private String difficulty;
	private String musicLoc; // 为了获取游戏音乐
	private Music gameMusic; // 为了播放游戏音乐

	// 分数
	private int score;
	private int combo;
	// 创建noteList存储要用的note
	ArrayList<Note> noteList = new ArrayList<Note>();

	// 构造方法
	/**
	 * @param titleName
	 * @param difficulty
	 * @param musicLoc
	 */
	public Game(String titleName, String difficulty, String musicLoc) {
		super();
		this.titleName = titleName;
		this.difficulty = difficulty;
		this.musicLoc = musicLoc;
		// 播放游戏音乐
		this.gameMusic = new Music(this.musicLoc, false);
		// gameMusic.start();

	}

	public void screenDraw(Graphics2D g) {
		g.drawImage(noteRouteSImage, 228, 30, null);
		g.drawImage(noteRouteDImage, 332, 30, null);
		g.drawImage(noteRouteFImage, 436, 30, null);
		g.drawImage(noteRouteSpace1Image, 540, 30, null);
		g.drawImage(noteRouteSpace2Image, 640, 30, null);
		g.drawImage(noteRouteJImage, 744, 30, null);
		g.drawImage(noteRouteKImage, 848, 30, null);
		g.drawImage(noteRouteLImage, 952, 30, null);
		g.drawImage(noteRouteLineImage, 224, 30, null);
		g.drawImage(noteRouteLineImage, 328, 30, null);
		g.drawImage(noteRouteLineImage, 432, 30, null);
		g.drawImage(noteRouteLineImage, 536, 30, null);
		g.drawImage(noteRouteLineImage, 740, 30, null);
		g.drawImage(noteRouteLineImage, 844, 30, null);
		g.drawImage(noteRouteLineImage, 948, 30, null);
		g.drawImage(noteRouteLineImage, 1052, 30, null);
		g.drawImage(gameInfoImage, 0, 660, null); // 最下面的一条消除线
		g.drawImage(judgementLineImage, 0, 580, null);
		// 绘制游戏里下落的块
		for (int i = 0; i < noteList.size(); i++) {
			Note note = noteList.get(i); // 获取列表中的note

			if (note.getY() > 620) {
				combo = 0;
				judgeImage = new ImageIcon(Main.class.getResource("../images/judgeMiss.png")).getImage();
			}
			// 判断当下落的块不再继续，从列表中删除
			if (!note.isProceeded()) {
				noteList.remove(i);
				i--;
			} else {
				note.screenDraw(g);
			}
		}
		g.setColor(Color.white); // 设置颜色
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g.setFont(new Font("Arial", Font.BOLD, 30)); // 设置字体
		/*
		 * public Font(String familyName,int style,int size) 设置字体的类型、风格、大小 public void
		 * setFont(Font font)方法将指定组件的字体样式更新
		 */
		g.drawString(titleName, 20, 702);
		g.drawString(difficulty, 1190, 702);
		g.setFont(new Font("Arial", Font.PLAIN, 26));
		g.setColor(Color.DARK_GRAY);
		g.drawString("S", 270, 609);
		g.drawString("D", 374, 609);
		g.drawString("F", 478, 609);
		g.drawString("Space Bar", 580, 609);
		g.drawString("J", 784, 609);
		g.drawString("K", 889, 609);
		g.drawString("L", 993, 609);

		g.drawImage(blueFlareImage, 490, 250, null);// 光晕背景
		g.setColor(Color.LIGHT_GRAY);
		g.setFont(new Font("Elephant", Font.BOLD, 30));
		// 分数
		g.drawString(String.valueOf(score), 565, 702);
		g.setColor(Color.white); // 设置成白色
		g.setFont(new Font("Elephant", Font.BOLD, 50));
		if (true) {
			g.drawString(String.valueOf(combo), 630, 250);
		}

		// 评价
		g.drawImage(judgeImage, 460, 360, null);
		// 键盘反映
		g.drawImage(keyPadSImage, 228, 580, null);
		g.drawImage(keyPadDImage, 332, 580, null);
		g.drawImage(keyPadFImage, 436, 580, null);
		g.drawImage(keyPadSpace1Image, 540, 580, null);
		g.drawImage(keyPadSpace2Image, 640, 580, null);
		g.drawImage(keyPadJImage, 744, 580, null);
		g.drawImage(keyPadKImage, 848, 580, null);
		g.drawImage(keyPadLImage, 952, 580, null);

		g.drawImage(blueFlareImage, 490, 250, null);

	}

	// 按压S键的事件
	public void pressS() {
		judge("S");
		noteRouteSImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadSImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松开S键的事件
	public void releaseS() {
		noteRouteSImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadSImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压D键的事件
	public void pressD() {
		judge("D");
		noteRouteDImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadDImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松开D键的事件
	public void releaseD() {
		noteRouteDImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadDImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压F键的事件
	public void pressF() {
		judge("F");
		noteRouteFImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadFImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松F键的事件
	public void releaseF() {
		noteRouteFImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadFImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压Space键的事件
	public void pressSpace() {
		judge("Space");
		keyPadSpace1Image = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		keyPadSpace2Image = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		noteRouteSpace1Image = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		noteRouteSpace2Image = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松开S键的事件
	public void releaseSpace() {
		noteRouteSpace1Image = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		noteRouteSpace2Image = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadSpace1Image = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
		keyPadSpace2Image = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压J键的事件
	public void pressJ() {
		judge("J");
		noteRouteJImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadJImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松J键的事件
	public void releaseJ() {
		noteRouteJImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadJImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压K键的事件
	public void pressK() {
		judge("K");
		noteRouteKImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadKImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松K键的事件
	public void releaseK() {
		noteRouteKImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadKImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按压L键的事件
	public void pressL() {
		judge("L");
		noteRouteLImage = new ImageIcon(Main.class.getResource("../images/noteRoutePressed.png")).getImage();
		keyPadLImage = new ImageIcon(Main.class.getResource("../images/keyPadPressed.png")).getImage();
		pressMusic(); // 按压声音
	}

	// 松L键的事件
	public void releaseL() {
		noteRouteLImage = new ImageIcon(Main.class.getResource("../images/noteRoute.png")).getImage();
		keyPadLImage = new ImageIcon(Main.class.getResource("../images/keyPadBasic.png")).getImage();
	}

	// 按键声音
	public void pressMusic() {
		new Music("Temporary use Sound.mp3", false).start();
	}

	// 游戏音乐close， 游戏中断
	public void close() {
		gameMusic.close(); // 关闭游戏音乐
		this.interrupt(); // 游戏中断

	}

	public void dropNotes(String titleName) {
//		noteList.add(new Note(220,120,"short"));
//		noteList.add(new Note(332,580,"short"));
//		noteList.add(new Note(436,500,"short"));
//		noteList.add(new Note(540,340,"long"));
//		noteList.add(new Note(744,325,"short"));
//		noteList.add(new Note(848,305,"short"));
//		noteList.add(new Note(952,305,"short"));
//		Note note = new Note(228,0, "short");

		// 这属于什么时间出现什么块
		Beat[] beats = null;
		if (titleName.equals("Smoking") && difficulty.equals("Easy")) {
			int startTime = 4460 - Main.REACH_TIME * 1000; // 2460
			int gap = 125;
			beats = new Beat[] {

					new Beat(startTime + gap * 2, "S"), new Beat(startTime + gap * 4, "D"),
					new Beat(startTime + gap * 6, "D"), new Beat(startTime + gap * 8, "F"),
					new Beat(startTime + gap * 10, "S"), new Beat(startTime + gap * 12, "D"),
					new Beat(startTime + gap * 14, "S"), new Beat(startTime + gap * 16, "J"),
					new Beat(startTime + gap * 18, "J"), new Beat(startTime + gap * 20, "J"),
					new Beat(startTime + gap * 22, "J"), new Beat(startTime + gap * 24, "J"),
					new Beat(startTime + gap * 26, "Space"), new Beat(startTime + gap * 28, "J"),
					new Beat(startTime + gap * 29, "J"), new Beat(startTime + gap * 31, "J"),
					new Beat(startTime + gap * 31, "J"), new Beat(startTime + gap * 31, "F"),
					new Beat(startTime + gap * 38, "S"), new Beat(startTime + gap * 40, "D"),
					new Beat(startTime + gap * 42, "S"), new Beat(startTime + gap * 44, "J"),
					new Beat(startTime + gap * 46, "S"), new Beat(startTime + gap * 48, "D"),
					new Beat(startTime + gap * 50, "D"), new Beat(startTime + gap * 52, "F"),
					new Beat(startTime + gap * 54, "S"), new Beat(startTime + gap * 56, "Space"),
					new Beat(startTime + gap * 58, "J"), new Beat(startTime + gap * 60, "D"),
					new Beat(startTime + gap * 62, "F"), new Beat(startTime + gap * 64, "S"),
					new Beat(startTime + gap * 65, "D"), new Beat(startTime + gap * 65, "S"),
					new Beat(startTime + gap * 65, "S"), new Beat(startTime + gap * 72, "D"),
					new Beat(startTime + gap * 74, "D"), new Beat(startTime + gap * 76, "F"),
					new Beat(startTime + gap * 78, "S"), new Beat(startTime + gap * 80, "D"),
					new Beat(startTime + gap * 82, "S"), new Beat(startTime + gap * 84, "J"),
					new Beat(startTime + gap * 86, "K"), new Beat(startTime + gap * 87, "J"),
					new Beat(startTime + gap * 90, "K"), new Beat(startTime + gap * 91, "L"),
					new Beat(startTime + gap * 94, "Space"), new Beat(startTime + gap * 96, "J"),
					new Beat(startTime + gap * 98, "D"), new Beat(startTime + gap * 100, "S"),
					new Beat(startTime + gap * 102, "D"), new Beat(startTime + gap * 104, "F"),
					new Beat(startTime + gap * 106, "S"), new Beat(startTime + gap * 106, "D"),
					new Beat(startTime + gap * 111, "S"), new Beat(startTime + gap * 112, "J"),
					new Beat(startTime + gap * 114, "S"), new Beat(startTime + gap * 116, "D"),
					new Beat(startTime + gap * 118, "D"), new Beat(startTime + gap * 121, "F"),
					new Beat(startTime + gap * 122, "S"), new Beat(startTime + gap * 124, "K"),
					new Beat(startTime + gap * 125, "J"), new Beat(startTime + gap * 128, "K"),
					new Beat(startTime + gap * 130, "L"), new Beat(startTime + gap * 132, "Space"),
					new Beat(startTime + gap * 134, "J"), new Beat(startTime + gap * 136, "D"),
					new Beat(startTime + gap * 138, "S"), new Beat(startTime + gap * 140, "D"),
					new Beat(startTime + gap * 142, "F"), new Beat(startTime + gap * 144, "S"),
					new Beat(startTime + gap * 146, "D"), new Beat(startTime + gap * 148, "S"),
					new Beat(startTime + gap * 150, "J"), new Beat(startTime + gap * 152, "S"),
					new Beat(startTime + gap * 154, "D"), new Beat(startTime + gap * 156, "D"),
					new Beat(startTime + gap * 158, "F"), new Beat(startTime + gap * 160, "S"),
					new Beat(startTime + gap * 160, "D"), new Beat(startTime + gap * 161, "D"),
					new Beat(startTime + gap * 162, "K"), new Beat(startTime + gap * 166, "Space"),
					new Beat(startTime + gap * 167, "J"), new Beat(startTime + gap * 162, "L"),
					new Beat(startTime + gap * 170, "D"), new Beat(startTime + gap * 171, "D"),
					new Beat(startTime + gap * 172, "K"), new Beat(startTime + gap * 176, "Space"),
					new Beat(startTime + gap * 177, "J"), new Beat(startTime + gap * 172, "L"),
					new Beat(startTime + gap * 180, "D"), new Beat(startTime + gap * 181, "D"),
					new Beat(startTime + gap * 182, "K"), new Beat(startTime + gap * 186, "Space"),
					new Beat(startTime + gap * 187, "J"), new Beat(startTime + gap * 182, "L"),
					new Beat(startTime + gap * 190, "D"), new Beat(startTime + gap * 191, "D"),
					new Beat(startTime + gap * 192, "K"), new Beat(startTime + gap * 196, "Space"),
					new Beat(startTime + gap * 197, "J"), new Beat(startTime + gap * 192, "L"),
					new Beat(startTime + gap * 200, "D"), new Beat(startTime + gap * 201, "D"),
					new Beat(startTime + gap * 202, "K"), new Beat(startTime + gap * 206, "Space"),
					new Beat(startTime + gap * 207, "J"), new Beat(startTime + gap * 202, "L"),
					new Beat(startTime + gap * 210, "D"), new Beat(startTime + gap * 211, "D"),
					new Beat(startTime + gap * 212, "K"), new Beat(startTime + gap * 216, "Space"),
					new Beat(startTime + gap * 217, "J"), new Beat(startTime + gap * 212, "L"),
					new Beat(startTime + gap * 220, "D"), new Beat(startTime + gap * 221, "D"),
					new Beat(startTime + gap * 222, "K"), new Beat(startTime + gap * 226, "Space"),
					new Beat(startTime + gap * 227, "J"), new Beat(startTime + gap * 222, "L"),
					new Beat(startTime + gap * 230, "D"), new Beat(startTime + gap * 231, "D"),
					new Beat(startTime + gap * 232, "K"), new Beat(startTime + gap * 236, "Space"),
					new Beat(startTime + gap * 237, "J"), new Beat(startTime + gap * 232, "L"),
					new Beat(startTime + gap * 240, "D"), new Beat(startTime + gap * 241, "D"),
					new Beat(startTime + gap * 242, "K"), new Beat(startTime + gap * 246, "Space"),
					new Beat(startTime + gap * 247, "J"), new Beat(startTime + gap * 242, "L"),
					new Beat(startTime + gap * 250, "D"), new Beat(startTime + gap * 251, "D"),
					new Beat(startTime + gap * 252, "K"), new Beat(startTime + gap * 256, "Space"),
					new Beat(startTime + gap * 257, "J"), new Beat(startTime + gap * 252, "L"),
					new Beat(startTime + gap * 260, "D"), new Beat(startTime + gap * 261, "D"),
					new Beat(startTime + gap * 262, "K"), new Beat(startTime + gap * 266, "Space"),
					new Beat(startTime + gap * 267, "J"), new Beat(startTime + gap * 262, "L"),
					new Beat(startTime + gap * 270, "D"), new Beat(startTime + gap * 271, "D"),
					new Beat(startTime + gap * 272, "K"), new Beat(startTime + gap * 276, "Space"),
					new Beat(startTime + gap * 277, "J"), new Beat(startTime + gap * 272, "L"),
					new Beat(startTime + gap * 280, "D"), new Beat(startTime + gap * 281, "D"),
					new Beat(startTime + gap * 282, "K"), new Beat(startTime + gap * 286, "Space"),
					new Beat(startTime + gap * 287, "J"), new Beat(startTime + gap * 282, "L"),
					new Beat(startTime + gap * 290, "D"), new Beat(startTime + gap * 291, "D"),
					new Beat(startTime + gap * 292, "K"), new Beat(startTime + gap * 296, "Space"),
					new Beat(startTime + gap * 297, "J"), new Beat(startTime + gap * 292, "L"),
					new Beat(startTime + gap * 300, "D"), new Beat(startTime + gap * 301, "D"),
					new Beat(startTime + gap * 302, "K"), new Beat(startTime + gap * 306, "Space"),
					new Beat(startTime + gap * 307, "J"), new Beat(startTime + gap * 302, "L"),
					new Beat(startTime + gap * 310, "D"), new Beat(startTime + gap * 311, "D"),
					new Beat(startTime + gap * 312, "K"), new Beat(startTime + gap * 316, "Space"),
					new Beat(startTime + gap * 317, "J"), new Beat(startTime + gap * 312, "L"),
					new Beat(startTime + gap * 320, "D"), new Beat(startTime + gap * 321, "D"),
					new Beat(startTime + gap * 322, "K"), new Beat(startTime + gap * 326, "Space"),
					new Beat(startTime + gap * 327, "J"), new Beat(startTime + gap * 322, "L"),
					new Beat(startTime + gap * 330, "D"), new Beat(startTime + gap * 331, "D"),
					new Beat(startTime + gap * 332, "K"), new Beat(startTime + gap * 336, "Space"),
					new Beat(startTime + gap * 337, "J"), new Beat(startTime + gap * 332, "L"),
					new Beat(startTime + gap * 340, "D"), new Beat(startTime + gap * 341, "D"),
					new Beat(startTime + gap * 342, "K"), new Beat(startTime + gap * 346, "Space"),
					new Beat(startTime + gap * 347, "J"), new Beat(startTime + gap * 342, "L"),
					new Beat(startTime + gap * 350, "D"), new Beat(startTime + gap * 351, "D"),
					new Beat(startTime + gap * 352, "K"), new Beat(startTime + gap * 356, "Space"),
					new Beat(startTime + gap * 357, "J"), new Beat(startTime + gap * 352, "L"),
					new Beat(startTime + gap * 360, "D"), new Beat(startTime + gap * 361, "D"),
					new Beat(startTime + gap * 362, "K"), new Beat(startTime + gap * 366, "Space"),
					new Beat(startTime + gap * 367, "J"), new Beat(startTime + gap * 362, "L"),
					new Beat(startTime + gap * 370, "D"), new Beat(startTime + gap * 371, "D"),
					new Beat(startTime + gap * 372, "K"), new Beat(startTime + gap * 376, "Space"),
					new Beat(startTime + gap * 377, "J"), new Beat(startTime + gap * 372, "L"),
					new Beat(startTime + gap * 380, "D"), new Beat(startTime + gap * 381, "D"),
					new Beat(startTime + gap * 382, "K"), new Beat(startTime + gap * 386, "Space"),
					new Beat(startTime + gap * 387, "J"), new Beat(startTime + gap * 382, "L"),
					new Beat(startTime + gap * 390, "D"), new Beat(startTime + gap * 391, "D"),
					new Beat(startTime + gap * 392, "K"), new Beat(startTime + gap * 396, "Space"),
					new Beat(startTime + gap * 397, "J"), new Beat(startTime + gap * 392, "L"),
					new Beat(startTime + gap * 400, "D"), new Beat(startTime + gap * 401, "D"),
					new Beat(startTime + gap * 402, "K"), new Beat(startTime + gap * 406, "Space"),
					new Beat(startTime + gap * 407, "J"), new Beat(startTime + gap * 402, "L"),
					new Beat(startTime + gap * 410, "D"), new Beat(startTime + gap * 411, "D"),
					new Beat(startTime + gap * 412, "K"), new Beat(startTime + gap * 416, "Space"),
					new Beat(startTime + gap * 417, "J"), new Beat(startTime + gap * 412, "L"),
					new Beat(startTime + gap * 420, "D"), new Beat(startTime + gap * 421, "D"),
					new Beat(startTime + gap * 422, "K"), new Beat(startTime + gap * 426, "Space"),
					new Beat(startTime + gap * 427, "J"), new Beat(startTime + gap * 422, "L"),
					new Beat(startTime + gap * 430, "D"), new Beat(startTime + gap * 431, "D"),
					new Beat(startTime + gap * 432, "K"), new Beat(startTime + gap * 436, "Space"),
					new Beat(startTime + gap * 437, "J"), new Beat(startTime + gap * 432, "L"),
					new Beat(startTime + gap * 440, "D"), new Beat(startTime + gap * 441, "D"),
					new Beat(startTime + gap * 442, "K"), new Beat(startTime + gap * 446, "Space"),
					new Beat(startTime + gap * 447, "J"), new Beat(startTime + gap * 442, "L"),
					new Beat(startTime + gap * 450, "D"), new Beat(startTime + gap * 451, "D"),
					new Beat(startTime + gap * 452, "K"), new Beat(startTime + gap * 456, "Space"),
					new Beat(startTime + gap * 457, "J"), new Beat(startTime + gap * 452, "L"),
					new Beat(startTime + gap * 460, "D"), new Beat(startTime + gap * 461, "D"),
					new Beat(startTime + gap * 462, "K"), new Beat(startTime + gap * 466, "Space"),
					new Beat(startTime + gap * 467, "J"), new Beat(startTime + gap * 462, "L"),
					new Beat(startTime + gap * 470, "D"), new Beat(startTime + gap * 471, "D"),
					new Beat(startTime + gap * 472, "K"), new Beat(startTime + gap * 476, "Space"),
					new Beat(startTime + gap * 477, "J"), new Beat(startTime + gap * 472, "L"),
					new Beat(startTime + gap * 480, "D"), new Beat(startTime + gap * 481, "D"),
					new Beat(startTime + gap * 482, "K"), new Beat(startTime + gap * 486, "Space"),
					new Beat(startTime + gap * 487, "J"), new Beat(startTime + gap * 482, "L"),
					new Beat(startTime + gap * 490, "D"), new Beat(startTime + gap * 491, "D"),
					new Beat(startTime + gap * 492, "K"), new Beat(startTime + gap * 496, "Space"),
					new Beat(startTime + gap * 497, "J"), new Beat(startTime + gap * 492, "L"),
					new Beat(startTime + gap * 500, "D"), new Beat(startTime + gap * 501, "D"),
					new Beat(startTime + gap * 502, "K"), new Beat(startTime + gap * 506, "Space"),
					new Beat(startTime + gap * 507, "J"), new Beat(startTime + gap * 502, "L"),
					new Beat(startTime + gap * 510, "D"), new Beat(startTime + gap * 511, "D"),
					new Beat(startTime + gap * 512, "K"), new Beat(startTime + gap * 516, "Space"),
					new Beat(startTime + gap * 517, "J"), new Beat(startTime + gap * 512, "L"),
					new Beat(startTime + gap * 520, "D"), new Beat(startTime + gap * 521, "D"),
					new Beat(startTime + gap * 522, "K"), new Beat(startTime + gap * 526, "Space"),
					new Beat(startTime + gap * 527, "J"), new Beat(startTime + gap * 522, "L"),
					new Beat(startTime + gap * 530, "D"), new Beat(startTime + gap * 531, "D"),
					new Beat(startTime + gap * 532, "K"), new Beat(startTime + gap * 536, "Space"),
					new Beat(startTime + gap * 537, "J"), new Beat(startTime + gap * 532, "L"),
					new Beat(startTime + gap * 540, "D"), new Beat(startTime + gap * 541, "D"),
					new Beat(startTime + gap * 542, "K"), new Beat(startTime + gap * 546, "Space"),
					new Beat(startTime + gap * 547, "J"), new Beat(startTime + gap * 542, "L"),
					new Beat(startTime + gap * 550, "D"), new Beat(startTime + gap * 551, "D"),
					new Beat(startTime + gap * 552, "K"), new Beat(startTime + gap * 556, "Space"),
					new Beat(startTime + gap * 557, "J"), new Beat(startTime + gap * 552, "L"),
					new Beat(startTime + gap * 560, "D"), new Beat(startTime + gap * 561, "D"),
					new Beat(startTime + gap * 562, "K"), new Beat(startTime + gap * 566, "Space"),
					new Beat(startTime + gap * 567, "J"), new Beat(startTime + gap * 562, "L"),
					new Beat(startTime + gap * 570, "D"), new Beat(startTime + gap * 571, "D"),
					new Beat(startTime + gap * 572, "K"), new Beat(startTime + gap * 576, "Space"),
					new Beat(startTime + gap * 577, "J"), new Beat(startTime + gap * 572, "L"),
					new Beat(startTime + gap * 580, "D"), new Beat(startTime + gap * 581, "D"),
					new Beat(startTime + gap * 582, "K"), new Beat(startTime + gap * 586, "Space"),
					new Beat(startTime + gap * 587, "J"), new Beat(startTime + gap * 582, "L"),
					new Beat(startTime + gap * 590, "D"), new Beat(startTime + gap * 591, "D"),
					new Beat(startTime + gap * 592, "K"), new Beat(startTime + gap * 596, "Space"),
					new Beat(startTime + gap * 597, "J"), new Beat(startTime + gap * 592, "L"),
					new Beat(startTime + gap * 600, "D"), new Beat(startTime + gap * 601, "D"),
					new Beat(startTime + gap * 602, "K"), new Beat(startTime + gap * 606, "Space"),
					new Beat(startTime + gap * 607, "J"), new Beat(startTime + gap * 602, "L"),
					new Beat(startTime + gap * 610, "D"), new Beat(startTime + gap * 611, "D"),
					new Beat(startTime + gap * 612, "K"), new Beat(startTime + gap * 616, "Space"),
					new Beat(startTime + gap * 617, "J"), new Beat(startTime + gap * 612, "L"),
					new Beat(startTime + gap * 620, "D"), new Beat(startTime + gap * 621, "D"),
					new Beat(startTime + gap * 622, "K"), new Beat(startTime + gap * 626, "Space"),
					new Beat(startTime + gap * 627, "J"), new Beat(startTime + gap * 622, "L"),
					new Beat(startTime + gap * 630, "D"), new Beat(startTime + gap * 631, "D"),
					new Beat(startTime + gap * 632, "K"), new Beat(startTime + gap * 636, "Space"),
					new Beat(startTime + gap * 637, "J"), new Beat(startTime + gap * 632, "L"),
					new Beat(startTime + gap * 640, "D"), new Beat(startTime + gap * 641, "D"),
					new Beat(startTime + gap * 642, "K"), new Beat(startTime + gap * 646, "Space"),
					new Beat(startTime + gap * 647, "J"), new Beat(startTime + gap * 642, "L"),
					new Beat(startTime + gap * 650, "D"), new Beat(startTime + gap * 651, "D"),
					new Beat(startTime + gap * 652, "K"), new Beat(startTime + gap * 656, "Space"),
					new Beat(startTime + gap * 657, "J"), new Beat(startTime + gap * 652, "L"),
					new Beat(startTime + gap * 660, "D"), new Beat(startTime + gap * 661, "D"),
					new Beat(startTime + gap * 662, "K"), new Beat(startTime + gap * 666, "Space"),
					new Beat(startTime + gap * 667, "J"), new Beat(startTime + gap * 662, "L"),
					new Beat(startTime + gap * 670, "D"), new Beat(startTime + gap * 671, "D"),
					new Beat(startTime + gap * 672, "K"), new Beat(startTime + gap * 676, "Space"),
					new Beat(startTime + gap * 677, "J"), new Beat(startTime + gap * 672, "L"),
					new Beat(startTime + gap * 680, "D"), new Beat(startTime + gap * 681, "D"),
					new Beat(startTime + gap * 682, "K"), new Beat(startTime + gap * 686, "Space"),
					new Beat(startTime + gap * 687, "J"), new Beat(startTime + gap * 682, "L"),
					new Beat(startTime + gap * 690, "D"), new Beat(startTime + gap * 691, "D"),
					new Beat(startTime + gap * 692, "K"), new Beat(startTime + gap * 696, "Space"),
					new Beat(startTime + gap * 697, "J"), new Beat(startTime + gap * 692, "L"),
					new Beat(startTime + gap * 700, "D"), new Beat(startTime + gap * 701, "D"),
					new Beat(startTime + gap * 702, "K"), new Beat(startTime + gap * 706, "Space"),
					new Beat(startTime + gap * 707, "J"), new Beat(startTime + gap * 702, "L"),
					new Beat(startTime + gap * 710, "D"), new Beat(startTime + gap * 711, "D"),
					new Beat(startTime + gap * 712, "K"), new Beat(startTime + gap * 716, "Space"),
					new Beat(startTime + gap * 717, "J"), new Beat(startTime + gap * 712, "L"),
					new Beat(startTime + gap * 720, "D"), new Beat(startTime + gap * 721, "D"),
					new Beat(startTime + gap * 722, "K"), new Beat(startTime + gap * 726, "Space"),
					new Beat(startTime + gap * 727, "J"), new Beat(startTime + gap * 722, "L"),
					new Beat(startTime + gap * 730, "D"), new Beat(startTime + gap * 731, "D"),
					new Beat(startTime + gap * 732, "K"), new Beat(startTime + gap * 736, "Space"),
					new Beat(startTime + gap * 737, "J"), new Beat(startTime + gap * 732, "L"),
					new Beat(startTime + gap * 740, "D"), new Beat(startTime + gap * 741, "D"),
					new Beat(startTime + gap * 742, "K"), new Beat(startTime + gap * 746, "Space"),
					new Beat(startTime + gap * 747, "J"), new Beat(startTime + gap * 742, "L"),
					new Beat(startTime + gap * 750, "D"), new Beat(startTime + gap * 751, "D"),
					new Beat(startTime + gap * 752, "K"), new Beat(startTime + gap * 756, "Space"),
					new Beat(startTime + gap * 757, "J"), new Beat(startTime + gap * 752, "L"),
					new Beat(startTime + gap * 760, "D"), new Beat(startTime + gap * 761, "D"),
					new Beat(startTime + gap * 762, "K"), new Beat(startTime + gap * 766, "Space"),
					new Beat(startTime + gap * 767, "J"), new Beat(startTime + gap * 762, "L"),
					new Beat(startTime + gap * 770, "D"), new Beat(startTime + gap * 771, "D"),
					new Beat(startTime + gap * 772, "K"), new Beat(startTime + gap * 776, "Space"),
					new Beat(startTime + gap * 777, "J"), new Beat(startTime + gap * 772, "L"),
					new Beat(startTime + gap * 780, "D"), new Beat(startTime + gap * 781, "D"),
					new Beat(startTime + gap * 782, "K"), new Beat(startTime + gap * 786, "Space"),
					new Beat(startTime + gap * 787, "J"), new Beat(startTime + gap * 782, "L"),
					new Beat(startTime + gap * 790, "D"), new Beat(startTime + gap * 791, "D"),
					new Beat(startTime + gap * 792, "K"), new Beat(startTime + gap * 796, "Space"),
					new Beat(startTime + gap * 797, "J"), new Beat(startTime + gap * 792, "L"),
					new Beat(startTime + gap * 800, "D"), new Beat(startTime + gap * 801, "D"),
					new Beat(startTime + gap * 802, "K"), new Beat(startTime + gap * 806, "Space"),
					new Beat(startTime + gap * 807, "J"), new Beat(startTime + gap * 802, "L"),
					new Beat(startTime + gap * 810, "D"), new Beat(startTime + gap * 811, "D"),
					new Beat(startTime + gap * 812, "K"), new Beat(startTime + gap * 816, "Space"),
					new Beat(startTime + gap * 817, "J"), new Beat(startTime + gap * 812, "L"),
					new Beat(startTime + gap * 820, "D"), new Beat(startTime + gap * 821, "D"),
					new Beat(startTime + gap * 822, "K"), new Beat(startTime + gap * 826, "Space"),
					new Beat(startTime + gap * 827, "J"), new Beat(startTime + gap * 822, "L"),
					new Beat(startTime + gap * 830, "D"), new Beat(startTime + gap * 831, "D"),
					new Beat(startTime + gap * 832, "K"), new Beat(startTime + gap * 836, "Space"),
					new Beat(startTime + gap * 837, "J"), new Beat(startTime + gap * 832, "L"),
					new Beat(startTime + gap * 840, "D"), new Beat(startTime + gap * 841, "D"),
					new Beat(startTime + gap * 842, "K"), new Beat(startTime + gap * 846, "Space"),
					new Beat(startTime + gap * 847, "J"), new Beat(startTime + gap * 842, "L"),
					new Beat(startTime + gap * 850, "D"), new Beat(startTime + gap * 851, "D"),
					new Beat(startTime + gap * 852, "K"), new Beat(startTime + gap * 856, "Space"),
					new Beat(startTime + gap * 857, "J"), new Beat(startTime + gap * 852, "L"),
					new Beat(startTime + gap * 860, "D"), new Beat(startTime + gap * 861, "D"),
					new Beat(startTime + gap * 862, "K"), new Beat(startTime + gap * 866, "Space"),
					new Beat(startTime + gap * 867, "J"), new Beat(startTime + gap * 862, "L"),
					new Beat(startTime + gap * 870, "D"), new Beat(startTime + gap * 871, "D"),
					new Beat(startTime + gap * 872, "K"), new Beat(startTime + gap * 876, "Space"),
					new Beat(startTime + gap * 877, "J"), new Beat(startTime + gap * 872, "L"),
					new Beat(startTime + gap * 880, "D"), new Beat(startTime + gap * 881, "D"),
					new Beat(startTime + gap * 882, "K"), new Beat(startTime + gap * 886, "Space"),
					new Beat(startTime + gap * 887, "J"), new Beat(startTime + gap * 882, "L"),
					new Beat(startTime + gap * 890, "D"), new Beat(startTime + gap * 891, "D"),
					new Beat(startTime + gap * 892, "K"), new Beat(startTime + gap * 896, "Space"),
					new Beat(startTime + gap * 897, "J"), new Beat(startTime + gap * 892, "L"),
					new Beat(startTime + gap * 900, "D"), new Beat(startTime + gap * 901, "D"),
					new Beat(startTime + gap * 902, "K"), new Beat(startTime + gap * 906, "Space"),
					new Beat(startTime + gap * 907, "J"), new Beat(startTime + gap * 902, "L"),
					new Beat(startTime + gap * 910, "D"), new Beat(startTime + gap * 911, "D"),
					new Beat(startTime + gap * 912, "K"), new Beat(startTime + gap * 916, "Space"),
					new Beat(startTime + gap * 917, "J"), new Beat(startTime + gap * 912, "L"),
					new Beat(startTime + gap * 920, "D"), new Beat(startTime + gap * 921, "D"),
					new Beat(startTime + gap * 922, "K"), new Beat(startTime + gap * 926, "Space"),
					new Beat(startTime + gap * 927, "J"), new Beat(startTime + gap * 922, "L"),
					new Beat(startTime + gap * 930, "D"), new Beat(startTime + gap * 931, "D"),
					new Beat(startTime + gap * 932, "K"), new Beat(startTime + gap * 936, "Space"),
					new Beat(startTime + gap * 937, "J"), new Beat(startTime + gap * 932, "L"),
					new Beat(startTime + gap * 940, "D"), new Beat(startTime + gap * 941, "D"),
					new Beat(startTime + gap * 942, "K"), new Beat(startTime + gap * 946, "Space"),
					new Beat(startTime + gap * 947, "J"), new Beat(startTime + gap * 942, "L"),
					new Beat(startTime + gap * 950, "D"), new Beat(startTime + gap * 951, "D"),
					new Beat(startTime + gap * 952, "K"), new Beat(startTime + gap * 956, "Space"),
					new Beat(startTime + gap * 957, "J"), new Beat(startTime + gap * 952, "L"),
					new Beat(startTime + gap * 960, "D"), new Beat(startTime + gap * 961, "D"),
					new Beat(startTime + gap * 962, "K"), new Beat(startTime + gap * 966, "Space"),
					new Beat(startTime + gap * 967, "J"), new Beat(startTime + gap * 962, "L"),
					new Beat(startTime + gap * 970, "D"), new Beat(startTime + gap * 971, "D"),
					new Beat(startTime + gap * 972, "K"), new Beat(startTime + gap * 976, "Space"),
					new Beat(startTime + gap * 977, "J"), new Beat(startTime + gap * 972, "L"),
					new Beat(startTime + gap * 980, "D"), new Beat(startTime + gap * 981, "D"),
					new Beat(startTime + gap * 982, "K"), new Beat(startTime + gap * 986, "Space"),
					new Beat(startTime + gap * 987, "J"), new Beat(startTime + gap * 982, "L"),
					new Beat(startTime + gap * 990, "D"), new Beat(startTime + gap * 991, "D"),
					new Beat(startTime + gap * 992, "K"), new Beat(startTime + gap * 996, "Space"),
					new Beat(startTime + gap * 997, "J"), new Beat(startTime + gap * 992, "L"),
					new Beat(startTime + gap * 1000, "D"), new Beat(startTime + gap * 1001, "D"),
					new Beat(startTime + gap * 1002, "K"), new Beat(startTime + gap * 1006, "Space"),
					new Beat(startTime + gap * 1007, "J"), new Beat(startTime + gap * 1002, "L"),
					new Beat(startTime + gap * 1010, "D"), new Beat(startTime + gap * 1011, "D"),
					new Beat(startTime + gap * 1012, "K"), new Beat(startTime + gap * 1016, "Space"),
					new Beat(startTime + gap * 1017, "J"), new Beat(startTime + gap * 1012, "L"),
					new Beat(startTime + gap * 1020, "D"), new Beat(startTime + gap * 1021, "D"),
					new Beat(startTime + gap * 1022, "K"), new Beat(startTime + gap * 1026, "Space"),
					new Beat(startTime + gap * 1027, "J"), new Beat(startTime + gap * 1022, "L"),
					new Beat(startTime + gap * 1030, "D"), new Beat(startTime + gap * 1031, "D"),
					new Beat(startTime + gap * 1032, "K"), new Beat(startTime + gap * 1036, "Space"),
					new Beat(startTime + gap * 1037, "J"), new Beat(startTime + gap * 1032, "L"),
					new Beat(startTime + gap * 1040, "D"), new Beat(startTime + gap * 1041, "D"),
					new Beat(startTime + gap * 1042, "K"), new Beat(startTime + gap * 1046, "Space"),
					new Beat(startTime + gap * 1047, "J"), new Beat(startTime + gap * 1042, "L"),
					new Beat(startTime + gap * 1050, "D"), new Beat(startTime + gap * 1051, "D"),
					new Beat(startTime + gap * 1052, "K"), new Beat(startTime + gap * 1056, "Space"),
					new Beat(startTime + gap * 1057, "J"), new Beat(startTime + gap * 1052, "L"),
					new Beat(startTime + gap * 1060, "D"), new Beat(startTime + gap * 1061, "D"),
					new Beat(startTime + gap * 1062, "K"), new Beat(startTime + gap * 1066, "Space"),
					new Beat(startTime + gap * 1067, "J"), new Beat(startTime + gap * 1062, "L"),
					new Beat(startTime + gap * 1070, "D"), new Beat(startTime + gap * 1071, "D"),
					new Beat(startTime + gap * 1072, "K"), new Beat(startTime + gap * 1076, "Space"),
					new Beat(startTime + gap * 1077, "J"), new Beat(startTime + gap * 1072, "L"),
					new Beat(startTime + gap * 1080, "D"), new Beat(startTime + gap * 1081, "D"),
					new Beat(startTime + gap * 1082, "K"), new Beat(startTime + gap * 1086, "Space"),
					new Beat(startTime + gap * 1087, "J"), new Beat(startTime + gap * 1082, "L"),
					new Beat(startTime + gap * 1090, "D"), new Beat(startTime + gap * 1091, "D"),
					new Beat(startTime + gap * 1092, "K"), new Beat(startTime + gap * 1096, "Space"),
					new Beat(startTime + gap * 1097, "J"), new Beat(startTime + gap * 1092, "L"),
					new Beat(startTime + gap * 1100, "D"), new Beat(startTime + gap * 1101, "D"),
					new Beat(startTime + gap * 1102, "K"), new Beat(startTime + gap * 1106, "Space"),
					new Beat(startTime + gap * 1107, "J"), new Beat(startTime + gap * 1102, "L"),
					new Beat(startTime + gap * 1110, "D"), new Beat(startTime + gap * 1111, "D"),
					new Beat(startTime + gap * 1112, "K"), new Beat(startTime + gap * 1116, "Space"),
					new Beat(startTime + gap * 1117, "J"), new Beat(startTime + gap * 1112, "L"),
					new Beat(startTime + gap * 1120, "D"), new Beat(startTime + gap * 1121, "D"),
					new Beat(startTime + gap * 1122, "K"), new Beat(startTime + gap * 1126, "Space"),
					new Beat(startTime + gap * 1127, "J"), new Beat(startTime + gap * 1122, "L"),
					new Beat(startTime + gap * 1130, "D"), new Beat(startTime + gap * 1131, "D"),
					new Beat(startTime + gap * 1132, "K"), new Beat(startTime + gap * 1136, "Space"),
					new Beat(startTime + gap * 1137, "J"), new Beat(startTime + gap * 1132, "L"),
					new Beat(startTime + gap * 1140, "D"), new Beat(startTime + gap * 1141, "D"),
					new Beat(startTime + gap * 1142, "K"), new Beat(startTime + gap * 1146, "Space"),
					new Beat(startTime + gap * 1147, "J"), new Beat(startTime + gap * 1142, "L"),
					new Beat(startTime + gap * 1150, "D"), new Beat(startTime + gap * 1151, "D"),
					new Beat(startTime + gap * 1152, "K"), new Beat(startTime + gap * 1156, "Space"),
					new Beat(startTime + gap * 1157, "J"), new Beat(startTime + gap * 1152, "L"),
					new Beat(startTime + gap * 1160, "D"), new Beat(startTime + gap * 1161, "D"),
					new Beat(startTime + gap * 1162, "K"), new Beat(startTime + gap * 1166, "Space"),
					new Beat(startTime + gap * 1167, "J"), new Beat(startTime + gap * 1162, "L"),
					new Beat(startTime + gap * 1170, "D"), new Beat(startTime + gap * 1171, "D"),
					new Beat(startTime + gap * 1172, "K"), new Beat(startTime + gap * 1176, "Space"),
					new Beat(startTime + gap * 1177, "J"), new Beat(startTime + gap * 1172, "L"),
					new Beat(startTime + gap * 1180, "D"), new Beat(startTime + gap * 1181, "D"),
					new Beat(startTime + gap * 1182, "K"), new Beat(startTime + gap * 1186, "Space"),
					new Beat(startTime + gap * 1187, "J"), new Beat(startTime + gap * 1182, "L"),
					new Beat(startTime + gap * 1190, "D"), new Beat(startTime + gap * 1191, "D"),
					new Beat(startTime + gap * 1192, "K"), new Beat(startTime + gap * 1196, "Space"),
					new Beat(startTime + gap * 1197, "J"), new Beat(startTime + gap * 1192, "L"),
					new Beat(startTime + gap * 1200, "D"), new Beat(startTime + gap * 1201, "D"),
					new Beat(startTime + gap * 1202, "K"), new Beat(startTime + gap * 1206, "Space"),
					new Beat(startTime + gap * 1207, "J"), new Beat(startTime + gap * 1202, "L"),
					new Beat(startTime + gap * 1210, "D"), new Beat(startTime + gap * 1211, "D"),
					new Beat(startTime + gap * 1212, "K"), new Beat(startTime + gap * 1216, "Space"),
					new Beat(startTime + gap * 1217, "J"), new Beat(startTime + gap * 1212, "L"),
					new Beat(startTime + gap * 1220, "D"), new Beat(startTime + gap * 1221, "D"),
					new Beat(startTime + gap * 1222, "K"), new Beat(startTime + gap * 1226, "Space"),
					new Beat(startTime + gap * 1227, "J"), new Beat(startTime + gap * 1222, "L"),
					new Beat(startTime + gap * 1230, "D"), new Beat(startTime + gap * 1231, "D"),
					new Beat(startTime + gap * 1232, "K"), new Beat(startTime + gap * 1236, "Space"),
					new Beat(startTime + gap * 1237, "J"), new Beat(startTime + gap * 1232, "L"),
					new Beat(startTime + gap * 1240, "D"), new Beat(startTime + gap * 1241, "D"),
					new Beat(startTime + gap * 1242, "K"), new Beat(startTime + gap * 1246, "Space"),
					new Beat(startTime + gap * 1247, "J"), new Beat(startTime + gap * 1242, "L"),
					new Beat(startTime + gap * 1250, "D"), new Beat(startTime + gap * 1251, "D"),
					new Beat(startTime + gap * 1252, "K"), new Beat(startTime + gap * 1256, "Space"),
					new Beat(startTime + gap * 1257, "J"), new Beat(startTime + gap * 1252, "L"),
					new Beat(startTime + gap * 1260, "D"), new Beat(startTime + gap * 1261, "D"),
					new Beat(startTime + gap * 1262, "K"), new Beat(startTime + gap * 1266, "Space"),
					new Beat(startTime + gap * 1267, "J"), new Beat(startTime + gap * 1262, "L"),
					new Beat(startTime + gap * 1270, "D"), new Beat(startTime + gap * 1271, "D"),
					new Beat(startTime + gap * 1272, "K"), new Beat(startTime + gap * 1276, "Space"),
					new Beat(startTime + gap * 1277, "J"), new Beat(startTime + gap * 1272, "L"),
					new Beat(startTime + gap * 1280, "D"), new Beat(startTime + gap * 1281, "D"),
					new Beat(startTime + gap * 1282, "K"), new Beat(startTime + gap * 1286, "Space"),
					new Beat(startTime + gap * 1287, "J"), new Beat(startTime + gap * 1282, "L"),
					new Beat(startTime + gap * 1290, "D"), new Beat(startTime + gap * 1291, "D"),
					new Beat(startTime + gap * 1292, "K"), new Beat(startTime + gap * 1296, "Space"),
					new Beat(startTime + gap * 1297, "J"), new Beat(startTime + gap * 1292, "L"),
					new Beat(startTime + gap * 1300, "D"), new Beat(startTime + gap * 1301, "D"),
					new Beat(startTime + gap * 1302, "K"), new Beat(startTime + gap * 1306, "Space"),
					new Beat(startTime + gap * 1307, "J"), new Beat(startTime + gap * 1302, "L"),
					new Beat(startTime + gap * 1310, "D"), new Beat(startTime + gap * 1311, "D"),
					new Beat(startTime + gap * 1312, "K"), new Beat(startTime + gap * 1316, "Space"),
					new Beat(startTime + gap * 1317, "J"), new Beat(startTime + gap * 1312, "L"),
					new Beat(startTime + gap * 1320, "D"), new Beat(startTime + gap * 1321, "D"),
					new Beat(startTime + gap * 1322, "K"), new Beat(startTime + gap * 1326, "Space"),
					new Beat(startTime + gap * 1327, "J"), new Beat(startTime + gap * 1322, "L"),
					new Beat(startTime + gap * 1330, "D"), new Beat(startTime + gap * 1331, "D"),
					new Beat(startTime + gap * 1332, "K"), new Beat(startTime + gap * 1336, "Space"),
					new Beat(startTime + gap * 1337, "J"), new Beat(startTime + gap * 1332, "L"),
					new Beat(startTime + gap * 1340, "D"), new Beat(startTime + gap * 1341, "D"),
					new Beat(startTime + gap * 1342, "K"), new Beat(startTime + gap * 1346, "Space"),
					new Beat(startTime + gap * 1347, "J"), new Beat(startTime + gap * 1342, "L"),
					new Beat(startTime + gap * 1350, "D"), new Beat(startTime + gap * 1351, "D"),
					new Beat(startTime + gap * 1352, "K"), new Beat(startTime + gap * 1356, "Space"),
					new Beat(startTime + gap * 1357, "J"), new Beat(startTime + gap * 1352, "L"),
					new Beat(startTime + gap * 1360, "D"), new Beat(startTime + gap * 1361, "D"),
					new Beat(startTime + gap * 1362, "K"), new Beat(startTime + gap * 1366, "Space"),
					new Beat(startTime + gap * 1367, "J"), new Beat(startTime + gap * 1362, "L"),
					new Beat(startTime + gap * 1370, "D"), new Beat(startTime + gap * 1371, "D"),
					new Beat(startTime + gap * 1372, "K"), new Beat(startTime + gap * 1376, "Space"),
					new Beat(startTime + gap * 1377, "J"), new Beat(startTime + gap * 1372, "L"),
					new Beat(startTime + gap * 1380, "D"), new Beat(startTime + gap * 1381, "D"),
					new Beat(startTime + gap * 1382, "K"), new Beat(startTime + gap * 1386, "Space"),
					new Beat(startTime + gap * 1387, "J"), new Beat(startTime + gap * 1382, "L"),
					new Beat(startTime + gap * 1390, "D"), new Beat(startTime + gap * 1391, "D"),
					new Beat(startTime + gap * 1392, "K"), new Beat(startTime + gap * 1396, "Space"),
					new Beat(startTime + gap * 1397, "J"), new Beat(startTime + gap * 1392, "L"),
					new Beat(startTime + gap * 1400, "D"), new Beat(startTime + gap * 1401, "D"),
					new Beat(startTime + gap * 1402, "K"), new Beat(startTime + gap * 1406, "Space"),
					new Beat(startTime + gap * 1407, "J"), new Beat(startTime + gap * 1402, "L"),
					new Beat(startTime + gap * 1410, "D"), new Beat(startTime + gap * 1411, "D"),
					new Beat(startTime + gap * 1412, "K"), new Beat(startTime + gap * 1416, "Space"),
					new Beat(startTime + gap * 1417, "J"), new Beat(startTime + gap * 1412, "L"),
					new Beat(startTime + gap * 1420, "D"), new Beat(startTime + gap * 1421, "D"),
					new Beat(startTime + gap * 1422, "K"), new Beat(startTime + gap * 1426, "Space"),
					new Beat(startTime + gap * 1427, "J"), new Beat(startTime + gap * 1422, "L"),
					new Beat(startTime + gap * 1430, "D"), new Beat(startTime + gap * 1431, "D"),
					new Beat(startTime + gap * 1432, "K"), new Beat(startTime + gap * 1436, "Space"),
					new Beat(startTime + gap * 1437, "J"), new Beat(startTime + gap * 1432, "L"),
					new Beat(startTime + gap * 1440, "D"), new Beat(startTime + gap * 1441, "D"),
					new Beat(startTime + gap * 1442, "K"), new Beat(startTime + gap * 1446, "Space"),
					new Beat(startTime + gap * 1447, "J"), new Beat(startTime + gap * 1442, "L"),
					new Beat(startTime + gap * 1450, "D"), new Beat(startTime + gap * 1451, "D"),
					new Beat(startTime + gap * 1452, "K"), new Beat(startTime + gap * 1456, "Space"),
					new Beat(startTime + gap * 1457, "J"), new Beat(startTime + gap * 1452, "L"),
					new Beat(startTime + gap * 1460, "D"), new Beat(startTime + gap * 1461, "D"),
					new Beat(startTime + gap * 1462, "K"), new Beat(startTime + gap * 1466, "Space"),
					new Beat(startTime + gap * 1467, "J"), new Beat(startTime + gap * 1462, "L"),
					new Beat(startTime + gap * 1470, "D"), new Beat(startTime + gap * 1471, "D"),
					new Beat(startTime + gap * 1472, "K"), new Beat(startTime + gap * 1476, "Space"),
					new Beat(startTime + gap * 1477, "J"), new Beat(startTime + gap * 1472, "L"),
					new Beat(startTime + gap * 1480, "D"), new Beat(startTime + gap * 1481, "D"),
					new Beat(startTime + gap * 1482, "K"), new Beat(startTime + gap * 1486, "Space"),
					new Beat(startTime + gap * 1487, "J"), new Beat(startTime + gap * 1482, "L"),
					new Beat(startTime + gap * 1490, "D"), new Beat(startTime + gap * 1491, "D"),
					new Beat(startTime + gap * 1492, "K"), new Beat(startTime + gap * 1496, "Space"),
					new Beat(startTime + gap * 1497, "J"), new Beat(startTime + gap * 1492, "L"),
					new Beat(startTime + gap * 1500, "D"), new Beat(startTime + gap * 1501, "D"),
					new Beat(startTime + gap * 1502, "K"), new Beat(startTime + gap * 1506, "Space"),
					new Beat(startTime + gap * 1507, "J"), new Beat(startTime + gap * 1502, "L"),
					new Beat(startTime + gap * 1510, "D"), new Beat(startTime + gap * 1511, "D"),
					new Beat(startTime + gap * 1512, "K"), new Beat(startTime + gap * 1516, "Space"),
					new Beat(startTime + gap * 1517, "J"), new Beat(startTime + gap * 1512, "L"),
					new Beat(startTime + gap * 1520, "D"), new Beat(startTime + gap * 1521, "D"),
					new Beat(startTime + gap * 1522, "K"), new Beat(startTime + gap * 1526, "Space"),
					new Beat(startTime + gap * 1527, "J"), new Beat(startTime + gap * 1522, "L"),
					new Beat(startTime + gap * 1530, "D"), new Beat(startTime + gap * 1531, "D"),
					new Beat(startTime + gap * 1532, "K"), new Beat(startTime + gap * 1536, "Space"),
					new Beat(startTime + gap * 1537, "J"), new Beat(startTime + gap * 1532, "L"),
					new Beat(startTime + gap * 1540, "D"), new Beat(startTime + gap * 1541, "D"),
					new Beat(startTime + gap * 1542, "K"), new Beat(startTime + gap * 1546, "Space"),
					new Beat(startTime + gap * 1547, "J"), new Beat(startTime + gap * 1542, "L"),
					new Beat(startTime + gap * 1550, "D"), new Beat(startTime + gap * 1551, "D"),
					new Beat(startTime + gap * 1552, "K"), new Beat(startTime + gap * 1556, "Space"),
					new Beat(startTime + gap * 1557, "J"), new Beat(startTime + gap * 1552, "L"),
					new Beat(startTime + gap * 1560, "D"), new Beat(startTime + gap * 1561, "D"),
					new Beat(startTime + gap * 1562, "K"), new Beat(startTime + gap * 1566, "Space"),
					new Beat(startTime + gap * 1567, "J"), new Beat(startTime + gap * 1562, "L"),
					new Beat(startTime + gap * 1570, "D"), new Beat(startTime + gap * 1571, "D"),
					new Beat(startTime + gap * 1572, "K"), new Beat(startTime + gap * 1576, "Space"),
					new Beat(startTime + gap * 1577, "J"), new Beat(startTime + gap * 1572, "L"),
					new Beat(startTime + gap * 1580, "D"), new Beat(startTime + gap * 1581, "D"),
					new Beat(startTime + gap * 1582, "K"), new Beat(startTime + gap * 1586, "Space"),
					new Beat(startTime + gap * 1587, "J"), new Beat(startTime + gap * 1582, "L"),
					new Beat(startTime + gap * 1590, "D"), new Beat(startTime + gap * 1591, "D"),
					new Beat(startTime + gap * 1592, "K"), new Beat(startTime + gap * 1596, "Space"),
					new Beat(startTime + gap * 1597, "J"), new Beat(startTime + gap * 1592, "L"),
					new Beat(startTime + gap * 1600, "D"), new Beat(startTime + gap * 1601, "D"),
					new Beat(startTime + gap * 1602, "K"), new Beat(startTime + gap * 1606, "Space"),
					new Beat(startTime + gap * 1607, "J"), new Beat(startTime + gap * 1602, "L"),
					new Beat(startTime + gap * 1610, "D"), new Beat(startTime + gap * 1611, "D"),
					new Beat(startTime + gap * 1612, "K"), new Beat(startTime + gap * 1616, "Space"),
					new Beat(startTime + gap * 1617, "J"), new Beat(startTime + gap * 1612, "L"),
					new Beat(startTime + gap * 1620, "D"), new Beat(startTime + gap * 1621, "D"),
					new Beat(startTime + gap * 1622, "K"), new Beat(startTime + gap * 1626, "Space"),
					new Beat(startTime + gap * 1627, "J"), new Beat(startTime + gap * 1622, "L"),
					new Beat(startTime + gap * 1630, "D"), new Beat(startTime + gap * 1631, "D"),
					new Beat(startTime + gap * 1632, "K"), new Beat(startTime + gap * 1636, "Space"),
					new Beat(startTime + gap * 1637, "J"), new Beat(startTime + gap * 1632, "L"),
					new Beat(startTime + gap * 1640, "D"), new Beat(startTime + gap * 1641, "D"),
					new Beat(startTime + gap * 1642, "K"), new Beat(startTime + gap * 1646, "Space"),
					new Beat(startTime + gap * 1647, "J"), new Beat(startTime + gap * 1642, "L"),
					new Beat(startTime + gap * 1650, "D"), new Beat(startTime + gap * 1651, "D"),
					new Beat(startTime + gap * 1652, "K"), new Beat(startTime + gap * 1656, "Space"),
					new Beat(startTime + gap * 1657, "J"), new Beat(startTime + gap * 1652, "L"),
					new Beat(startTime + gap * 1660, "D"), new Beat(startTime + gap * 1661, "D"),
					new Beat(startTime + gap * 1662, "K"), new Beat(startTime + gap * 1666, "Space"),
					new Beat(startTime + gap * 1667, "J"), new Beat(startTime + gap * 1662, "L"),
					new Beat(startTime + gap * 1670, "D"), new Beat(startTime + gap * 1671, "D"),
					new Beat(startTime + gap * 1672, "K"), new Beat(startTime + gap * 1676, "Space"),
					new Beat(startTime + gap * 1677, "J"), new Beat(startTime + gap * 1672, "L"),
					new Beat(startTime + gap * 1680, "D"), new Beat(startTime + gap * 1681, "D"),
					new Beat(startTime + gap * 1682, "K"), new Beat(startTime + gap * 1686, "Space"),
					new Beat(startTime + gap * 1687, "J"), new Beat(startTime + gap * 1682, "L"),
					new Beat(startTime + gap * 1690, "D"), new Beat(startTime + gap * 1691, "D"),
					new Beat(startTime + gap * 1692, "K"), new Beat(startTime + gap * 1696, "Space"),
					new Beat(startTime + gap * 1697, "J"), new Beat(startTime + gap * 1692, "L"),
					new Beat(startTime + gap * 1700, "D"), new Beat(startTime + gap * 1701, "D"),
					new Beat(startTime + gap * 1702, "K"), new Beat(startTime + gap * 1706, "Space"),
					new Beat(startTime + gap * 1707, "J"), new Beat(startTime + gap * 1702, "L"),
					new Beat(startTime + gap * 1710, "D"), new Beat(startTime + gap * 1711, "D"),
					new Beat(startTime + gap * 1712, "K"), new Beat(startTime + gap * 1716, "Space"),
					new Beat(startTime + gap * 1717, "J"), new Beat(startTime + gap * 1712, "L"),
					new Beat(startTime + gap * 1720, "D"), new Beat(startTime + gap * 1721, "D"),
					new Beat(startTime + gap * 1722, "K"), new Beat(startTime + gap * 1726, "Space"),
					new Beat(startTime + gap * 1727, "J"), new Beat(startTime + gap * 1722, "L"),
					new Beat(startTime + gap * 1730, "D"), new Beat(startTime + gap * 1731, "D"),
					new Beat(startTime + gap * 1732, "K"), new Beat(startTime + gap * 1736, "Space"),
					new Beat(startTime + gap * 1737, "J"), new Beat(startTime + gap * 1732, "L"),
					new Beat(startTime + gap * 1740, "D"), new Beat(startTime + gap * 1741, "D"),
					new Beat(startTime + gap * 1742, "K"), new Beat(startTime + gap * 1746, "Space"),
					new Beat(startTime + gap * 1747, "J"), new Beat(startTime + gap * 1742, "L"),
					new Beat(startTime + gap * 1750, "D"), new Beat(startTime + gap * 1751, "D"),
					new Beat(startTime + gap * 1752, "K"), new Beat(startTime + gap * 1756, "Space"),
					new Beat(startTime + gap * 1757, "J"), new Beat(startTime + gap * 1752, "L"),
					new Beat(startTime + gap * 1760, "D"), new Beat(startTime + gap * 1761, "D"),
					new Beat(startTime + gap * 1762, "K"), new Beat(startTime + gap * 1766, "Space"),
					new Beat(startTime + gap * 1767, "J"), new Beat(startTime + gap * 1762, "L"),
					new Beat(startTime + gap * 1770, "D"), new Beat(startTime + gap * 1771, "D"),
					new Beat(startTime + gap * 1772, "K"), new Beat(startTime + gap * 1776, "Space"),
					new Beat(startTime + gap * 1777, "J"), new Beat(startTime + gap * 1772, "L"),
					new Beat(startTime + gap * 1780, "D"), new Beat(startTime + gap * 1781, "D"),
					new Beat(startTime + gap * 1782, "K"), new Beat(startTime + gap * 1786, "Space"),
					new Beat(startTime + gap * 1787, "J"), new Beat(startTime + gap * 1782, "L"),
					new Beat(startTime + gap * 1790, "D"), new Beat(startTime + gap * 1791, "D"),
					new Beat(startTime + gap * 1792, "K"), new Beat(startTime + gap * 1796, "Space"),
					new Beat(startTime + gap * 1797, "J"), new Beat(startTime + gap * 1792, "L"),
					new Beat(startTime + gap * 1800, "D"), new Beat(startTime + gap * 1801, "D"),
					new Beat(startTime + gap * 1802, "K"), new Beat(startTime + gap * 1806, "Space"),
					new Beat(startTime + gap * 1807, "J"), new Beat(startTime + gap * 1802, "L"),
					new Beat(startTime + gap * 1810, "D"), new Beat(startTime + gap * 1811, "D"),
					new Beat(startTime + gap * 1812, "K"), new Beat(startTime + gap * 1816, "Space"),
					new Beat(startTime + gap * 1817, "J"), new Beat(startTime + gap * 1812, "L"),
					new Beat(startTime + gap * 1820, "D"), new Beat(startTime + gap * 1821, "D"),
					new Beat(startTime + gap * 1822, "K"), new Beat(startTime + gap * 1826, "Space"),
					new Beat(startTime + gap * 1827, "J"), new Beat(startTime + gap * 1822, "L"),
					new Beat(startTime + gap * 1830, "D"), new Beat(startTime + gap * 1831, "D"),
					new Beat(startTime + gap * 1832, "K"), new Beat(startTime + gap * 1836, "Space"),
					new Beat(startTime + gap * 1837, "J"), new Beat(startTime + gap * 1832, "L"),
					new Beat(startTime + gap * 1840, "D"), new Beat(startTime + gap * 1841, "D"),
					new Beat(startTime + gap * 1842, "K"), new Beat(startTime + gap * 1846, "Space"),
					new Beat(startTime + gap * 1847, "J"), new Beat(startTime + gap * 1842, "L"),
					new Beat(startTime + gap * 1850, "D"), new Beat(startTime + gap * 1851, "D"),
					new Beat(startTime + gap * 1852, "K"), new Beat(startTime + gap * 1856, "Space"),
					new Beat(startTime + gap * 1857, "J"), new Beat(startTime + gap * 1852, "L"),
					new Beat(startTime + gap * 1860, "D"), new Beat(startTime + gap * 1861, "D"),
					new Beat(startTime + gap * 1862, "K"), new Beat(startTime + gap * 1866, "Space"),
					new Beat(startTime + gap * 1867, "J"), new Beat(startTime + gap * 1862, "L"),
					new Beat(startTime + gap * 1870, "D"), new Beat(startTime + gap * 1871, "D"),
					new Beat(startTime + gap * 1872, "K"), new Beat(startTime + gap * 1876, "Space"),
					new Beat(startTime + gap * 1877, "J"), new Beat(startTime + gap * 1872, "L"),
					new Beat(startTime + gap * 1880, "D"), new Beat(startTime + gap * 1881, "D"),
					new Beat(startTime + gap * 1882, "K"), new Beat(startTime + gap * 1886, "Space"),
					new Beat(startTime + gap * 1887, "J"), new Beat(startTime + gap * 1882, "L"),
					new Beat(startTime + gap * 1890, "D"), new Beat(startTime + gap * 1891, "D"),
					new Beat(startTime + gap * 1892, "K"), new Beat(startTime + gap * 1896, "Space"),
					new Beat(startTime + gap * 1897, "J"), new Beat(startTime + gap * 1892, "L"),
					new Beat(startTime + gap * 1900, "D"), new Beat(startTime + gap * 1901, "D"),
					new Beat(startTime + gap * 1902, "K"), new Beat(startTime + gap * 1906, "Space"),
					new Beat(startTime + gap * 1907, "J"), new Beat(startTime + gap * 1902, "L"),
					new Beat(startTime + gap * 1910, "D"), new Beat(startTime + gap * 1911, "D"),
					new Beat(startTime + gap * 1912, "K"), new Beat(startTime + gap * 1916, "Space"),
					new Beat(startTime + gap * 1917, "J"), new Beat(startTime + gap * 1912, "L"),
					new Beat(startTime + gap * 1920, "D"), new Beat(startTime + gap * 1921, "D"),
					new Beat(startTime + gap * 1922, "K"), new Beat(startTime + gap * 1926, "Space"),
					new Beat(startTime + gap * 1927, "J"), new Beat(startTime + gap * 1922, "L"),

			};

		} else if (titleName.equals("Smoking") && difficulty.equals("Hard")) {
			// int startTime = 1000 - Main.REACH_TIME * 1000;
			beats = new Beat[] { new Beat(3090, "J"), new Beat(3440, "K"), new Beat(3800, "L"), new Beat(4550, "J"),
					new Beat(4840, "K"), new Beat(5200, "L"), new Beat(6040, "J"), new Beat(6360, "K"),
					new Beat(6740, "L"), new Beat(7580, "J"), new Beat(7890, "K"), new Beat(8220, "L"),
					new Beat(9040, "J"), new Beat(9300, "K"), new Beat(9670, "L"), new Beat(10480, "J"),
					new Beat(10790, "K"), new Beat(11080, "L"), new Beat(12020, "Space"), new Beat(12890, "S"),
					new Beat(13230, "D"), new Beat(13500, "F"), new Beat(14300, "J"), new Beat(14560, "K"),
					new Beat(14760, "L"), new Beat(14930, "J"), new Beat(15400, "K"), new Beat(15570, "K"),
					new Beat(18890, "J"), new Beat(19200, "K"), new Beat(19350, "L"), new Beat(20020, "J"),
					new Beat(20360, "K"), new Beat(20650, "J"), new Beat(21160, "F"), new Beat(21660, "D"),
					new Beat(22050, "S"), new Beat(22530, "Space"), new Beat(23320, "J"), new Beat(24540, "K"),
					new Beat(24850, "L"), new Beat(25160, "J"), new Beat(25500, "F"), new Beat(25910, "D"),
					new Beat(26260, "S"), new Beat(26690, "Space"), new Beat(27040, "Space"), new Beat(27640, "J"),
					new Beat(28070, "K"), new Beat(28400, "J"), new Beat(28530, "K"), new Beat(29330, "J"),
					new Beat(29730, "K"), new Beat(30870, "J"), new Beat(31190, "K"), new Beat(31400, "J"),
					new Beat(31620, "K"), new Beat(32070, "J"), new Beat(32240, "K"), new Beat(32740, "D"),
					new Beat(32850, "S"), new Beat(33560, "L"), new Beat(33770, "J"), new Beat(34100, "K"),
					new Beat(34470, "D"), };
		} else if (titleName.equals("Hold me") && difficulty.equals("Easy")) {
			// int startTime = 1000 - Main.REACH_TIME * 1000;
			beats = new Beat[] { new Beat(1940, "J"), new Beat(2350, "J"), new Beat(2800, "J"), new Beat(3300, "J"),
					new Beat(3730, "J"), new Beat(5140, "K"), new Beat(5150, "D"), new Beat(8790, "F"),
					new Beat(8790, "J"), new Beat(12400, "L"), new Beat(12400, "S"), new Beat(16120, "J"),
					new Beat(16579, "F"), new Beat(16980, "J"), new Beat(17400, "F"), new Beat(17850, "J"),
					new Beat(18320, "F"), new Beat(18770, "K"), new Beat(19260, "D"), new Beat(19670, "L"),
					new Beat(20160, "S"), new Beat(20600, "J"), new Beat(21080, "D"), new Beat(21510, "K"),
					new Beat(21910, "F"), new Beat(22370, "L"), new Beat(22850, "S"), new Beat(23310, "S"),
					new Beat(23310, "J"), new Beat(23730, "S"), new Beat(23730, "J"), new Beat(24200, "K"),
					new Beat(24220, "D"), new Beat(24670, "K"), new Beat(24690, "D"), new Beat(25140, "F"),
					new Beat(25140, "L"), new Beat(25590, "L"), new Beat(25610, "F"), new Beat(26030, "K"),
					new Beat(26070, "D"), new Beat(26460, "S"), new Beat(26460, "L"), new Beat(26940, "J"),
					new Beat(26960, "F"), new Beat(27410, "J"), new Beat(27850, "K"), new Beat(28390, "F"),
					new Beat(28810, "D"), new Beat(29190, "L"), new Beat(29490, "J"), new Beat(29630, "S"),
					new Beat(29800, "K"), new Beat(30240, "D"), new Beat(30610, "F"), };
		} else if (titleName.equals("Hold me") && difficulty.equals("Hard")) {

			beats = new Beat[] { new Beat(1940, "J"), new Beat(2350, "J"), new Beat(2800, "J"), new Beat(3300, "J"),
					new Beat(3730, "J"), new Beat(5140, "K"), new Beat(5150, "D"), new Beat(8790, "F"),
					new Beat(8790, "J"), new Beat(12400, "L"), new Beat(12400, "S"), new Beat(16120, "J"),
					new Beat(16579, "F"), new Beat(16980, "J"), new Beat(17400, "F"), new Beat(17850, "J"),
					new Beat(18320, "F"), new Beat(18770, "K"), new Beat(19260, "D"), new Beat(19670, "L"),
					new Beat(20160, "S"), new Beat(20600, "J"), new Beat(21080, "D"), new Beat(21510, "K"),
					new Beat(21910, "F"), new Beat(22370, "L"), new Beat(22850, "S"), new Beat(23310, "S"),
					new Beat(23310, "J"), new Beat(23730, "S"), new Beat(23730, "J"), new Beat(24200, "K"),
					new Beat(24220, "D"), new Beat(24670, "K"), new Beat(24690, "D"), new Beat(25140, "F"),
					new Beat(25140, "L"), new Beat(25590, "L"), new Beat(25610, "F"), new Beat(26030, "K"),
					new Beat(26070, "D"), new Beat(26460, "S"), new Beat(26460, "L"), new Beat(26940, "J"),
					new Beat(26960, "F"), new Beat(27410, "J"), new Beat(27850, "K"), new Beat(28390, "F"),
					new Beat(28810, "D"), new Beat(29190, "L"), new Beat(29490, "J"), new Beat(29630, "S"),
					new Beat(29800, "K"), new Beat(30240, "D"), new Beat(30610, "F"), };

		} else if (titleName.equals("Answer") && difficulty.equals("Easy")) {
			// int startTime = 1000 - Main.REACH_TIME * 1000;
			beats = new Beat[] { new Beat(1940, "J"), new Beat(2350, "J"), new Beat(2800, "J"), new Beat(3300, "J"),
					new Beat(3730, "J"), new Beat(5140, "K"), new Beat(5150, "D"), new Beat(8790, "F"),
					new Beat(8790, "J"), new Beat(12400, "L"), new Beat(12400, "S"), new Beat(16120, "J"),
					new Beat(16579, "F"), new Beat(16980, "J"), new Beat(17400, "F"), new Beat(17850, "J"),
					new Beat(18320, "F"), new Beat(18770, "K"), new Beat(19260, "D"), new Beat(19670, "L"),
					new Beat(20160, "S"), new Beat(20600, "J"), new Beat(21080, "D"), new Beat(21510, "K"),
					new Beat(21910, "F"), new Beat(22370, "L"), new Beat(22850, "S"), new Beat(23310, "S"),
					new Beat(23310, "J"), new Beat(23730, "S"), new Beat(23730, "J"), new Beat(24200, "K"),
					new Beat(24220, "D"), new Beat(24670, "K"), new Beat(24690, "D"), new Beat(25140, "F"),
					new Beat(25140, "L"), new Beat(25590, "L"), new Beat(25610, "F"), new Beat(26030, "K"),
					new Beat(26070, "D"), new Beat(26460, "S"), new Beat(26460, "L"), new Beat(26940, "J"),
					new Beat(26960, "F"), new Beat(27410, "J"), new Beat(27850, "K"), new Beat(28390, "F"),
					new Beat(28810, "D"), new Beat(29190, "L"), new Beat(29490, "J"), new Beat(29630, "S"),
					new Beat(29800, "K"), new Beat(30240, "D"), new Beat(30610, "F"), };
		} else if (titleName.equals("Answer") && difficulty.equals("Hard")) {

			beats = new Beat[] { new Beat(1940, "J"), new Beat(2350, "J"), new Beat(2800, "J"), new Beat(3300, "J"),
					new Beat(3730, "J"), new Beat(5140, "K"), new Beat(5150, "D"), new Beat(8790, "F"),
					new Beat(8790, "J"), new Beat(12400, "L"), new Beat(12400, "S"), new Beat(16120, "J"),
					new Beat(16579, "F"), new Beat(16980, "J"), new Beat(17400, "F"), new Beat(17850, "J"),
					new Beat(18320, "F"), new Beat(18770, "K"), new Beat(19260, "D"), new Beat(19670, "L"),
					new Beat(20160, "S"), new Beat(20600, "J"), new Beat(21080, "D"), new Beat(21510, "K"),
					new Beat(21910, "F"), new Beat(22370, "L"), new Beat(22850, "S"), new Beat(23310, "S"),
					new Beat(23310, "J"), new Beat(23730, "S"), new Beat(23730, "J"), new Beat(24200, "K"),
					new Beat(24220, "D"), new Beat(24670, "K"), new Beat(24690, "D"), new Beat(25140, "F"),
					new Beat(25140, "L"), new Beat(25590, "L"), new Beat(25610, "F"), new Beat(26030, "K"),
					new Beat(26070, "D"), new Beat(26460, "S"), new Beat(26460, "L"), new Beat(26940, "J"),
					new Beat(26960, "F"), new Beat(27410, "J"), new Beat(27850, "K"), new Beat(28390, "F"),
					new Beat(28810, "D"), new Beat(29190, "L"), new Beat(29490, "J"), new Beat(29630, "S"),
					new Beat(29800, "K"), new Beat(30240, "D"), new Beat(30610, "F"), };

		}
		;

		int i = 0;
		gameMusic.start();
		while (i < beats.length && !isInterrupted()) {
			boolean dropped = false;
			if (beats[i].getTime() <= gameMusic.getTime()) {
				Note note = new Note(beats[i].getNoteName()); // 生成Note
				// note 开始运行
				note.start(); // 开始下落
				noteList.add(note);
				i++;
				dropped = true;
			}
			if (!dropped) {
				try {
					Thread.sleep(5);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

//		try {
//			gameMusic.join();
//			System.out.println("写啥");
//			close();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
	}

	private void judge(String input) {
		// TODO 自动生成的方法存根
		for (int i = 0; i < noteList.size(); i++) {
			Note note = noteList.get(i);
			if (input.equals(note.getNoteType())) {
				judgeEvent(note.judge());
				break; // 退出当前循环

			}
		}

	}

	public void judgeEvent(String judge) {
		if (!judge.equals("None")) {
			blueFlareImage = new ImageIcon(Main.class.getResource("../images/Flare_BuleCircle.png")).getImage();
		}
		if (judge.equals("Miss")) {
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgeMiss.png")).getImage();
		} else if (judge.equals("Late")) {
			score += 50;
			combo++;
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgeLate.png")).getImage();
		} else if (judge.equals("Good")) {
			score += 80;
			combo++;
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgeGood.png")).getImage();
		} else if (judge.equals("Great")) {
			score += 100;
			combo++;
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgeGreat.png")).getImage();
		} else if (judge.equals("Perfect")) {
			score += 150;
			combo++;
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgePerfect.png")).getImage();
		} else if (judge.equals("Early")) {
			score += 50;
			combo++;
			judgeImage = new ImageIcon(Main.class.getResource("../images/judgeEarly.png")).getImage();
		}
	}

	// 重写run()方法
	@Override
	public void run() {
		// TODO 自动生成的方法存根
		// 获取所有的notes
		dropNotes(this.titleName);

	}

}
