public class ColorLab {
    public static void main(String[] args) {
		System.out.println(B3a());
		RGBColor teal = new RGBColor(14,91,102);
		RGBColor amber = new RGBColor(155,20,88);
		RGBColor paper = new RGBColor(242,243,241);
		System.out.println(darkest(paper, amber, teal));
    }
    
    public static String B3a(){
		RGBColor red = new RGBColor(225, 0, 0);
		RGBColor blue = new RGBColor(0, 0, 225);
		RGBColor[] gradient = new RGBColor[6];
		for (int i =0; i<=5; i++){
			gradient[i]= new RGBColor(225-(i*45),0,0+(i*45));
		}
		String hello = "";
		for (int i = 0; i<=5; i++){
			hello+= " " + gradient[i].toHex() + gradient[i].toString();
		}
		return hello;
}

	//B3b
	//1. because they are aliases for the same object, pointing to the same reference
	//2. because == checks if both are the same object in memory, while .equals checks if rgb values (clamped) are equal
	//3. because c4.inverse() doesnt do anything to c4 itself, so running c4.toHex after still prints out the original c4 value.
	
	public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		if (a.brightness()<b.brightness() && a.brightness()<b.brightness()){
			return a;
		}
		if (b.brightness()<a.brightness() && b.brightness()<c.brightness()){
			return b;
		}
		if (c.brightness()<b.brightness() && c.brightness()<a.brightness()){
			return c;
		}
		return a;
	}
}
