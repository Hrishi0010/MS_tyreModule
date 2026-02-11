package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_againstClaimGRN {

	public POM_MS_againstClaimGRN(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Manage Claim Tyres')]")
	private WebElement againstClaim_manageClaimButton;

	@FindBy(xpath = "//input[@name='vendorName']")
	private WebElement againstClaim_vendorName;

	@FindBy(xpath = "//input[@name='vendorOfficeMasterName']")
	private WebElement againstClaim_vendorOfficeName;

	@FindBy(xpath = "//input[@name='challanNumber']")
	private WebElement againstClaim_challanNumber;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	private WebElement againstClaim_checkboxButton;

	@FindBy(xpath = "//i[@class='fa fa-pencil']")
	private WebElement againstClaim_editButton;

	@FindBy(xpath = "//input[@placeholder='Tyre No']")
	private WebElement againstClaim_tyreNO;

	@FindBy(xpath = "//input[@name='productBrandName']")
	private WebElement againstClaim_brand;

	@FindBy(xpath = "//input[@name='productionMonth']")
	private WebElement againstClaim_productionMonth;

	@FindBy(xpath = "//input[@name='additionalAmount']")
	private WebElement againstClaim_claimReceived;

	@FindBy(xpath = "//input[@name='isReject']")
	private WebElement againstClaim_reject;

	@FindBy(xpath = "//input[@name='productAmount']")
	private WebElement againstClaim_amount;

	public WebElement getAgainstClaim_manageClaimButton() {
		return againstClaim_manageClaimButton;
	}

	public WebElement getAgainstClaim_vendorName() {
		return againstClaim_vendorName;
	}

	public WebElement getAgainstClaim_vendorOfficeName() {
		return againstClaim_vendorOfficeName;
	}

	public WebElement getAgainstClaim_challanNumber() {
		return againstClaim_challanNumber;
	}

	public WebElement getAgainstClaim_checkboxButton() {
		return againstClaim_checkboxButton;
	}

	public WebElement getAgainstClaim_editButton() {
		return againstClaim_editButton;
	}

	public WebElement getAgainstClaim_tyreNO() {
		return againstClaim_tyreNO;
	}

	public WebElement getAgainstClaim_brand() {
		return againstClaim_brand;
	}

	public WebElement getAgainstClaim_productionMonth() {
		return againstClaim_productionMonth;
	}

	public WebElement getAgainstClaim_claimReceived() {
		return againstClaim_claimReceived;
	}

	public WebElement getAgainstClaim_reject() {
		return againstClaim_reject;
	}

	public WebElement getAgainstClaim_amount() {
		return againstClaim_amount;
	}

}
