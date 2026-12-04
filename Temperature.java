public class Temperature{

private double temperature;

	public Temperature(double temperature){
		this.temperature = temperature;
	}
	
	public static Temperature fromFahrenheit(double fahrenheit){
		Temperature celsius = new Temperature((fahrenheit-32)*(5.0/9));
		return celsius;
	}
	
	public String toString(){
		return temperature + " C";
	}
	
	public double getCelsius(){
		return temperature;
	}
	
	public double getFahrenheit(){
		return temperature*(9.0/5)+32;
	}
	
	public boolean warmerThan(Temperature other){
		return this.getCelsius()>other.getCelsius();
	}
	
	public boolean isFreezing(){
		return this.getCelsius()<=0;
	}
	
	public double warm(double increase){
		temperature+=increase;
		return temperature;
	}
	
	public boolean equals(Temperature other){
		return this.getCelsius()==other.getCelsius();
	}
}
