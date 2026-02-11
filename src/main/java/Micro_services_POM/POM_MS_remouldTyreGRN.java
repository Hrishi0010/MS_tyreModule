package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_remouldTyreGRN {

	public POM_MS_remouldTyreGRN(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Add New')]")
	private WebElement remouldGRN_addButton;

	@FindBy(xpath = "//input[@id='typeahead-basic']")
	private WebElement remouldGRN_Office;

	@FindBy(xpath = "(//input[@id='typeahead-basic'])[2]")
	private WebElement remould_vendor;

	@FindBy(xpath = "(//input[@id='typeahead-basic'])[3]")
	private WebElement remould_vendorOffice;

	@FindBy(xpath = "//input[@name='challanNumber']")
	private WebElement remould_challanNO;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	private WebElement remould_checkbox;

	@FindBy(xpath = "(//i[@class='fa fa-pencil'])")
	private WebElement remould_editButton;

	@FindBy(xpath = "(//input[@name='productRubberBrandName'])")
	private WebElement remould_rubberBrand;

	@FindBy(xpath = "(//select[@id='rubber'])")
	private WebElement remould_rubberType;

	@FindBy(xpath = "(//input[@name='isReject'])")
	private WebElement remoudl_isReject_checkbox;

	@FindBy(xpath = "(//input[@name='productAmount'])")
	private WebElement remould_amount;

	public WebElement getRemouldGRN_addButton() {
		return remouldGRN_addButton;
	}

	public WebElement getRemouldGRN_Office() {
		return remouldGRN_Office;
	}

	public WebElement getRemould_vendor() {
		return remould_vendor;
	}

	public WebElement getRemould_vendorOffice() {
		return remould_vendorOffice;
	}

	public WebElement getRemould_challanNO() {
		return remould_challanNO;
	}

	public WebElement getRemould_checkbox() {
		return remould_checkbox;
	}

	public WebElement getRemould_editButton() {
		return remould_editButton;
	}

	public WebElement getRemould_rubberBrand() {
		return remould_rubberBrand;
	}

	public WebElement getRemould_rubberType() {
		return remould_rubberType;
	}

	public WebElement getRemoudl_isReject_checkbox() {
		return remoudl_isReject_checkbox;
	}

	public WebElement getRemould_amount() {
		return remould_amount;
	}

}
