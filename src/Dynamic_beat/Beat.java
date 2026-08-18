package Dynamic_beat;

public class Beat {
	private int time;
	private String noteName;

	/**
	 * @param time
	 * @param noteName
	 */
	public Beat(int time, String noteName) {
		super();
		this.time = time;
		this.noteName = noteName;
	}
	// getter和setter方法

	public int getTime() {
		return time;
	}

	public void setTime(int time) {
		this.time = time;
	}

	public String getNoteName() {
		return noteName;
	}

	public void setNoteName(String noteName) {
		this.noteName = noteName;
	}

}
