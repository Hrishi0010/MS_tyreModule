package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_sendToRemould {

	public POM_MS_sendToRemould(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Send To Remould')]")
	private WebElement sendToRemouldButton;

	@FindBy(xpath = "(//input[contains(@role,'combobox')])[1]")
	private WebElement sendToRemould_office;

	@FindBy(xpath = "(//input[contains(@role,'combobox')])[2]")
	private WebElement sendToRemould_vendor;

	@FindBy(xpath = "//input[contains(@name,'productName')]")
	private WebElement sendToRemould_tyreNo;

	@FindBy(xpath = "//input[contains(@name,'brandName')]")
	private WebElement sendToRemould_brand;

	@FindBy(xpath = "//input[contains(@name,'productionMonth')]")
	private WebElement sendToRemould_productionMonth;

	@FindBy(xpath = "//select[contains(@name,'scrapReasonId')]")
	private WebElement sendToRemould_reasonForRemould;

	public WebElement getSendToRemouldButton() {
		return sendToRemouldButton;
	}

	public WebElement getSendToRemould_office() {
		return sendToRemould_office;
	}

	public WebElement getSendToRemould_vendor() {
		return sendToRemould_vendor;
	}

	public WebElement getSendToRemould_tyreNo() {
		return sendToRemould_tyreNo;
	}

	public WebElement getSendToRemould_brand() {
		return sendToRemould_brand;
	}

	public WebElement getSendToRemould_productionMonth() {
		return sendToRemould_productionMonth;
	}

	public WebElement getSendToRemould_reasonForRemould() {
		return sendToRemould_reasonForRemould;
	}

}
