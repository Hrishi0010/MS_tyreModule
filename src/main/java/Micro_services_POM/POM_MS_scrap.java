package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_scrap {

	public POM_MS_scrap(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Add New')]")
	private WebElement scrap_addNewButton;

	@FindBy(xpath = "(//input[contains(@type,'search')])")
	private WebElement scrap_office;

	@FindBy(xpath = "(//input[contains(@type,'search')])[2]")
	private WebElement scrap_buyer;

	@FindBy(xpath = "(//input[contains(@name,'productTyreName')])")
	private WebElement scrap_tyreNo;

	@FindBy(xpath = "(//input[contains(@name,'brandName')])")
	private WebElement scrap_Brand;

	@FindBy(xpath = "(//input[contains(@name,'productionMonth')])")
	private WebElement scrap_productionMonth;

	@FindBy(xpath = "(//select[contains(@name,'scrapCategoryId')])")
	private WebElement scrap_category;

	@FindBy(xpath = "(//input[contains(@name,'resaleAmount')])")
	private WebElement scrap_amount;

	@FindBy(xpath = "(//select[contains(@name,'scrapReasonId')])")
	private WebElement scrap_selectReason;

	@FindBy(xpath = "(//input[contains(@name,'scrapNsd')])")
	private WebElement scrap_averageNSD;

	public WebElement getScrap_addNewButton() {
		return scrap_addNewButton;
	}

	public WebElement getScrap_office() {
		return scrap_office;
	}

	public WebElement getScrap_buyer() {
		return scrap_buyer;
	}

	public WebElement getScrap_tyreNo() {
		return scrap_tyreNo;
	}

	public WebElement getScrap_Brand() {
		return scrap_Brand;
	}

	public WebElement getScrap_productionMonth() {
		return scrap_productionMonth;
	}

	public WebElement getScrap_category() {
		return scrap_category;
	}

	public WebElement getScrap_amount() {
		return scrap_amount;
	}

	public WebElement getScrap_selectReason() {
		return scrap_selectReason;
	}

	public WebElement getScrap_averageNSD() {
		return scrap_averageNSD;
	}

}
