package com.saucedemo.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Creates and configures the shared ExtentReports HTML report at reports/ExtentReport.html.
 */
public final class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
        // Utility class: prevent instantiation
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            Path reportsDir = Paths.get(System.getProperty("user.dir"), "reports");
            try {
                Files.createDirectories(reportsDir);
            } catch (IOException e) {
                throw new IllegalStateException("Could not create reports directory.", e);
            }

            Path reportPath = reportsDir.resolve("ExtentReport.html");
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath.toString());
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("SauceDemo QA Automation Report");
            sparkReporter.config().setReportName("E-Commerce Functional Test Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Application", "SauceDemo E-Commerce");
            extentReports.setSystemInfo("URL", ConfigReader.get("baseUrl"));
            extentReports.setSystemInfo("Browser", ConfigReader.get("browser"));
            extentReports.setSystemInfo("Headless Mode", String.valueOf(ConfigReader.getBoolean("headless")));
            extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extentReports;
    }
}
