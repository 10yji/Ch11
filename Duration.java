public class Duration{
	private int hours;
	private int minutes;
	private int seconds;
	
	public Duration(int hours, int minutes, int seconds){
		this.hours = hours;
		this.minutes = minutes;
		this.seconds = seconds;
		normalize();
	}
	
	public Duration(int totalSeconds){
		this(0,0,totalSeconds);
	}
	
	private void normalize(){
		if (seconds>=60){
			minutes+=(seconds/60);
			seconds=(seconds%60);
		}
		if (minutes>=60){
			hours+=(minutes/60);
			minutes=(minutes%60);
		}
	}
	
	public int getTotalSeconds(){
		return (hours*3600+minutes*60+seconds);
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSeconds(){
		return seconds;
	}
	
	public Duration add(Duration other){
		return new Duration(this.getTotalSeconds()+other.getTotalSeconds());
	}
	
	public void increment(int secs){
		seconds+=secs;
		normalize();
	}
	
	public boolean equals(Duration other){
		return other.getTotalSeconds()==this.getTotalSeconds();
	}
	
	public String toString(){
		return String.format("%d:%02d:%02d",hours,minutes,seconds);
	}
}
