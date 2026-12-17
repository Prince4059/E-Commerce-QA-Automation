package com.saucedemo.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads test configuration values from src/test/resources/config.properties.
 * Any property can also be overridden from the command line using -Dkey=value.
 */
public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Could not find config.properties on the classpath.");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties.", e);
        }
    }

    private ConfigReader() {
        // Utility class: prevent instantiation
    }

    /**
     * Returns the configuration value for the given key.
     * Command-line system properties (-Dkey=value) take priority over config.properties.
     */
    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank() && !systemValue.startsWith("${")) {
            return systemValue.trim();
        }
        String fileValue = PROPERTIES.getProperty(key);
        return fileValue != null ? fileValue.trim() : null;
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return Integer.parseInt(value);
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
