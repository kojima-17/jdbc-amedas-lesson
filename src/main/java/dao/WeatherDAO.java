package dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import model.WeatherBeen;

public class WeatherDAO {
	private Properties props;

	public WeatherDAO() {
		props = new Properties();
		try (InputStream input = WeatherDAO.class.getClassLoader().getResourceAsStream("db.properties")) {
			if (input == null) {
				throw new RuntimeException();
			}
			props.load(input);
			System.out.println("db.properties loaded");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public List<WeatherBeen> getWeatherByCity(String city) {
		String sql = "SELECT city, month, max_temp, min_temp FROM weather_info WHERE city = ?";
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, city);
			return createWeatherBeenList(ps);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<WeatherBeen> getWeatherByCitySerchLike(String city) {
		String sql = "SELECT city, month, max_temp, min_temp FROM weather_info WHERE city LIKE ?";
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			String word = "%" + city + "%"; 
			ps.setString(1, word);
			return createWeatherBeenList(ps);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<WeatherBeen> getWeatherByTopThreeMaxTemp() {
		String sql = "SELECT city, month, max_temp, min_temp FROM weather_info ORDER BY max_temp DESC LIMIT 3;";
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			return createWeatherBeenList(ps);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<WeatherBeen> getWeatherByTopThreeMinTemp() {
		String sql = "SELECT city, month, max_temp, min_temp FROM weather_info ORDER BY min_temp LIMIT 3;";
		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			return createWeatherBeenList(ps);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}


	private List<WeatherBeen> createWeatherBeenList(PreparedStatement ps){
		try(ResultSet rs = ps.executeQuery()){
			List<WeatherBeen> list = new ArrayList<>();
			while(rs.next()) {
				String city = rs.getString("city");
				int month = rs.getInt("month");
				double maxTemp = rs.getDouble("max_temp");
				double minTemp = rs.getDouble("min_temp");

				list.add(new WeatherBeen(city, month, maxTemp, minTemp));
			}
			return list;
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public Connection getConnection() {
		String url = props.getProperty("db.url");
		String db = props.getProperty("db.name");
		String user = props.getProperty("db.user");
		String password = props.getProperty("db.password");
		try {
			return DriverManager.getConnection(url + db, user, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
