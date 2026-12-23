package org.harender.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * Loads settings from config.properties file.
 * Also supports command-line overrides (e.g., mvn test -Dbrowser=edge).
 */
public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException("config.properties not found inside src/main/resources!");
            }
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Could not load config.properties file", e);
        }
    }

    public static String get(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
