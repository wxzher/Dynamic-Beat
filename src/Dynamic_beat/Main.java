package Dynamic_beat;

// 主类为了调用程序
public class Main {
	// 常量，设置整个程序窗口的大小
	public static final int SCREEN_WIDTH = 1280;
	public static final int SCREEN_HEIGHT = 720;
	public static final int NOTE_SPEED = 3; // 下落速度，主要用于每次下落的距离
	public static final int SLEEP_TIME = 10; // 如果不设置，方块会没有停止地下落
	public static final int REACH_TIME = 2;

	// 主方法
	public static void main(String[] args) {
		new DynamicBeat(); // 实例化一个新的DynamicBeat类对象
							// 实现对其无参构造函数的自动调用

	}

}
