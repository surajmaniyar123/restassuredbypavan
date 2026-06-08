package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	Properties properties; // Holds key-value pairs from config file
	private static final String CONFIG_FILE_PATH = ".\\src\\test\\resources\\config.properties"; // Path to the configuration file

	public ConfigReader()   // Constructor loads the properties file
	{ 
		properties = new Properties(); 												// Initialize Properties object
		try (FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH)) // Open file input stream
		{
			properties.load(fileInputStream); 							// Load properties into Properties object
		} catch (IOException e)  										// Handle file loading exceptions
		{ 
			e.printStackTrace(); 											// Print stack trace for debugging
			throw new RuntimeException("Failed to load config.properties file");// Throw runtime exception if loading fails
		}
	}

	public String getProperty(String key)   // Get property value as String
	{ 
		return properties.getProperty(key); // Return value for the given key
	}

	public int getIntProperty(String key)   // Get property value as int
	{ 
		return Integer.parseInt(properties.getProperty(key)); // Convert String to int
	}

}
