package view;

import java.util.List;
import java.util.Scanner;

import model.WeatherBeen;

public class WeatherView {
	private Scanner scan = new Scanner(System.in);
	
	public int dispMenu() {
		System.out.println("---メニュー---");
		return InputInfoType();
	}
	
	private int InputInfoType() {
		while (true){
			System.out.println("1. 都市の情報を表示(完全一致)");
			System.out.println("2. 都市の情報を表示(部分一致)");
			System.out.println("3. 年間最高気温トップ３都道府県を表示");
			System.out.println("4. 年間最低気温トップ３都道府県を表示");
			System.out.println("5. 終了");
			System.out.print("選択してください(1-5):");
			int type = scan.nextInt();
			scan.nextLine();
			System.out.println();
			if(type > 5 || type < 1) {
				System.err.println("1-5で入力してください");
				System.out.println();
			} else {
				return type;
			}
		}
	}
	
	public void dispMachWeather(String city, List<WeatherBeen> list) {
		System.out.println("--- 「" + city + "」(完全一致) の検索結果---");
		dispWeather(list);
	}
	
	public void dispPartMachWeather(String city, List<WeatherBeen> list) {
		System.out.println("--- 「" + city + "」(部分一致) の検索結果---");
		dispWeather(list);
	}
	
	public void dispTopThreeMaxTemp(List<WeatherBeen> list) {
		System.out.println("--- 年間最高気温トップ3 ---");
		for(int i = 0; i < list.size(); i++) {
			WeatherBeen wb = list.get(i);
			dispWeatherWithRank(i, wb.getCity(), wb.getMaxTemp(), wb.getMonth());
		}
	}
	
	public void dispTopThreeMinTemp(List<WeatherBeen> list) {
		System.out.println("--- 年間最低気温トップ3 ---");
		for(int i = 0; i < list.size(); i++) {
			WeatherBeen wb = list.get(i);
			dispWeatherWithRank(i, wb.getCity(), wb.getMinTemp(), wb.getMonth());
		}
	}
	
	public String inputMachingCity() {
		System.out.print("都市名(完全一致)を入力してください：");
		return scan.nextLine();
	}
	
	public String inputPartMachingCity() {
		System.out.print("都市名(完全一致)を入力してください：");
		return scan.nextLine();
	}
	
	public void dispEnd() {
		System.out.println("プログラムを終了します");
	}
	
	private void dispWeatherWithRank(int rank, String city, double temp, int month) {
		System.out.println("ランク" + rank + ": " + city + " 気温: " + temp +  " 月: " + month);
	}
	
	
	private void dispWeather(List<WeatherBeen> list) {
		if(list.size() != 0) {
			list.forEach(System.out::println);
		} else {
			System.out.println("結果なし");
		}
		System.out.println();
	}
	
	
}
