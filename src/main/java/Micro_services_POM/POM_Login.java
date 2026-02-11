package Micro_services_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_Login {
	
//		public WebDriver driver;

	public POM_Login(WebDriver driver) {
			PageFactory.initElements(driver, this);
//			this.driver=driver;

		}

	@FindBy(xpath = "//input[@id='userName']")
	private WebElement username;

	@FindBy(xpath = "//input[@id='password']")
	private WebElement password;

	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginButton;

	@FindBy(xpath = "(//button[contains(text(),'Go to  service')])[3]")
	private WebElement Tyre_GoToService_button;

	@FindBy(xpath = "//button[contains(text(),'Submit')]")
	private WebElement subscriberSubmit_button;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public WebElement getTyre_GoToService_button() {
		return Tyre_GoToService_button;
	}

	public WebElement getSubscriberSubmit_button() {
		return subscriberSubmit_button;
	}

	
	



}
