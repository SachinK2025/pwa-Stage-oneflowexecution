package demo.new_util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {
    private static ExtentHtmlReporter config;
    private static ExtentReports reports;
    private static ExtentTest extentTest;

    static {
        config = new ExtentHtmlReporter("./extentReport/report.html");
        config.config().setTheme(Theme.DARK);
        config.config().setDocumentTitle("Extent Report");
        reports = new ExtentReports();
        reports.attachReporter(config);
    }

    public ExtentReport() {
        // Constructor for initializing ExtentReport class
    }

    public void startTest(String testName) {
        extentTest = reports.createTest(testName);
    }

    public void pass() {
        extentTest.pass("Pass");
    }

    public void fail() {
        extentTest.fail("FAILED");
    }

    public void endReport() {
        reports.flush();
    }
}
