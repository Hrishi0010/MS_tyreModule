package TestScripts.Tyre_Support_Master;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.WebDriverWait;

import tyreService_Base_Class.base_tyreServices;

public class tyreLifeCycle_productLog extends base_tyreServices {

	@SuppressWarnings("unused")

	@org.testng.annotations.Test
	public void tyreLifeCycle_ProductLog() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait until visible
//		WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(), ' Tyre Brands ' )])[2]")));
//click on Product Log
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_tyreLifeCycle());
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_productLog());
		MS_tyrelifeCycle.getMS_productLog().click();
		Thread.sleep(3000);

//Enter Tyre Number and Click on search		
		MS_productLog.getProductLog_searchTextField().sendKeys(file_Utility.propertyFile("tyreNumber"));
		MS_productLog.getProductLog_searchTextField().sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		MS_productLog.getProductLog_searchButton().click();
		Thread.sleep(3000);

//Click on Export Button
//		MS_productLog.getProductLog_exportDetailsButton().click();
//		Thread.sleep(3000);

//Click on Inspection History Button
		MS_productLog.getProductLog_inspectionHistoryButton().click();
		Thread.sleep(2000);
		MS_productLog.getProductLog_crossButton().click();
		Thread.sleep(2000);

//Click on Back to Index
		MS_productLog.getProductLog_backToIndex().click();
		Thread.sleep(2000);

	}

}
