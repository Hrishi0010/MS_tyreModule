package Genric_utility;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;

public class UIWaitUtility {

	private static WebDriverWait getWait(WebDriver driver, long timeoutSeconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	}

//Visibility / Click able ----

	public static WebElement waitForVisible(WebDriver driver, By locator, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement waitForVisible(WebDriver driver, WebElement element, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.visibilityOf(element));
	}

	public static WebElement waitForClickable(WebDriver driver, By locator, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static WebElement waitForClickable(WebDriver driver, WebElement element, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.elementToBeClickable(element));
	}

//Title / URL ----

	public static boolean waitForTitleContains(WebDriver driver, String partialTitle, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.titleContains(partialTitle));
	}

	public static boolean waitForUrlContains(WebDriver driver, String part, long timeoutSeconds) {
		return getWait(driver, timeoutSeconds).until(ExpectedConditions.urlContains(part));
	}

	public WebElement waitUntilClickable(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	/* ================= LOADER / SPINNER ================= */

	public void waitForLoaderToDisappear(WebDriver driver, By loaderLocator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(loaderLocator));
		} catch (TimeoutException e) {
			System.out.println("Loader still visible after timeout");
		}
	}

	/* ================= AJAX COMPLETE ================= */

	public void waitForAjaxComplete(WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(d -> {
			JavascriptExecutor js = (JavascriptExecutor) d;

			try {
				return (Boolean) js.executeScript("return window.jQuery != undefined && jQuery.active == 0");
			} catch (Exception e) {
				return true; // jQuery not present
			}
		});
	}

	/* ================= PAGE LOAD COMPLETE ================= */

	public void waitForPageLoad(WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(d -> {
			JavascriptExecutor js = (JavascriptExecutor) d;
			return js.executeScript("return document.readyState").equals("complete");
		});
	}

	/* ================= RETRY ON STALE ================= */

	public WebElement retryingFindClick(WebDriver driver, WebElement element, int retryCount) {

		int attempts = 0;

		while (attempts < retryCount) {

			try {
				waitUntilClickable(driver, element);
				element.click();
				return element;

			} catch (StaleElementReferenceException e) {
				attempts++;
				System.out.println("Retrying stale element... " + attempts);
			}
		}

		throw new RuntimeException("Element is stale after retries");
	}

}
