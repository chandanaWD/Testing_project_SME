package com.smemanager.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_PATH = "src/main/resources/config.properties";

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
        }
    }

    public static String getAppUrl()        { return properties.getProperty("app.url"); }
    public static String getBrowser()       { return properties.getProperty("browser", "chrome"); }
    public static int getImplicitWait()     { return Integer.parseInt(properties.getProperty("implicit.wait", "10")); }
    public static int getExplicitWait()     { return Integer.parseInt(properties.getProperty("explicit.wait", "45")); }
    public static boolean isHeadless()      { return Boolean.parseBoolean(properties.getProperty("headless", "false")); }
    public static boolean isScreenshotOnFailure() { return Boolean.parseBoolean(properties.getProperty("screenshot.on.failure", "true")); }
    public static String getReportsPath()   { return properties.getProperty("reports.path", "test-output/ExtentReports/"); }
}