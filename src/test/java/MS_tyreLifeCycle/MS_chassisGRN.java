package MS_tyreLifeCycle;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import tyreService_Base_Class.base_tyreServices;

public class MS_chassisGRN extends base_tyreServices {

	@Test
	public void chassisGRN() throws IOException, InterruptedException {

//Click on Chassis GRN		
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_tyreLifeCycle());
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMs_chassisGRN());
		MS_tyrelifeCycle.getMs_chassisGRN().click();

//click on add new button
		ms_chassisCRN.getMs_addNew_chassisGRN_button().click();

//enter vehicle number
		ms_chassisCRN.getMs_vehicleNo().sendKeys(file_Utility.propertyFile("vehicle_No"));
		Thread.sleep(1000);
		ms_chassisCRN.getMs_vehicleNo().sendKeys(Keys.ENTER);

//select office
		ms_chassisCRN.getMs_chassisOffice().sendKeys(file_Utility.propertyFile("chassisOffice"));
		Thread.sleep(1000);
		ms_chassisCRN.getMs_chassisOffice().sendKeys(Keys.ENTER);

//Select vendor
		ms_chassisCRN.getMs_chassisVendor().sendKeys(file_Utility.propertyFile("chassisVendor"));
		Thread.sleep(1000);
		ms_chassisCRN.getMs_chassisVendor().sendKeys(Keys.ENTER);

//Select vendor Office
		ms_chassisCRN.getMs_chassisVendorOffice().sendKeys(file_Utility.propertyFile("chassis_vendorOffice"));
		Thread.sleep(2000);
		ms_chassisCRN.getMs_chassisVendorOffice().sendKeys(Keys.ENTER);

//Data from excel
		String sheetname = "ChassisGRN";
		int lastRow = excelUtility.getLastRowNum(sheetname);

		for (int i = 1; i <= lastRow; i++) {
			Map<String, String> data = excelUtility.getRowDataByHeader(sheetname, i);

//==== ENTER TYRE NUMBER ====
			ms_chassisCRN.getMs_chassisTyreNo().clear();
			ms_chassisCRN.getMs_chassisTyreNo().sendKeys(data.get("TyreNo"));

//==== ENTER OPENING KM ====
			ms_chassisCRN.getMs_chassisOpeningKM().clear();
			ms_chassisCRN.getMs_chassisOpeningKM().sendKeys(data.get("OpeningKM"));

//==== CARD NUMBER ====
//		ms_chassisCRN

//==== ENTER PRODUCTION MONTH ====
			ms_chassisCRN.getMs_chassis_productionMonth().clear();
			ms_chassisCRN.getMs_chassis_productionMonth().sendKeys(data.get("ProdNo"));

//==== ENTER BRAND ====
			ms_chassisCRN.getMs_chassisBrand().clear();
			ms_chassisCRN.getMs_chassisBrand().sendKeys(data.get("Brand"));
			Thread.sleep(2000);
			ms_chassisCRN.getMs_chassisBrand().sendKeys(Keys.ENTER);

//==== ENTER RUBBER BRAND ====
//			ms_chassisCRN.getMs_chassisRubberBrand().sendKeys(data.get("RubberBrand"));
//			Thread.sleep(2000);
//			ms_chassisCRN.getMs_chassisRubberBrand().sendKeys(Keys.ENTER);

//==== ENTER RUBBER TYPE ====
//			ms_chassisCRN.getMs_chassisRubberType().sendKeys(data.get("RubberType"));
//			Thread.sleep(1000);
//			ms_chassisCRN.getMs_chassisRubberType().sendKeys(Keys.ENTER);

//==== ENTER AMOUNT ====//	
			ms_chassisCRN.getMs_chassisProductAmount().clear();
			ms_chassisCRN.getMs_chassisProductAmount().sendKeys(data.get("Amount"));
			Thread.sleep(1000);

//==== CLICK ON ADD BUTTON ====
			ms_chassisCRN.getMs_chassisAdd_button().click();

		}

	}

}
