package Dynamic_beat;

import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;

public class Note extends Thread {

	private Image noteBasicImage = new ImageIcon(Main.class.getResource("../images/noteBasic.png")).getImage();
	private int x;
	private int y = -100;
	// private int y = 580 - (1000 / Main.SLEEP_TIME * Main.NOTE_SPEED )*
	// Main.REACH_TIME;;
	private String noteType;
	private boolean isProceeded = true; // 查看当前note的进度，是否继续

	/**
	 * 
	 * @param noteType
	 */
	public Note(String noteType) {
		this.noteType = noteType;
		if (noteType.equals("S")) {
			x = 228;
		} else if (noteType.equals("D")) {
			x = 332;
		} else if (noteType.equals("F")) {
			x = 436;
		} else if (noteType.equals("Space")) {
			x = 540;
		} else if (noteType.equals("J")) {
			x = 744;
		} else if (noteType.equals("K")) {
			x = 848;
		} else if (noteType.equals("L")) {
			x = 952;
		}

	}

	// 获取该note的type
	public String getNoteType() {
		return noteType;
	}

	// 返回Proceeded的值
	/**
	 * 
	 * @return
	 */
	public boolean isProceeded() {
		return isProceeded;
	}

	public void close() {
		isProceeded = false;
	}

	/**
	 * 
	 * @param g
	 */
	public void screenDraw(Graphics2D g) {
		if (noteType.equals("Space")) {
			g.drawImage(noteBasicImage, x, y, null);
			g.drawImage(noteBasicImage, x + 100, y, null);

		} else {
			g.drawImage(noteBasicImage, x, y, null);

		}

	}

	public void drop() {
		y += Main.NOTE_SPEED; // 每次下落的距离
		if (y > 620) {
			System.out.println("Miss");
			close();
		}
	}

	@Override
	public void run() {
		try {
			while (true) {
				drop();
				if (isProceeded) {
					Thread.sleep(Main.SLEEP_TIME); // 继续下落的话休息0.01s
				} else {
					interrupt(); // 中断
					break; // 与while相配合，共同保证drop不会是一直下落或者只下落一次
				}
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	// 判断机制
	public String judge() {
		if (y >= 613) {
			System.out.println("Late");
			close();
			return "Late";
		} else if (y >= 600) {
			System.out.println("Good");
			close();
			return "Good";
		} else if (y >= 587) {
			System.out.println("Great");
			close();
			return "Great";
		} else if (y >= 573) {
			System.out.println("Perfect");
			close();
			return "Perfect";
		} else if (y >= 565) {
			System.out.println("Great");
			close();
			return "Great";
		} else if (y >= 550) {
			System.out.println("Good");
			close();
			return "Good";
		} else if (y >= 535) {
			System.out.println("Early");
			close();
			return "Early";
		}
		return "None";

	}

	public int getY() {
		// TODO 自动生成的方法存根
		return this.y;
	}

}
