package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_sendToClaim {

	public POM_MS_sendToClaim(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Send For Claim')]")
	private WebElement sendToClaim_Button;

	@FindBy(xpath = "//input[contains(@type,'search')]")
	private WebElement sendToClaim_office;

	@FindBy(xpath = "(//input[contains(@type,'search')])[2]")
	private WebElement sendToClaim_vendor;

	@FindBy(xpath = "(//input[contains(@name,'productName')])")
	private WebElement sendToClaim_tyreNo;

	@FindBy(xpath = "(//input[contains(@name,'brandName')])")
	private WebElement sendToClaim_brand;

	@FindBy(xpath = "(//input[contains(@name,'productionMonth')])")
	private WebElement sendToClaim_productionMonth;

	@FindBy(xpath = "(//select[contains(@name,'reasonvalue')])")
	private WebElement sendToClaim_selectReason;

	@FindBy(xpath = "(//button[contains(text(),'Add')])")
	private WebElement sendToClaim_addbutton;

	@FindBy(xpath = "(//input[contains(@type,'submit')])")
	private WebElement sendToClaim_saveButton;

	public WebElement getSendToClaim_Button() {
		return sendToClaim_Button;
	}

	public WebElement getSendToClaim_office() {
		return sendToClaim_office;
	}

	public WebElement getSendToClaim_vendor() {
		return sendToClaim_vendor;
	}

	public WebElement getSendToClaim_tyreNo() {
		return sendToClaim_tyreNo;
	}

	public WebElement getSendToClaim_brand() {
		return sendToClaim_brand;
	}

	public WebElement getSendToClaim_productionMonth() {
		return sendToClaim_productionMonth;
	}

	public WebElement getSendToClaim_selectReason() {
		return sendToClaim_selectReason;
	}

	public WebElement getSendToClaim_addbutton() {
		return sendToClaim_addbutton;
	}

	public WebElement getSendToClaim_saveButton() {
		return sendToClaim_saveButton;
	}

}
