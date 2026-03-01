package testRRR.Utils;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestDataUtils {
	ExtentSparkReporter extentspreporter; 
	String cpath=System.getProperty("user.dir"); 
	extentspreporter = new ExtentSparkReporter(cpath +"/test-output/testReportvl.html");
	extentspreporter.config().setDocumentTitle("Bank Application automation Report");
	extentspreporter.config().setReportName("Login & Register test cases report");
	extentspreporter.config().setTheme(Theme.STANDARD); 
	extentspreporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'"); 
 
}
}