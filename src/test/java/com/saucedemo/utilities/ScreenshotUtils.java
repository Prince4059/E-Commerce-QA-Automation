package com.saucedemo.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures PNG screenshots in the /screenshots folder (typically when a test fails).
 */
public final class ScreenshotUtils {

    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {
        // Utility class: prevent instantiation
    }

    /**
     * Takes a screenshot and returns its relative path from the reports folder
     * so ExtentReports can embed or link it cleanly.
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }

        String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        String fileName = safeName + "_" + timestamp + ".png";

        Path screenshotsDir = Paths.get(System.getProperty("user.dir"), "screenshots");
        Path destination = screenshotsDir.resolve(fileName);

        try {
            Files.createDirectories(screenshotsDir);
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            return "../screenshots/" + fileName;
        } catch (IOException e) {
            System.err.println("Could not save screenshot for " + testName + ": " + e.getMessage());
            return null;
        }
    }
}
