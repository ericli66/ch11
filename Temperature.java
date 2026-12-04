//it tells me that this is a static method and returns a temperature
//because it would be duplicate and I chose clesius

public class Temperature {
	private double temperatureC;
	
	public Temperature(double temp) {
		temperatureC = temp;
	}
	
	public static Temperature fromFahrenheit(double f) {
		return new Temperature((f - 32) * 5 / 9);
	}
	
	public double getFahrenheit() {
		return temperatureC * 9/5 + 32;
	}
	
	public double getCelsius() {
		return temperatureC;
	}
	
	public boolean isFreezing() {
		return temperatureC < 0;
	}
	
	public boolean warmerThan(Temperature other) {
		return temperatureC > other.getCelsius();
	}
	
	public boolean equals(Temperature other) {
		return temperatureC == other.getCelsius();
	}
	
	public void warm(double amount) {
		temperatureC += amount;
	}
	
	public String toString() {
		return temperatureC + " C";
	}
}
