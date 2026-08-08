package com.ecommerce.framework.config;

public class ConfigManager {
    public static String getBrowser() {
        return ConfigReader.getProperty("browser");
    }

    public static String getBaseUrl() {
        return ConfigReader.getProperty("base.url");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
                ConfigReader.getProperty("headless"));
    }

    public static boolean isIncognito() {
        return Boolean.parseBoolean(
                ConfigReader.getProperty("incognito"));
    }

    public static boolean isMaximize() {
        return Boolean.parseBoolean(
                ConfigReader.getProperty("maximize.window"));
    }

    public static long getExplicitWait() {
         return Long.parseLong(
                ConfigReader.getProperty("explicit.wait"));
}

}
