package demo.new_util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {

    private static Properties properties = new Properties();

    static {

        String path = "configuration.properties";

        try (FileInputStream file = new FileInputStream(path)) {
            properties.load(file);
        } catch (IOException e) {
            Logger logger = LoggerFactory.getLogger(Config.class);
            logger.error("Failed to load configuration properties", e);
            System.out.println("File not found");
        }
    }

    public static String getProperty(String keyword) {

        return properties.getProperty(keyword);

    }





}