package MS_tyreLifeCycle;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.WebElement;

import tyreService_Base_Class.base_tyreServices;

public class MS_remouldTyreGRN extends base_tyreServices {
	
	public void remoulfTyreGRN() throws IOException {
		
//Click on remould Tyre GRN
		webdriverUtility.mouse_Hover(driver,MS_tyrelifeCycle.getMS_tyreLifeCycle());
		webdriverUtility.mouse_Hover(driver,MS_tyrelifeCycle.getMS_remouldTyreGRN());
		MS_tyrelifeCycle.getMS_remouldTyreGRN().click();
		
//Select Office
		ms_remouldTyreGRN.getRemouldGRN_Office().sendKeys(file_Utility.propertyFile("Remould Tyre GRN Office"));

//Enter Vendor Name		
		ms_remouldTyreGRN.getRemould_vendor().sendKeys(file_Utility.propertyFile("Vedor Office"));
		
//Enter Challan Number
		ms_remouldTyreGRN.getRemould_challanNO().sendKeys(file_Utility.propertyFile("Challan Number"));
		
//Click On CheckBox
		ms_remouldTyreGRN.getRemould_checkbox().click();
		
//Click On Action Edit Button
		ms_remouldTyreGRN.getRemould_editButton().click();
	
		/* ====== EXCEL DATA =====*/	
		
		String sheetName = "";
		int lastRow = excelUtility.getLastRowNum(sheetName);
		
		for (int i = 0; i<=lastRow; i++) {
			
			Map<String,String> data = excelUtility.getRowDataByHeader(sheetName, i);
			
//Select Rubber Brand
			String expectedBrand = data.get("RubberBrand");
			
			WebElement brandfield =explicit_Wait.waitUntilClickable(driver, ms_remouldTyreGRN.getRemould_rubberBrand());
			
			
		}
		

		
		
	}

}
