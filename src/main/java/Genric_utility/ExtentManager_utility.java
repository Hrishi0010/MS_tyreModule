package Genric_utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager_utility {

	private static ExtentReports extent;

	public static ExtentReports getExtent() {

		if (extent == null) {

			ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/AutomationReport.html");

			reporter.config().setReportName("Tyre Automation Execution Report");
			reporter.config().setDocumentTitle("Automation Test Report");

			extent = new ExtentReports();
			extent.attachReporter(reporter);

			// System info (optionalx
			extent.setSystemInfo("Project", "Tyre Life Cycle");
			extent.setSystemInfo("Framework", "Selenium + TestNG");
			extent.setSystemInfo("Tester", "Hrishi");
			extent.setSystemInfo("Environment", "QA");
		}
		return extent;
	}
}
