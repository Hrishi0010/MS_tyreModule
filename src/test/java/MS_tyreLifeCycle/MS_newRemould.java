package MS_tyreLifeCycle;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Genric_utility.RetryAnalyzer_utility;
import Genric_utility.StepLogger_utility;
import Genric_utility.WebDriver_Utility;
import tyreService_Base_Class.base_tyreServices;

@Listeners(Genric_utility.Listeners_utility.class)
public class MS_newRemould extends base_tyreServices {

	@SuppressWarnings("static-access")
	@Test(retryAnalyzer = RetryAnalyzer_utility.class, description = "New Remould Creation Test")
	public void new_Retread_GRN() throws InterruptedException, IOException {
//==== CLICK ON NEW REMOULD ====

		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_tyreLifeCycle());
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_newRemould());
		StepLogger_utility.stepAfter("Hover on Tyre Life Cycle menu");
		MS_tyrelifeCycle.getMS_newRemould().click();

//==== CLICK ON ADD NEW BUTTON ====

		ms_newRemould.getAddNew_NewRetread_button().click();
		StepLogger_utility.stepAfter("Hover on New Remould menu");

//==== Office Name ====

		ms_newRemould.getEnter_officeName().sendKeys(file_Utility.propertyFile("retread_officeName"));
		Thread.sleep(3000);
		StepLogger_utility.stepAfter("Enter Office Name");
		ms_newRemould.getEnter_officeName().sendKeys(Keys.ENTER);

//==== Vendor Name ====

		ms_newRemould.getEnter_vendorName().sendKeys(file_Utility.propertyFile("retread_vendor"));
		Thread.sleep(1000);
		StepLogger_utility.stepAfter("Enter Vendor Name");
		ms_newRemould.getEnter_vendorName().sendKeys(Keys.ENTER);

//==== ENTER VENDOR OFFICE

		ms_newRemould.getEnter_vendorOfficeName().sendKeys(file_Utility.propertyFile("retread_vendorOffice"));
		Thread.sleep(3000);
		StepLogger_utility.stepAfter("Enter Vendor Office Name");
		ms_newRemould.getEnter_vendorOfficeName().sendKeys(Keys.ENTER);

// ===== EXCEL DATA =====
		String sheetName = "NewRetreadData";
		int lastRow = excelUtility.getLastRowNum(sheetName);

		for (int i = 1; i <= lastRow; i++) {

			Map<String, String> data = excelUtility.getRowDataByHeader(sheetName, i);

//==== Challan Number ====

//			ms_newRemould.getEnter_challanNumber().clear();
			ms_newRemould.getEnter_challanNumber().sendKeys(data.get("ChallanNo"));
			StepLogger_utility.stepAfter("Enter Challan Number");

// ==== Number of Tyres ====
			/*
			 * ms_newRemould.getEnter_numberOfTyres().clear();
			 * ms_newRemould.getEnter_numberOfTyres() .sendKeys(data.get("No Of Tyres"));
			 */

// ==== Tyre Number ====

			ms_newRemould.getEnter_tyreNumber().clear();
			Thread.sleep(1000);
			ms_newRemould.getEnter_tyreNumber().sendKeys(data.get("TyreNo"));
			StepLogger_utility.stepAfter("Enter Tyre Number");
//			ms_newRemould.getEnter_tyreNumber().sendKeys(Keys.ENTER);

			// ====Size (select once per submission) ====

			WebElement sizeDropdown = ms_newRemould.getSelectSize();
			Thread.sleep(1000);
			WebDriver_Utility.selectByText(sizeDropdown, "295/80R22.5");
			StepLogger_utility.stepAfter("Select Tyre Size");

// ==== Brand ====

			ms_newRemould.getEnter_brandName().clear();
			Thread.sleep(1000);
			ms_newRemould.getEnter_brandName().sendKeys(file_Utility.propertyFile("tyreBrand"));
			Thread.sleep(2000);
			StepLogger_utility.stepAfter("Enter Tyre Brand");
			ms_newRemould.getEnter_brandName().sendKeys(Keys.ENTER);

			// Submit / Save (IMPORTANT if multiple rows)
			// ms_newRemould.getSubmitButton().click();
			// driver.navigate().refresh();

// ==== Enter Production Month ====

			ms_newRemould.getEnter_productionMonth().clear();
			Thread.sleep(1000);
			ms_newRemould.getEnter_productionMonth().sendKeys(data.get("ProdNo"));
			StepLogger_utility.stepAfter("Enter Production Month");

// ==== CONDITIONAL CHECKBOX + EXTRA FIELD ENTRY

			String checkbox = data.get("CheckBox");

			if ("YES".equalsIgnoreCase(checkbox)) {

				if (!ms_newRemould.getClick_remouldCheckbox().isSelected()) {
					ms_newRemould.getClick_remouldCheckbox().click();
				}

				ms_newRemould.getEnter_rubberBrandName().clear();
				ms_newRemould.getEnter_rubberBrandName().sendKeys(data.get("RubberBrand"));
				Thread.sleep(1000);
				StepLogger_utility.stepAfter("Enter Rubber Number");
				ms_newRemould.getEnter_rubberBrandName().sendKeys(Keys.ENTER);

//				ms_newRemould.getSelectRubberType().clear();
//				ms_newRemould.getSelectRubberType().sendKeys(data.get("Rubber Type"));
				Thread.sleep(1000);
//				ms_newRemould.getSelectRubberType().sendKeys(Keys.ENTER);

				WebDriver_Utility.selectByText(ms_newRemould.getSelectRubberType(), data.get("Rubber Type"));

				ms_newRemould.getClickOnAdd_button().click();
				Thread.sleep(1000);
			}

//==== Enter Tyre Amount ====

			ms_newRemould.getEnter_Amount().clear();
			Thread.sleep(1000);
			StepLogger_utility.stepAfter("Enter Amount");
			ms_newRemould.getEnter_Amount().sendKeys(data.get("Amount"));

//==== Click on Add Button ====

			Thread.sleep(3000);
			ms_newRemould.getClickOnAdd_button().click();
			StepLogger_utility.stepAfter("Click on Add button");

			Thread.sleep(3000);
		}

		ms_newRemould.getSaveButton().click();
		StepLogger_utility.stepAfter("Click on Save button");
	}
}
