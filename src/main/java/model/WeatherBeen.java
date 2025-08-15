package model;

public class WeatherBeen {
	String city;
	int month;
	double maxTemp;
	double minTemp;

	
	public WeatherBeen(String city, int month, double maxTemp, double minTemp) {
		this.city = city;
		this.month = month;
		this.maxTemp = maxTemp;
		this.minTemp = minTemp;
	}
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public double getMaxTemp() {
		return maxTemp;
	}
	public void setMaxTemp(double maxTemp) {
		this.maxTemp = maxTemp;
	}
	public double getMinTemp() {
		return minTemp;
	}
	public void setMinTemp(double minTemp) {
		this.minTemp = minTemp;
	}	
	
	public String toString() {
		return "都市：" + city  + "\t月：" + month  + "\t最高気温：" + maxTemp  + "\t最低気温：" + minTemp; 
	}
}
