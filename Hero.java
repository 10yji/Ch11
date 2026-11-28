public class Hero{

	private String name;
	private int Hp;
	private int power;
	private static int heroCount = 0;
	private int maxHp;
	
	public Hero(String name, int maxHp, int power){
		this.name = name;
		this.maxHp = maxHp;
		this.Hp = maxHp;
		this.power = power;
		
		heroCount++;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHp(){
		return Hp;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		//why is this static??? ive never made a static accessor
		return heroCount;
	}
	
	public boolean isDefeated(){
		return (Hp==0);
	}
	
	public void takeDamage(int amount){
		if (Hp>=amount){
			Hp-=amount;
		}else{
			Hp=0;
		}
	}
	
	public void heal(int amount){
		if (!isDefeated()){
			if (Hp+amount>=maxHp){
				Hp=maxHp;
			}else{
				Hp+=amount;
			}
		}
	}
	
	public boolean attack(Hero target){
		if (this.isDefeated()||target.isDefeated()||target==this){
			return false;
		}else{
			target.takeDamage(this.getPower());
			return true;
		}
	}
		
		public String toString(){
			if (Hp>0){
				return (name + " [HP " + Hp +"/" + maxHp+"]");
			}else{
				return (name+ " [DEFEATED]");
			}
		}
	}
	
	
