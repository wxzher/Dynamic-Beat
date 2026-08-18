package Dynamic_beat;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

public class Music extends Thread {
	private Player player;
	private boolean isLoop;
	private File file;
	private FileInputStream fis;
	private BufferedInputStream bis;

	// 构造函数
	public Music(String name, boolean isLoop) {
		this.isLoop = isLoop;
		try {
			file = new File(Main.class.getResource("../music/" + name).toURI());
			// URI代表统一资源标识符,这里是获取的文件的路径
			fis = new FileInputStream(file);
			/*
			 * FileInputStream流被称为文件字节输入流，意思指对文件数据以字节的形式进行读取操作如读取图片视频等
			 * 抛出FileNotFoundException
			 */
			bis = new BufferedInputStream(fis); // 从缓冲区读取数据，效率更高
			// 创建播放器对象，把文件的缓冲流传入进去
			player = new Player(bis);
		} catch (URISyntaxException | FileNotFoundException | JavaLayerException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
	}

	// 获取播放进度函数
	public int getTime() {
		if (player == null) {
			return 0;
		}
		return player.getPosition(); // 获取播放进度
	}

	// 关闭音乐
	public void close() {
		isLoop = false;
		player.close();
		this.interrupt();
	}

	// 继承方法：运行
	@Override
	public void run() {
		// TODO 自动生成的方法存根
		try {
			do {

				player.play();
				fis = new FileInputStream(file);
				bis = new BufferedInputStream(fis);

			} while (isLoop);
		} catch (JavaLayerException | FileNotFoundException e) {

			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
	}

}
