package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_tyreLifeCycle {

	public POM_tyreLifeCycle(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

//Tyre Life Cycle Arrow	
	@FindBy(xpath = "(//span[contains(text(),' Tyre Life Cycle ')])[3]")
	private WebElement MS_tyreLifeCycle;

	// Product Log Button
	@FindBy(xpath = "(//a[normalize-space()='Product Log'])[2]")
	private WebElement MS_productLog;

	@FindBy(xpath = "/html/body/app-root/app-master/div/div[1]/app-dynamicmenu/div[2]/ul/li[4]/div/div[2]/ul[1]/li[6]/a")
	private WebElement MS_newRemould;

	@FindBy(xpath = "/html/body/app-root/app-master/div/div[1]/app-dynamicmenu/div[2]/ul/li[4]/div/div[2]/ul[1]/li[7]/a")
	private WebElement Ms_chassisGRN;

	@FindBy(xpath = " (//span[contains(text(),'Issue / Receive Tyre')])[2]")
	private WebElement MS_issueRecive;

	@FindBy(xpath = " (//span[contains(text(),' Remould Tyre GRN ')])[2]")
	private WebElement MS_remouldTyreGRN;

	@FindBy(xpath = " (//span[contains(text(),'Against Claim GRN')])[2]")
	private WebElement MS_agaisntClaimGRN;

	@FindBy(xpath = " (//span[contains(text(),' Send to Remould')])[2]")
	private WebElement MS_sendToRemould;

	@FindBy(xpath = " (//span[contains(text(),'Send to Claim')])[2]")
	private WebElement MS_sendToClaim;

	@FindBy(xpath = " (//span[contains(text(),' Resale to Buyer')])[2]")
	private WebElement MS_resaleToBuyer;

	@FindBy(xpath = " (//span[contains(text(),' Theft')])[2]")
	private WebElement MS_theft;

	@FindBy(xpath = " (//span[contains(text(),' Scrap')])[3]")
	private WebElement MS_scrap;

	public WebElement getMS_tyreLifeCycle() {
		return MS_tyreLifeCycle;
	}

	public WebElement getMS_productLog() {
		return MS_productLog;
	}

	public WebElement getMS_newRemould() {
		return MS_newRemould;
	}

	public WebElement getMs_chassisGRN() {
		return Ms_chassisGRN;
	}

	public WebElement getMS_issueRecive() {
		return MS_issueRecive;
	}

	public WebElement getMS_remouldTyreGRN() {
		return MS_remouldTyreGRN;
	}

	public WebElement getMS_agaisntClaimGRN() {
		return MS_agaisntClaimGRN;
	}

	public WebElement getMS_sendToRemould() {
		return MS_sendToRemould;
	}

	public WebElement getMS_sendToClaim() {
		return MS_sendToClaim;
	}

	public WebElement getMS_resaleToBuyer() {
		return MS_resaleToBuyer;
	}

	public WebElement getMS_theft() {
		return MS_theft;
	}

	public WebElement getMS_scrap() {
		return MS_scrap;
	}

}
