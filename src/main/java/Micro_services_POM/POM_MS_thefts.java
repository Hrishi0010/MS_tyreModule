package Micro_services_POM;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_thefts {

	public POM_MS_thefts(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Add New')]")
	private WebElement theft_addNewButton;

	@FindBy(xpath = "(//input[contains(@type,'search')])[2]")
	private WebElement theft_driver;

	@FindBy(xpath = "(//input[contains(@name,'productName')])")
	private WebElement theft_tyreNo;

	@FindBy(xpath = "(//input[contains(@name,'brandName')])")
	private WebElement theft_brand;

	@FindBy(xpath = "(//input[contains(@name,'productionMonth')])")
	private WebElement theft_productionMonth;

	@FindBy(xpath = "(//input[contains(@name,'theftamount')])")
	private WebElement theft_amount;

	@FindBy(xpath = "(//input[contains(@type,'submit')])")
	private WebElement theft_saveButton;

	@FindBy(xpath = "(//button[contains(text(),'Add')])")
	private WebElement theft_addButton;

	public WebElement getTheft_addNewButton() {
		return theft_addNewButton;
	}

	public WebElement getTheft_driver() {
		return theft_driver;
	}

	public WebElement getTheft_tyreNo() {
		return theft_tyreNo;
	}

	public WebElement getTheft_brand() {
		return theft_brand;
	}

	public WebElement getTheft_productionMonth() {
		return theft_productionMonth;
	}

	public WebElement getTheft_amount() {
		return theft_amount;
	}

	public WebElement getTheft_saveButton() {
		return theft_saveButton;
	}

	public WebElement getTheft_addButton() {
		return theft_addButton;
	}

}
