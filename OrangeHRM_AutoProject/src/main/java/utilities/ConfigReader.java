package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Properties props = new Properties();
    private static boolean loaded = false;

    public static void load() {
        if (loaded) return;
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            loaded = true;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String get(String key, String defaultVal) {
        return props.getProperty(key, defaultVal);
    }
}
