package chronometer;

import java.time.LocalDateTime;

public class Chronometer {
	
	/** Initial time **/
	private LocalDateTime startTime;
	/** Final Time **/
	private LocalDateTime stopTime;
	
	
	//Methods
	public void Start() {
		this.startTime = LocalDateTime.now();
	}
	public void Stop() {
		this.stopTime = LocalDateTime.now();
	}
	public void Reset() {
		this.startTime = LocalDateTime.now();
		this.stopTime = null;
	}
	public String getTimeInterval() {
		if (this.startTime != null && this.stopTime != null) {
			long seconds = JodaDT.durationInSeconds(this.startTime, this.stopTime);
			long hours = seconds / 3600;
			seconds = seconds - (hours * 3600);
			long minutes = seconds / 60;
			seconds = seconds - (minutes * 60);
			return hours + ":" + minutes + ":" + seconds;
		}
		return " ";
	}
	
}
