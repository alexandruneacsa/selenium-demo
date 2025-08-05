package framework.core;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties properties = new Properties();
	
	static {
		try {
			var input = new FileInputStream("config/config.properties");
			properties.load(input);
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String get(String key) {
		
		return properties.getProperty(key);
	}
}
