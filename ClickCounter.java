public class ClickCounter{

private int count; //how many times to click
private int click;

	public ClickCounter(int count){
		this.click = 0;
		this.count = count;
	}
	
	public int getCount(){
		return click;
	}
	
	public boolean isFull(){
		if (click>count){
			click=count;
		}
		return click==count;
	}
	
	public int click(){
		return click+=1;
	}
	
	public int reset(){
		return click=0;
	}
	
	public String toString(){
		return "Count: " + click + "/" + count;
	}
		
}
	
	
