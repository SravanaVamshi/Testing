package com.tmstesting.tmsapptesting.ui.util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentManager {

    private static ExtentReports extent;

    public synchronized static ExtentReports getInstance() {
        if (extent == null) {
            try {
                Path reportsDir = Path.of("reports");
                if (!Files.exists(reportsDir)) Files.createDirectories(reportsDir);

                Path reportPath = reportsDir.resolve("extent-report.html");
                ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toString());
                spark.config().setTheme(Theme.STANDARD);
                spark.config().setDocumentTitle("UI Automation Report");
                spark.config().setReportName("Regression Suite");

                extent = new ExtentReports();
                extent.attachReporter(spark);
                extent.setSystemInfo("Project", "TMS-APP Testing");
                extent.setSystemInfo("Platform", System.getProperty("os.name"));
                extent.setSystemInfo("Java", System.getProperty("java.version"));

            } catch (IOException e) {
                System.err.println("Failed to initialize ExtentReports: " + e.getMessage());
            }
        }
        return extent;
    }
}