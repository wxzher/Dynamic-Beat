package Dynamic_beat;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// 继承自KeyAdapter 
// 该类用于描述用户的操作（通过获取键盘事件）
public class KeyListener extends KeyAdapter {

	// 实现方法
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO 自动生成的方法存根
		if (e.getKeyCode() == KeyEvent.VK_S) {
			// getKeyCode()用于查知用户按了什么键
			// KeyEvent.VK_S就是S键盘移动对应的Code
			DynamicBeat.game.pressS();

		} else if (e.getKeyCode() == KeyEvent.VK_D) {

			DynamicBeat.game.pressD();

		} else if (e.getKeyCode() == KeyEvent.VK_F) {

			DynamicBeat.game.pressF();

		} else if (e.getKeyCode() == KeyEvent.VK_SPACE) {

			DynamicBeat.game.pressSpace();

		} else if (e.getKeyCode() == KeyEvent.VK_J) {

			DynamicBeat.game.pressJ();
		} else if (e.getKeyCode() == KeyEvent.VK_K) {

			DynamicBeat.game.pressK();

		} else if (e.getKeyCode() == KeyEvent.VK_L) {

			DynamicBeat.game.pressL();

		}

	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO 自动生成的方法存根
		if (e.getKeyCode() == KeyEvent.VK_S) {
			// getKeyCode()用于查知用户按了什么键
			// KeyEvent.VK_S就是S键盘移动对应的Code
			DynamicBeat.game.releaseS();

		} else if (e.getKeyCode() == KeyEvent.VK_D) {
			DynamicBeat.game.releaseD();

		} else if (e.getKeyCode() == KeyEvent.VK_F) {
			DynamicBeat.game.releaseF();

		} else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
			DynamicBeat.game.releaseSpace();

		} else if (e.getKeyCode() == KeyEvent.VK_J) {
			DynamicBeat.game.releaseJ();

		} else if (e.getKeyCode() == KeyEvent.VK_K) {
			DynamicBeat.game.releaseK();

		} else if (e.getKeyCode() == KeyEvent.VK_L) {
			DynamicBeat.game.releaseL();

		}
	}

}
