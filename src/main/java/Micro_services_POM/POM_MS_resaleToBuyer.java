package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_resaleToBuyer {

	public POM_MS_resaleToBuyer(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//a[contains(text(),'Add New')])")
	private WebElement resaleToBuyer_addNewButton;

	@FindBy(xpath = "(//input[contains(@type,'search')])")
	private WebElement resaleToBuyer_office;

	@FindBy(xpath = "(//input[contains(@type,'search')])[2]")
	private WebElement resaleToBuyer_buyer;

	@FindBy(xpath = "(//input[contains(@name,'productName')])")
	private WebElement resaleToBuyer_tyreNo;

	@FindBy(xpath = "(//input[contains(@name,'brandName')])")
	private WebElement resaleToBuyer_brand;

	@FindBy(xpath = "(//input[contains(@name,'productionMonth')])")
	private WebElement resaleToBuyer_prodMonth;

	@FindBy(xpath = "(//input[contains(@name,'resaleAmount')])")
	private WebElement resaleToBuyer_resaleAmount;

	@FindBy(xpath = "(//button[contains(text(),'Add')])")
	private WebElement resaleToBuyer_addButton;

	@FindBy(xpath = "(//input[contains(@type,'submit')])")
	private WebElement resaleToBuyer_saveButton;

	public WebElement getResaleToBuyer_addNewButton() {
		return resaleToBuyer_addNewButton;
	}

	public WebElement getResaleToBuyer_office() {
		return resaleToBuyer_office;
	}

	public WebElement getResaleToBuyer_buyer() {
		return resaleToBuyer_buyer;
	}

	public WebElement getResaleToBuyer_tyreNo() {
		return resaleToBuyer_tyreNo;
	}

	public WebElement getResaleToBuyer_brand() {
		return resaleToBuyer_brand;
	}

	public WebElement getResaleToBuyer_prodMonth() {
		return resaleToBuyer_prodMonth;
	}

	public WebElement getResaleToBuyer_resaleAmount() {
		return resaleToBuyer_resaleAmount;
	}

	public WebElement getResaleToBuyer_addButton() {
		return resaleToBuyer_addButton;
	}

	public WebElement getResaleToBuyer_saveButton() {
		return resaleToBuyer_saveButton;
	}

}
