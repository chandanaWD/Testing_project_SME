package com.smemanager.utils;

import com.smemanager.driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final String DIR = "test-output/screenshots/";

    private ScreenshotUtils() {}

    public static String captureScreenshot(String scenarioName) {
        new File(DIR).mkdirs();
        String ts   = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String name = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
        String path = DIR + name + "_" + ts + ".png";
        try {
            File src = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
            return path;
        } catch (IOException e) {
            return "";
        }
    }
}