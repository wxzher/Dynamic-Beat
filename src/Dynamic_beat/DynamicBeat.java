package Dynamic_beat;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import javax.swing.*;

// 使其继承自JFrame,让其实现图形的绘制
public class DynamicBeat extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4907598771403025245L;
	private Image screenImage; // 屏幕图片
	private Graphics screenGraphic; // 屏幕图像

	private ImageIcon quitButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/quitButtonEntered.png"));
	private ImageIcon quitButtonBasicImage = new ImageIcon(Main.class.getResource("../images/quitButtonBasic.png"));

	private ImageIcon startButtonBasicImage = new ImageIcon(Main.class.getResource("../images/startButtonBasic.png"));
	private ImageIcon startButtonEnteredImage = new ImageIcon(
			Main.class.getResource("../images/startButtonEntered.png"));

	private ImageIcon exitButtonBasicImage = new ImageIcon(Main.class.getResource("../images/exitButtonBasic.png"));
	private ImageIcon exitButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/exitButtonEntered.png"));

	private ImageIcon leftButtonBasicImage = new ImageIcon(Main.class.getResource("../images/leftButtonBasic.png"));
	private ImageIcon leftButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/leftButtonEntered.png"));

	private ImageIcon rigthButtonBasicImage = new ImageIcon(Main.class.getResource("../images/rightButtonBasic.png"));
	private ImageIcon rightButtonEnteredImage = new ImageIcon(
			Main.class.getResource("../images/rightButtonEntered.png"));
	private ImageIcon easyButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/easyButtonEntered.png"));
	private ImageIcon easyButtonBasicImage = new ImageIcon(Main.class.getResource("../images/easyButtonBasic.png"));
	private ImageIcon hardButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/hardButtonEntered.png"));
	private ImageIcon hardButtonBasicImage = new ImageIcon(Main.class.getResource("../images/hardButtonBasic.png"));
	private ImageIcon backButtonEnteredImage = new ImageIcon(Main.class.getResource("../images/backButtonEntered.png"));
	private ImageIcon backButtonBasicImage = new ImageIcon(Main.class.getResource("../images/backButtonBasic.png"));

	// getResource() 根据资源的位置获取图片文件

	// 游戏首页的背景
	private Image background = new ImageIcon(Main.class.getResource("../images/background(title).png")).getImage();

	// 菜单
	private JLabel menuBar = new JLabel(new ImageIcon(Main.class.getResource("../images/menuBar.png")));

	// 退出按钮
	private JButton quitButton = new JButton(quitButtonBasicImage);
	private JButton startButton = new JButton(startButtonBasicImage);
	private JButton exitButton = new JButton(exitButtonBasicImage);
	private JButton leftButton = new JButton(leftButtonBasicImage);
	private JButton rightButton = new JButton(rigthButtonBasicImage);
	private JButton easyButton = new JButton(easyButtonBasicImage);
	private JButton hardButton = new JButton(hardButtonBasicImage);
	private JButton backButton = new JButton(backButtonBasicImage);

	private int mouseX, mouseY; // 获取鼠标位置

	private boolean isMainScreen = false; // 判断是否进入主菜单界面
	private boolean isGameScreen = false; // 判断是否进入游戏界面

	ArrayList<Track> trackList = new ArrayList<Track>(); // 各种卡片的数组
	private Image titleImage;
	private Image selectedImage;
	private Music selectedMusic;
	private Music introMusic = new Music("intro_music.mp3", true);
	private int nowSelected = 0;

	// 创建游戏类
	public static Game game; // 使其在外可以直接被访问

	public DynamicBeat() {
		// 加载音乐图片和介绍
		trackList.add(new Track("Answer Title Image.png", "Answer Start Image.jpg", "Answer Game Image.jpg",
				"Answer.mp3", "Answer.mp3", "Answer"));
		trackList.add(new Track("Hold me Title Image.png", "Hold me Start Image.jpg", "Hold me Game Image.jpg",
				"Hold_Me.mp3", "Hold_Me.mp3", "Hold me"));
		trackList.add(new Track("Smoking Title Image.png", "Smoking Start Image.png", "Smoking Game Image.jpg",
				"Smoking.mp3", "Smoking.mp3", "Smoking"));

		setUndecorated(true);
		setTitle("Dynamic Beat"); // 设置标题
		setSize(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT); // 设置大小
		setResizable(false);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 使其可以通过右上角关闭
		setVisible(true);
		setBackground(new Color(0, 0, 0, 0)); // 背景改成白色
		setLayout(null);
		introMusic.start();
		// 加入键盘事件，为KeyListener类
		addKeyListener(new KeyListener());
		// 加入开始按钮
		startButton.setBounds(820, 100, 400, 100); // 位置和大小
		startButton.setBorderPainted(false);
		startButton.setContentAreaFilled(false);
		startButton.setFocusPainted(false);
		startButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				startButton.setIcon(startButtonEnteredImage);
				startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				buttonPressedMusicPlay();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				startButton.setIcon(startButtonBasicImage);
				startButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

			}

			@Override
			public void mousePressed(MouseEvent e) {
				enterMain();
			}
		});
		add(startButton);
		// 加入退出按钮
		quitButton.setBounds(1245, 0, 30, 30);
		quitButton.setBorderPainted(false);
		quitButton.setContentAreaFilled(false);
		quitButton.setFocusPainted(false);
		quitButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				quitButton.setIcon(quitButtonEnteredImage);
				quitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				buttonEnteredMusicPlay();

			}

			@Override
			public void mouseExited(MouseEvent e) {
				quitButton.setIcon(quitButtonBasicImage);
				quitButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
				buttonPressedMusicPlay();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				System.exit(0);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e1) {
					// TODO 自动生成的 catch 块
					e1.printStackTrace();
				}
			}
		});
		add(quitButton);
		// 加入停止按钮
		exitButton.setBounds(820, 280, 400, 100); // 位置和大小
		exitButton.setBorderPainted(false);
		exitButton.setContentAreaFilled(false);
		exitButton.setFocusPainted(false);
		exitButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				exitButton.setIcon(exitButtonEnteredImage);
				exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
				buttonEnteredMusic.start();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				exitButton.setIcon(exitButtonBasicImage);
				exitButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

			}

			@Override
			public void mousePressed(MouseEvent e) {
				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
				buttonEnteredMusic.start();
			}
		});
		add(exitButton);
		// 加入左部按键
		leftButton.setVisible(false);
		leftButton.setBounds(140, 310, 60, 60); // 位置和大小
		leftButton.setBorderPainted(false);
		leftButton.setContentAreaFilled(false);
		leftButton.setFocusPainted(false);

		leftButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				leftButton.setIcon(leftButtonEnteredImage);
				leftButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				buttonEnteredMusicPlay();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				leftButton.setIcon(leftButtonBasicImage);
				leftButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// 按钮事件
				selectLeft();
			}

		});
		add(leftButton);
		// 加入右部按键
		rightButton.setVisible(false);
		rightButton.setBounds(1080, 310, 60, 60); // 位置和大小
		rightButton.setBorderPainted(false);
		rightButton.setContentAreaFilled(false);
		rightButton.setFocusPainted(false);
		rightButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				rightButton.setIcon(rightButtonEnteredImage);
				rightButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				buttonEnteredMusicPlay();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				rightButton.setIcon(rigthButtonBasicImage);
				rightButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// 按钮事件
				selectRight();
			}
		});
		add(rightButton);
		easyButton.setVisible(false);
		easyButton.setBounds(375, 630, 250, 67); // Bounds=设置 (x,y,width,height)
		easyButton.setBorderPainted(false);
		easyButton.setContentAreaFilled(false);
		easyButton.setFocusPainted(false); //
		easyButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				easyButton.setIcon(easyButtonEnteredImage);
				easyButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
				buttonEnteredMusic.start();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				easyButton.setIcon(easyButtonBasicImage);
				easyButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}

			@Override
			public void mousePressed(MouseEvent e) {
				Music buttonPressedMusic = new Music("buttonPressedMusic.mp3", false);
				buttonPressedMusic.start();
				gameStart(nowSelected, "Easy");
			}
		});
		add(easyButton);
		hardButton.setVisible(false);
		hardButton.setBounds(655, 630, 250, 67);
		hardButton.setBorderPainted(false);
		hardButton.setContentAreaFilled(false);
		hardButton.setFocusPainted(false);
		hardButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				hardButton.setIcon(hardButtonEnteredImage);
				hardButton.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
				Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
				buttonEnteredMusic.start();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				hardButton.setIcon(hardButtonBasicImage); 
				hardButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR)); 
			}

			@Override
			public void mousePressed(MouseEvent e) {
				Music buttonPressedMusic = new Music("buttonPressedMusic.mp3", false);
				buttonPressedMusic.start();
				gameStart(nowSelected, "Hard");
			}
		});
		add(hardButton);
		// 添加返回按钮
		backButton.setVisible(false);
		backButton.setBounds(20, 50, 60, 60);
		backButton.setBorderPainted(false);
		backButton.setContentAreaFilled(false);
		backButton.setFocusPainted(false);
		backButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				backButton.setIcon(backButtonEnteredImage);
				backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
				buttonEnteredMusicPlay();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				backButton.setIcon(backButtonBasicImage);
				backButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}

			@Override
			public void mousePressed(MouseEvent e) {
				buttonPressedMusicPlay();
				// 返回前面的
				backMain();
			}
		});
		add(backButton);

		// 加入菜单栏
		menuBar.setBounds(0, 0, 1280, 30);
		// 绑定事件
		menuBar.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				mouseX = e.getX();
				mouseY = e.getY();
			}
		});

		menuBar.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				int x = e.getXOnScreen();
				int y = e.getYOnScreen();
				setLocation(x - mouseX, y - mouseY);

			}
		});
		add(menuBar);

	}

	// 重写paint方法
	@Override
	public void paint(Graphics g) {
		// TODO 自动生成的方法存根
		screenImage = createImage(Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT); // 定义图片尺寸
		screenGraphic = screenImage.getGraphics();
		screenDraw((Graphics2D) screenGraphic);// 将其转换成Graphics2D类
		/*
		 * Graphics 的一个子类 Graphics2D 该类中提供了更为丰富的接口来绘制更为复杂的需求。
		 */
		g.drawImage(screenImage, 0, 0, null);
	}

	private void screenDraw(Graphics2D g) {
		// TODO 自动生成的方法存根
		g.drawImage(background, 0, 0, null);
		// 设置主菜单界面的Image
		if (isMainScreen) {
			g.drawImage(selectedImage, 390, 110, null);
			g.drawImage(titleImage, 390, 110, null);
		}
		// 由组件绘制的图像，要绘制的时候直接调用drawImage
		// 设置游戏界面的Image
		if (isGameScreen) {
			game.screenDraw(g); // 绘制游戏图像
		}
		// 调用写入函数
		paintComponents(g);
		try {
			Thread.sleep(5);
		} catch (Exception e) {
			e.printStackTrace();
		}
		this.repaint();
	}

	private void selectTrack(int nowSelected2) {
		// TODO 自动生成的方法存根
		if (selectedMusic != null)
			selectedMusic.close();
		titleImage = new ImageIcon(Main.class.getResource("../images/" + trackList.get(nowSelected).getTitleImage()))
				.getImage();
		selectedImage = new ImageIcon(Main.class.getResource("../images/" + trackList.get(nowSelected).getStartImage()))
				.getImage();
		selectedMusic = new Music(trackList.get(nowSelected).getStartMusic(), true);
		selectedMusic.start();

	}

	// 往左的按钮事件
	private void selectLeft() {
		// TODO 自动生成的方法存根
		if (nowSelected == 0) // 判断不是初始的歌曲
			nowSelected = trackList.size() - 1;
		else
			nowSelected--;
		selectTrack(nowSelected);
	}

	private void selectRight() {
		// TODO 自动生成的方法存根
		if (nowSelected == trackList.size() - 1)
			nowSelected = 0; // 泅犁 急琶等 邦捞 付瘤阜邦捞扼搁 霉邦栏肺 捞悼
		else
			nowSelected++;
		selectTrack(nowSelected);
	}

	// 传入选择的音乐序号和难度
	public void gameStart(int nowSelected, String difficulty) {
		if (selectedMusic != null)
			selectedMusic.close();
		isMainScreen = false;
		isGameScreen = true;
		leftButton.setVisible(false);
		rightButton.setVisible(false);
		easyButton.setVisible(false);
		hardButton.setVisible(false);
		background = new ImageIcon(Main.class.getResource("../images/" + trackList.get(nowSelected).getGameImage()))
				.getImage();
		backButton.setVisible(true);
		setFocusable(true); // 控制键盘是否可以获得这个按钮的焦点
		// game类实例化
		// 根据所选择的音乐和难度
		game = new Game(trackList.get(nowSelected).getTitleName(), difficulty,
				trackList.get(nowSelected).getMusicLoc());
		// 开始游戏
		game.start();

	}

	private void enterMain() {
		// TODO 自动生成的方法存根
		selectTrack(0); // 选择第一首歌
		startButton.setVisible(false); // 设置成不可见
		exitButton.setVisible(false);
		leftButton.setVisible(true);
		rightButton.setVisible(true);
		easyButton.setVisible(true);
		hardButton.setVisible(true);
		background = new ImageIcon(Main.class.getResource("../images/mainBackground.jpg")).getImage(); // 加载图片
		isMainScreen = true; //
		introMusic.close(); // 关闭音乐

	}

	// 返回主菜单栏
	private void backMain() {
		// TODO 自动生成的方法存根
		game.close(); // 游戏终止
		isMainScreen = true; // 主菜单栏的Boolean设置为true
		isGameScreen = false; // 游戏界面的boolean设置为false
		leftButton.setVisible(true); // 使得左按钮可见
		rightButton.setVisible(true); // 使得右按钮可见
		easyButton.setVisible(true); // 简单按钮可见
		hardButton.setVisible(true); // 困难按钮可见
		background = new ImageIcon(Main.class.getResource("../images/background(title).png")).getImage();
		backButton.setVisible(false); // 返回按钮不可见
		selectTrack(nowSelected);// 当前卡片

	}

	public void gameOver() {

		backMain();
	}

	// 按钮enter音效
	public void buttonEnteredMusicPlay() {
		// TODO 自动生成的方法存根
		Music buttonEnteredMusic = new Music("buttonEnteredMusic.mp3", false);
		buttonEnteredMusic.start();
	}

	// 按钮press音效
	public void buttonPressedMusicPlay() {
		// TODO 自动生成的方法存根
		Music buttonPressedMusic = new Music("buttonPressedMusic.mp3", false);
		buttonPressedMusic.start();
	}

}
