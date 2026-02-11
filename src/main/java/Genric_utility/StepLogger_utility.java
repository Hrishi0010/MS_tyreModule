package Genric_utility;

import com.aventstack.extentreports.Status;
import tyreService_Base_Class.base_tyreServices;

public class StepLogger_utility {

	// Use BEFORE action (log only)
	public static void step(String message) {
		Listeners_utility.getTest().log(Status.INFO, message);
	}

	// Use AFTER action (log + screenshot)
	public static void stepAfter(String message) {

		String screenshotPath = Screenshot_utility.captureStep(base_tyreServices.listernerDriver, message);

		Listeners_utility.getTest().log(Status.INFO, message);
		Listeners_utility.getTest().addScreenCaptureFromPath(screenshotPath);
	}
}
