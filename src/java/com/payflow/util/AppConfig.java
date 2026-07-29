package com.payflow.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for reading configuration settings from db.properties.
 * Provides thread-safe access to application properties.
 */
public class AppConfig {

    private static final Logger LOGGER = Logger.getLogger(AppConfig.class.getName());
    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private AppConfig() {
        // Private constructor to prevent instantiation
    }

    private static void loadProperties() {
        try (InputStream inputStream = AppConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (inputStream != null) {
                PROPERTIES.load(inputStream);
                LOGGER.info("db.properties loaded successfully.");
            } else {
                LOGGER.log(Level.SEVERE, "Unable to find db.properties in the classpath.");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading db.properties file", e);
        }
    }

    /**
     * Retrieves property value for given key.
     *
     * @param key property key name
     * @return property value or null if not found
     */
    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }

    /**
     * Retrieves property value for given key with default fallback.
     *
     * @param key          property key name
     * @param defaultValue default value to return if key is missing
     * @return property value or default value
     */
    public static String getProperty(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }

    /**
     * Retrieves property value as integer.
     *
     * @param key          property key name
     * @param defaultValue default integer value
     * @return integer property value
     */
    public static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                LOGGER.log(Level.WARNING, "Invalid integer property for key: " + key + ", using default: " + defaultValue);
            }
        }
        return defaultValue;
    }
}
