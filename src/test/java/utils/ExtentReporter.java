package utils;

import java.awt.Desktop;                               // For opening HTML report automatically
import java.io.File;                                   // File handling
import java.io.IOException;                            // Exception handling
import java.text.SimpleDateFormat;                     // For timestamp formatting
import java.util.Date;                                 // Date object
import java.util.Map;                                  // Map interface
import java.util.concurrent.ConcurrentHashMap;         // Thread-safe map

import org.testng.ITestContext;                        // TestNG test context
import org.testng.ITestListener;                       // TestNG listener interface
import org.testng.ITestResult;                         // TestNG test result object

import com.aventstack.extentreports.ExtentReports;     // ExtentReports main class
import com.aventstack.extentreports.ExtentTest;        // Test/Node in ExtentReports
import com.aventstack.extentreports.Status;            // Status (PASS, FAIL, SKIP)
import com.aventstack.extentreports.reporter.ExtentSparkReporter;  // HTML reporter
import com.aventstack.extentreports.reporter.configuration.Theme;   // Report theme

public class ExtentReporter implements ITestListener {

private static ExtentReports extent;                    // ExtentReports instance
private static ExtentSparkReporter sparkReporter;       // Spark reporter instance
private static ThreadLocal<ExtentTest> testNode = new ThreadLocal<>(); // Thread-safe test node
private static Map<String, ExtentTest> testSuiteMap = new ConcurrentHashMap<>(); // Map for suites
private static String reportName;                       // Name of the generated report

public synchronized static ExtentReports getExtentInstance() { 
    if (extent == null) {                               // Initialize ExtentReports once
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // Generate timestamp
        reportName = "Extent-Report-" + timeStamp + ".html";    // Report file name
        String reportPath = System.getProperty("user.dir") + "\\reports\\" + reportName; // Full path

        sparkReporter = new ExtentSparkReporter(reportPath);     // Initialize Spark reporter
        sparkReporter.config().setDocumentTitle("API Automation Test Report"); // Set HTML title
        sparkReporter.config().setReportName("API Test Execution Summary");   // Set report name
        sparkReporter.config().setTheme(Theme.STANDARD);                         // Set theme

        extent = new ExtentReports();                     // Create ExtentReports object
        extent.attachReporter(sparkReporter);            // Attach reporter
        extent.setSystemInfo("Host Name", "Localhost");  // Set system info
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", System.getProperty("user.name"));
    }
    return extent;                                       // Return singleton instance
}

@Override
public void onStart(ITestContext context) {             // Triggered before suite starts
    String suiteName = context.getSuite().getName();    // Get suite name
    ExtentTest suiteNode = getExtentInstance().createTest(suiteName); // Create suite node
    testSuiteMap.put(context.getName(), suiteNode);     // Store in map

    suiteNode.info("Suite started: " + suiteName);     // Log suite start
    suiteNode.assignCategory("Suite: " + suiteName);   // Assign category
}

@Override
public void onTestStart(ITestResult result) {          // Triggered when a test method starts
    ExtentTest suiteNode = testSuiteMap.get(result.getTestContext().getName()); // Get suite node
    ExtentTest methodNode = suiteNode.createNode(result.getMethod().getMethodName()); // Create method node
    methodNode.assignCategory(result.getTestContext().getName()); // Assign category
    testNode.set(methodNode);                           // Store in ThreadLocal for thread safety
}

@Override
public void onTestSuccess(ITestResult result) {        // Triggered when a test passes
    ExtentTest test = testNode.get();                  // Get current test node
    test.log(Status.PASS, result.getMethod().getMethodName() + " passed."); // Log PASS
    test.info("Execution Time: " + getExecutionTime(result) + " ms");       // Log execution time
}

@Override
public void onTestFailure(ITestResult result) {        // Triggered when a test fails
    ExtentTest test = testNode.get();                  // Get current test node
    test.log(Status.FAIL, result.getMethod().getMethodName() + " failed."); // Log FAIL
    test.log(Status.FAIL, result.getThrowable());      // Log exception
    test.info("Execution Time: " + getExecutionTime(result) + " ms");       // Log execution time
}

@Override
public void onTestSkipped(ITestResult result) {        // Triggered when a test is skipped
    ExtentTest test = testNode.get();                  // Get current test node
    test.log(Status.SKIP, result.getMethod().getMethodName() + " skipped."); // Log SKIP
    test.info("Reason: " + result.getThrowable());     // Log reason
    test.info("Execution Time: " + getExecutionTime(result) + " ms");       // Log execution time
}

@Override
public void onFinish(ITestContext context) {           // Triggered after suite finishes
    ExtentTest suiteNode = testSuiteMap.get(context.getName()); // Get suite node
    suiteNode.info("Suite finished: " + context.getSuite().getName()); // Log finish
    suiteNode.info("Passed: " + context.getPassedTests().size());      // Log passed count
    suiteNode.info("Failed: " + context.getFailedTests().size());      // Log failed count
    suiteNode.info("Skipped: " + context.getSkippedTests().size());    // Log skipped count

    getExtentInstance().flush();                       // Write report to file
    //openReport();                                    // Optional: open automatically
}

private void openReport() {                             // Opens report in default browser
    try {
        File reportFile = new File(System.getProperty("user.dir") + "\\reports\\" + reportName); // File path
        Desktop.getDesktop().browse(reportFile.toURI());   // Open in browser
    } catch (IOException e) {
        e.printStackTrace();                             // Print error if cannot open
    }
}

private long getExecutionTime(ITestResult result) {      // Calculate test execution time
    return result.getEndMillis() - result.getStartMillis();
}

}
