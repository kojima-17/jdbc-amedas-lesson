package controller;

import dao.WeatherDAO;
import view.WeatherView;

public class WeaherController {
	public static void main(String[] args) {
		WeatherView view = new WeatherView();
		WeatherDAO dao = new WeatherDAO();
		int infoType = 0;
		while(true) {
			infoType = view.dispMenu();
			switch(infoType) {
			case 1:
				String machingCity = view.inputMachingCity();
				view.dispMachWeather(machingCity, dao.getWeatherByCity(machingCity));
				break;
			case 2:
				String partMachingCity = view.inputPartMachingCity();
				view.dispMachWeather(partMachingCity, dao.getWeatherByCitySerchLike(partMachingCity));
				break;
			case 3:
				view.dispTopThreeMaxTemp(dao.getWeatherByTopThreeMaxTemp());
				break;
			case 4:
				view.dispTopThreeMinTemp(dao.getWeatherByTopThreeMinTemp());
				break;
			case 5:
				view.dispEnd();
				return;
			}
		}
	}
}
