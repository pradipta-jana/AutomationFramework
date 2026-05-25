package com.automationexcersise.config;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
// Properties object to store key-value pairs from config file
private static Properties properties;

// Static block - runs once when class is loaded into memory
static {
    try {
        // Define path to config.properties file
        String configPath = "src/main/resources/config.properties";
        
        // Open file connection using FileInputStream
        FileInputStream fis = new FileInputStream(configPath);
        
        // Initialize properties object
        properties = new Properties();
        
        // Load key-value pairs from file into properties object
        properties.load(fis);
        
        // Close file connection after reading - free up resources
        fis.close();
    } catch (IOException e) {
       // Print error if config file not found or cannot be read
        e.printStackTrace();
    }
}

// Method to get value from config file using key
public static String getProperty(String key) {
    // Return value matching the key from properties object
    return properties.getProperty(key);
}


}
