package com.learning.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportManager implements ITestListener
{
    public ExtentSparkReporter sparkReporter;
    public ExtentReports reports;
    public ExtentTest test;

    @Override
    public void onStart(ITestContext context)
    {
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");

        sparkReporter.config().setDocumentTitle("AutomationReport");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        reports = new ExtentReports();
        reports.attachReporter(sparkReporter);

        reports.setSystemInfo("Machine","localhost");
        reports.setSystemInfo("Environment","QA");
        reports.setSystemInfo("Tester","Manoj Kumar");
        reports.setSystemInfo("Browser","Chrome");
        reports.setSystemInfo("OS","Windows 10");
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        test = reports.createTest(result.getName());
        test.log(Status.PASS, "Test case PASSED is: "+result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        test = reports.createTest(result.getName());
        test.log(Status.FAIL, "Test case FAILED is: "+result.getName());
        test.log(Status.FAIL, "Test case FAILED, cause is: "+result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result)
    {
        test = reports.createTest(result.getName());
        test.log(Status.SKIP, "Test case SKIPPED is: "+result.getName());
    }

    @Override
    public void onFinish(ITestContext context)
    {
        reports.flush();
    }
}
