public class VendingMachine{

private String name;
private int numProduct;
private int cost;
private int credit;
private static int totalSold = 0;

	public VendingMachine(String name, int numProduct, int cost){
		this.name = name;
		this.numProduct = numProduct;
		this.cost = cost;
		this.credit = 0;
	}
		
	public String toString(){
		return name+": " + (numProduct) + " left @ " + cost + "c, credit " + credit + "c";
	}
	
	public static int getTotalSold(){
		return totalSold;
	}
	
	public boolean insert(int money){
		if (isSoldOut()){
			return false;
		}
		credit+=money;
		return true;
	}
	
	public int purchase(){
		if (credit>=cost&&!this.isSoldOut()){
			numProduct--;
			totalSold++;
			int refund = credit;
			credit = 0;
			return refund-cost;
		}else{
		return -1;
	}
	}
	
	public int getCredit(){
		return credit;
	}
	
	public boolean isSoldOut(){
		return numProduct==0;
	}
	
	public int cancel(){
		int refund = credit;
		credit = 0;
		return refund;
	}
	
	
	
}
	
