package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_MS_tyreSupportMaster {

	public POM_MS_tyreSupportMaster(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//span[contains(text(), 'Tyre Support')])[2]")
	private WebElement tyreSupportMaster;

	// manufacturer button
	@FindBy(xpath = "(//span[contains(text(), 'Manufacturer' )])[2]")
	private WebElement manufacturer;

//	Tyre Brands button
	@FindBy(xpath = "(//span[contains(text(), ' Tyre Brands ' )])[2]")
	private WebElement tyreBrands;

	public WebElement getTyreSupportMaster() {
		return tyreSupportMaster;
	}

	public WebElement getManufacturer() {
		return manufacturer;
	}

	public WebElement getTyreBrands() {
		return tyreBrands;
	}

}
