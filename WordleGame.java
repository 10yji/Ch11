public class WordleGame{
	
	private int GuessesLeft;
	private boolean isSolved; 
	private String secret;
	
	
	public WordleGame(String secret){
		this.GuessesLeft = 6;
		this.isSolved = false;
		this.secret = secret;
	}
	
	public int getGuessesLeft(){
		return GuessesLeft;
	}
	
	public boolean isSolved(){
		return isSolved;
	}
	
	public boolean isOver(){
		return (GuessesLeft==0 || isSolved);
	}
	
	public String guess(String word){
		String hi = "";
		if (this.isOver()){
			return "GAME OVER";
		}else{
			if (word.equals(secret)){
				this.GuessesLeft-=1;
				this.isSolved=true;
				return "GGGGG";
			}else{
				this.GuessesLeft-=1;
				for (int i = 0; i<word.length(); i++){
					if (word.charAt(i)==secret.charAt(i)){
						hi+="G";
					}else if (secret.indexOf(word.charAt(i))!=-1){
						hi+="Y";
					}else{
						hi+="-";
					}
				}
			}
		} return hi;
	}
}
