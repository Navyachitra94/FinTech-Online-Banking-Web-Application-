package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

    private static ExtentReports extent;

    public static ExtentReports getReporter() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ParabankTestReport.html");
            spark.config().setReportName("Parabank Automation Report");
            spark.config().setDocumentTitle("Parabank Tests");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Sarah");
            extent.setSystemInfo("Project", "Parabank FinTech");
        }
        return extent;
    }
}
