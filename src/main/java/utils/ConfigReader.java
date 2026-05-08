package utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigReader.class);

    private static final Properties PROPERTIES = new Properties();

    private ConfigReader() {
        throw new UnsupportedOperationException("Utility class — should not be instantiated.");
    }

    static {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/testdata.properties");
            PROPERTIES.load(file);
        } catch (IOException e) {
            LOGGER.error("❌ Error loading properties file", e);
        }
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}
