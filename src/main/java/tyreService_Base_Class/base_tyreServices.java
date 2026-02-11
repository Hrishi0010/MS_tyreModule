package tyreService_Base_Class;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import org.testng.Assert;

import Genric_utility.Java_Utitlity;
import Genric_utility.MS_Excel_Utility;
import Genric_utility.Mistcloud_File_Utility;
import Genric_utility.Mistcloud_constraints;
import Genric_utility.UIWaitUtility;
import Genric_utility.WebDriver_Utility;
import Genric_utility.window_Handles;
import Genric_utility.Screenshot_utility;

import Micro_services_POM.POM_Login;
import Micro_services_POM.POM_MS_againstClaimGRN;
import Micro_services_POM.POM_MS_chassisGRN;
import Micro_services_POM.POM_MS_issueRecieve;
import Micro_services_POM.POM_MS_newRemould;
import Micro_services_POM.POM_MS_remouldTyreGRN;
import Micro_services_POM.POM_MS_resaleToBuyer;
import Micro_services_POM.POM_MS_scrap;
import Micro_services_POM.POM_MS_sendToClaim;
import Micro_services_POM.POM_MS_sendToRemould;
import Micro_services_POM.POM_MS_thefts;
import Micro_services_POM.POM_MS_tyreSupportMaster;
import Micro_services_POM.POM_MS_tyreSupport_Productlog;
import Micro_services_POM.POM_tyreLifeCycle;

@Listeners(Genric_utility.Listeners_utility.class)
public class base_tyreServices implements Mistcloud_constraints {

	public WebDriver driver;
	public static WebDriver listernerDriver;

	public Java_Utitlity java_utility = new Java_Utitlity();
	public Mistcloud_File_Utility file_Utility = new Mistcloud_File_Utility();
	public WebDriver_Utility webdriverUtility = new WebDriver_Utility();
	public UIWaitUtility explicit_Wait = new UIWaitUtility();
	public window_Handles windowHandles = new window_Handles();

	public MS_Excel_Utility excelUtility;

	// POMs
	public POM_Login microService_Login;
	public POM_MS_tyreSupportMaster tyreSupportMaster;
	public POM_tyreLifeCycle MS_tyrelifeCycle;
	public POM_MS_tyreSupport_Productlog MS_productLog;
	public POM_MS_newRemould ms_newRemould;
	public POM_MS_chassisGRN ms_chassisCRN;
	public POM_MS_againstClaimGRN ms_againstClaimGRN;
	public POM_MS_issueRecieve ms_issueReceive;
	public POM_MS_remouldTyreGRN ms_remouldTyreGRN;
	public POM_MS_resaleToBuyer ms_resaleToBuyer;
	public POM_MS_scrap ms_scrap;
	public POM_MS_sendToClaim ms_sendToClaim;
	public POM_MS_sendToRemould ms_sendToRemould;
	public POM_MS_thefts ms_thefts;

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("=== Test Suite Started ===");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("=== Test Suite Finished ===");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("--- Starting Tests ---");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("--- Tests Finished ---");
	}

	@BeforeClass
	public void setUp() throws IOException {

		String browser = file_Utility.propertyFile("browser");
		String url = file_Utility.propertyFile("url");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Unsupported Browser : " + browser);
		}

		listernerDriver = driver;

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);

		microService_Login = new POM_Login(driver);
		tyreSupportMaster = new POM_MS_tyreSupportMaster(driver);
		ms_newRemould = new POM_MS_newRemould(driver);
		MS_productLog = new POM_MS_tyreSupport_Productlog(driver);
		MS_tyrelifeCycle = new POM_tyreLifeCycle(driver);
		ms_chassisCRN = new POM_MS_chassisGRN(driver);
		ms_againstClaimGRN = new POM_MS_againstClaimGRN(driver);
		ms_issueReceive = new POM_MS_issueRecieve(driver);
		ms_resaleToBuyer = new POM_MS_resaleToBuyer(driver);
		ms_scrap = new POM_MS_scrap(driver);
		ms_thefts = new POM_MS_thefts(driver);
		ms_sendToClaim = new POM_MS_sendToClaim(driver);
		ms_sendToRemould = new POM_MS_sendToRemould(driver);

	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			System.out.println("Browser closed...");
		}
	}

	@BeforeMethod
	public void beforeMethod() throws IOException, InterruptedException {
		excelUtility = new MS_Excel_Utility(excel_path);
		loginToApplication();
	}

	@AfterMethod
	public void afterMethod() throws IOException {
		if (excelUtility != null) {
			excelUtility.closeExcel();
		}
		System.out.println("Test completed...");
	}

	public void loginToApplication() throws IOException, InterruptedException {

		microService_Login.getUsername().sendKeys(file_Utility.propertyFile("username"));

		microService_Login.getPassword().sendKeys(file_Utility.propertyFile("password"));

		microService_Login.getLoginButton().click();
		microService_Login.getTyre_GoToService_button().click();

		windowHandles.windowHandles(driver);
		Thread.sleep(10000);
	}

	/* ===================== SCREENSHOT HELPERS ===================== */

	public String takeStepScreenshot(String stepName) {
		return Screenshot_utility.captureStep(driver, stepName);
	}

	public String takeFailureScreenshot(String testName) {
		return Screenshot_utility.captureFailure(driver, testName);
	}

	public String takeSuccessScreenshot(String testName) {
		return Screenshot_utility.captureSuccess(driver, testName);
	}

	/* ================= VALIDATION HELPERS ================= */

	public void validateInputValue(WebElement element, String expectedValue, String fieldName) {

		String actualValue = element.getAttribute("value").trim();

		Assert.assertEquals(actualValue, expectedValue, fieldName + " validation failed!");
	}

}
