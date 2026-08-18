package Dynamic_beat;

// 该类可以视为轨道类
// 也就是选取音乐的时候出现的各种卡片
// 我们把卡片和卡片信息以及所需要到该卡片的方法一起封装到这里
public class Track {
	private String titleImage; // 图片名字
	private String startImage; // 开始图片的名字
	private String gameImage; // 游戏图片名
	private String startMusic; // 开始音乐
	private String MusicLoc; // 游戏音乐位置
	private String titleName;// 歌曲名字
	// 生成构造方法

	/**
	 * @param titleImage
	 * @param startImage
	 * @param gameImage
	 * @param startMusic
	 * @param MusicLoc
	 * @param titleName
	 */
	public Track(String titleImage, String startImage, String gameImage, String startMusic, String MusicLoc,
			String titleName) {
		super();
		this.titleImage = titleImage;
		this.startImage = startImage;
		this.gameImage = gameImage;
		this.startMusic = startMusic;
		this.MusicLoc = MusicLoc;
		this.titleName = titleName;
	}

	// 生成setter、getter方法
	public String getTitleImage() {
		return titleImage;
	}

	public void setTitleImage(String titleImage) {
		this.titleImage = titleImage;
	}

	public String getStartImage() {
		return startImage;
	}

	public void setStartImage(String startImage) {
		this.startImage = startImage;
	}

	public String getGameImage() {
		return gameImage;
	}

	public void setGameImage(String gameImage) {
		this.gameImage = gameImage;
	}

	public String getStartMusic() {
		return startMusic;
	}

	public void setStartMusic(String startMusic) {
		this.startMusic = startMusic;
	}

	public String getMusicLoc() {
		return MusicLoc;
	}

	public void setGameMusic(String MusicLoc) {
		this.MusicLoc = MusicLoc;
	}

	public String getTitleName() {
		return titleName;
	}

	public void setTitleName(String titleName) {
		this.titleName = titleName;
	}

}
