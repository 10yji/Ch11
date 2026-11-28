public class VirtualPet {
		private String name;
		private int hunger;
		private int happiness;
		
	public VirtualPet(String name) {
		this.name = name;
		this.hunger = 5;
		this.happiness = 5;
	}
	
	public VirtualPet(String name, int hunger, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHunger(){
		return hunger;
	}
	
	public int getHappiness(){
		return happiness;
	}
	
	public void feed(){
		if (hunger>=3){
			hunger-=3;
		}else{
			hunger=0;
		}
	}
	
	public void play(){
		if (happiness<=8){
			happiness+=2;
		}else{
			happiness=10;
		}
		if (hunger<=9){
			hunger+=1;
		}else{
			hunger=10;
		}
	}
		
		public boolean isHappy(){
			return (happiness>=7&&hunger<=4);
		}
		
		public String toString(){
			return (name+ " (hunger " + hunger + ", happiness " + happiness +")");
}
}

