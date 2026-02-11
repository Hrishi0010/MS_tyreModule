package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_issueRecieve {

	public POM_MS_issueRecieve(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Add New')]")
	private WebElement issueRecive_addNewButton;

	@FindBy(xpath = "(//input[contains(@type,'search')])")
	private WebElement issueRecive_vehicleNo;

	@FindBy(xpath = "(//input[contains(@name,'VehicleReading')])")
	private WebElement issueRecive_meterReading;

	@FindBy(xpath = "(//input[contains(@type,'search')])[3]")
	private WebElement Receiving_tyreNo;

	@FindBy(xpath = "(//input[contains(@type,'search')])[4]")
	private WebElement issue_tyreNo;

	@FindBy(xpath = "(//input[contains(@name,'isStepney')])")
	private WebElement receiving_stepneyCheckbox;

	@FindBy(xpath = "(//input[contains(@name,'remould')])")
	private WebElement issue_stepneyCheckbox;

	@FindBy(xpath = "(//select[contains(@name,'WheelPositionId')])")
	private WebElement issue_selectWheelPosition;

	@FindBy(xpath = "(//input[contains(@type,'submit')])")
	private WebElement issueRecive_saveButton;

	public WebElement getIssueRecive_addNewButton() {
		return issueRecive_addNewButton;
	}

	public WebElement getIssueRecive_vehicleNo() {
		return issueRecive_vehicleNo;
	}

	public WebElement getIssueRecive_meterReading() {
		return issueRecive_meterReading;
	}

	public WebElement getReceiving_tyreNo() {
		return Receiving_tyreNo;
	}

	public WebElement getIssue_tyreNo() {
		return issue_tyreNo;
	}

	public WebElement getReceiving_stepneyCheckbox() {
		return receiving_stepneyCheckbox;
	}

	public WebElement getIssue_stepneyCheckbox() {
		return issue_stepneyCheckbox;
	}

	public WebElement getIssue_selectWheelPosition() {
		return issue_selectWheelPosition;
	}

	public WebElement getIssueRecive_saveButton() {
		return issueRecive_saveButton;
	}

}
