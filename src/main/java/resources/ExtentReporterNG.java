package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {


    public static ExtentReports getExtentReports() {
        ExtentReports extentReports = new ExtentReports();
        String path = System.getProperty("user.dir") + "\\reports\\index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Framework Report");
        reporter.config().setDocumentTitle("My Report!!");

        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Tester", "LionKing");

        return extentReports;
    }
}
