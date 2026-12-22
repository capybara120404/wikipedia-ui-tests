package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public final class ConfigLoader {
    private final Properties properties;

    private ConfigLoader(Properties properties) {
        this.properties = properties;
    }

    public static ConfigLoader fromClasspath(String resourceName) {
        if (resourceName == null || resourceName.isBlank()) {
            throw new IllegalArgumentException("resourceName must not be blank");
        }

        Properties properties = new Properties();
        InputStream inputStream = ConfigLoader.class.getClassLoader().getResourceAsStream(resourceName);
        if (inputStream == null) {
            throw new IllegalStateException("Configuration resource not found: " + resourceName);
        }

        try (inputStream) {
            properties.load(inputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load configuration resource: " + resourceName, exception);
        }

        return new ConfigLoader(properties);
    }

    public String required(String key) {
        validateKey(key);
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required configuration key is missing or blank: " + key);
        }
        return value.trim();
    }

    public boolean booleanValue(String key, boolean defaultValue) {
        validateKey(key);
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        String normalized = value.trim().toLowerCase(Locale.ROOT);
        if (normalized.equals("true")) {
            return true;
        }
        if (normalized.equals("false")) {
            return false;
        }

        throw new IllegalStateException("Invalid boolean configuration value for key " + key + ": " + value);
    }

    public int intValue(String key, int defaultValue) {
        validateKey(key);
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalStateException("Invalid integer configuration value for key " + key + ": " + value, exception);
        }
    }

    private void validateKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("Configuration key must not be blank");
        }
    }
}
