package com.ecommerce.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {

        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config/framework.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("framework.properties file not found.");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Unable to load framework.properties", e);
        }

    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

}
