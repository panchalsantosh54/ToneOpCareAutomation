package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties;

	// Load config.properties file
	public static void initProperties() {
		if (properties == null) {
			try {
				FileInputStream file = new FileInputStream(
						System.getProperty("user.dir") + "/src/test/resources/config.properties");
				properties = new Properties();
				properties.load(file);
			} catch (IOException e) {
				e.printStackTrace();
				throw new RuntimeException("❌ config.properties file not found.");
			}
		}
	}

	// Get property value by key
	public static String getProperty(String key) {
		if (properties == null) {
			initProperties();
		}
		return properties.getProperty(key);
	}
}
