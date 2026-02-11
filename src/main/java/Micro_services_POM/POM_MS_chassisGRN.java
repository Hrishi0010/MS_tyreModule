package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_chassisGRN {

	public POM_MS_chassisGRN(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@class='btn btn-add btn-sm btn-info pull-right text-color ng-star-inserted']")
	private WebElement ms_addNew_chassisGRN_button;

	@FindBy(xpath = "//input[contains(@id,'typeahead-basic')]")
	private WebElement ms_vehicleNo;

	@FindBy(xpath = "(//input[contains(@id,'typeahead-basic')])[2]")
	private WebElement ms_chassisOffice;

	@FindBy(xpath = "(//input[contains(@id,'typeahead-basic')])[3]")
	private WebElement ms_chassisVendor;

	@FindBy(xpath = "(//input[contains(@id,'typeahead-basic')])[4]")
	private WebElement ms_chassisVendorOffice;

	@FindBy(xpath = "//input[contains(@id,'tyre_autofocus')]")
	private WebElement ms_chassisTyreNo;

	@FindBy(xpath = "//input[contains(@id,'KmRun')]")
	private WebElement ms_chassisOpeningKM;

	@FindBy(xpath = "//input[contains(@name,'productionMonth')]")
	private WebElement ms_chassis_productionMonth;

	@FindBy(xpath = "//input[contains(@name,'brandName')]")
	private WebElement ms_chassisBrand;

	@FindBy(xpath = "//input[contains(@name,'rubberBrandName')]")
	private WebElement ms_chassisRubberBrand;

	@FindBy(xpath = "//input[contains(@name,'rubberTypeId')]")
	private WebElement ms_chassisRubberType;

	@FindBy(xpath = "//input[contains(@name,'productAmount')]")
	private WebElement ms_chassisProductAmount;

	@FindBy(xpath = "//input[contains(@value,'Add')]")
	private WebElement ms_chassisAdd_button;

	@FindBy(xpath = "//input[contains(@value,'Save')]")
	private WebElement ms_chassisSave_buuton;

	public WebElement getMs_addNew_chassisGRN_button() {
		return ms_addNew_chassisGRN_button;
	}

	public WebElement getMs_vehicleNo() {
		return ms_vehicleNo;
	}

	public WebElement getMs_chassisOffice() {
		return ms_chassisOffice;
	}

	public WebElement getMs_chassisVendor() {
		return ms_chassisVendor;
	}

	public WebElement getMs_chassisVendorOffice() {
		return ms_chassisVendorOffice;
	}

	public WebElement getMs_chassisTyreNo() {
		return ms_chassisTyreNo;
	}

	public WebElement getMs_chassisOpeningKM() {
		return ms_chassisOpeningKM;
	}

	public WebElement getMs_chassis_productionMonth() {
		return ms_chassis_productionMonth;
	}

	public WebElement getMs_chassisBrand() {
		return ms_chassisBrand;
	}

	public WebElement getMs_chassisRubberBrand() {
		return ms_chassisRubberBrand;
	}

	public WebElement getMs_chassisRubberType() {
		return ms_chassisRubberType;
	}

	public WebElement getMs_chassisProductAmount() {
		return ms_chassisProductAmount;
	}

	public WebElement getMs_chassisAdd_button() {
		return ms_chassisAdd_button;
	}

	public WebElement getMs_chassisSave_buuton() {
		return ms_chassisSave_buuton;
	}

}
