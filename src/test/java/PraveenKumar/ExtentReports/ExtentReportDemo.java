package PraveenKumar.ExtentReports;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	ExtentReports ex;
	String path;
	WebDriver driver;

	@BeforeTest
	public void config() {
		path = System.getProperty("user.dir") + "\\myreports\\index.html";

		ExtentSparkReporter spark = new ExtentSparkReporter(path);
		spark.config().setReportName("my extent test results");
		spark.config().setDocumentTitle("Test Results");
		ex = new ExtentReports();
		ex.attachReporter(spark);
		ex.setSystemInfo("Tester", "JP");
	}

	@Test
	public void testDemo() {

		// ExtentTest test=
		ex.createTest("Initial Demo");
		 driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getTitle());
		driver.quit();
		// test.fail("results do not match");
		ex.flush();
	}


	@SuppressWarnings("deprecation")
	@AfterMethod
	public void tearDown() throws IOException {
		ex.flush();
		//driver.get("file:///" + path.replace("\\", "/"));
		Runtime.getRuntime().exec("cmd /c start chrome " + path); // with this command the html report open in chrome browser
	}

}
