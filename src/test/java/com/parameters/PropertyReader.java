
package com.parameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
	private final Properties props = new Properties();

	// Loads properties from home.properties file
	public PropertyReader() {
		try (FileInputStream fis = new FileInputStream("src\\test\\resource\\PropertyFiles\\home.properties")) {
			props.load(fis);
		} catch (IOException e) {
			throw new RuntimeException("Unable to load BuyProperty.properties", e);
		}
	}

	// Returns the property value for the given key
	public String getProperty(String key) {
		return props.getProperty(key);
	}
}
