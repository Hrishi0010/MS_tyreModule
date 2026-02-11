package MS_tyreLifeCycle;

import java.io.IOException;

import Genric_utility.StepLogger_utility;
import tyreService_Base_Class.base_tyreServices;

public class MS_issueReceiveGRN extends base_tyreServices {

	public void issueRecieve() throws IOException {

// Click on Issue Receive
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_tyreLifeCycle());
		webdriverUtility.mouse_Hover(driver, MS_tyrelifeCycle.getMS_issueRecive());
		MS_tyrelifeCycle.getMS_issueRecive().click();

// Click on add new button
		ms_issueReceive.getIssueRecive_addNewButton().click();

// Enter Vehicle Number
		ms_issueReceive.getIssueRecive_vehicleNo().sendKeys(file_Utility.propertyFile("vehicle No"));

// Enter vehicle Meter reading
		ms_issueReceive.getIssueRecive_meterReading().sendKeys(file_Utility.propertyFile("Meter Reading"));

		/* ======== Code For Receiving ====== */

// Enter Tyre Number
		ms_issueReceive.getReceiving_tyreNo().sendKeys(file_Utility.propertyFile("Tyre NUmber"));

		/* ======== STEPNEY (Conditional) ====== */

		String useStepney = file_Utility.propertyFile("useStepney");

		if ("YES".equalsIgnoreCase(useStepney)) {

			StepLogger_utility.step("Selecting Stepney checkbox");

			ms_issueReceive.getReceiving_stepneyCheckbox().click();

		} else {

			StepLogger_utility.step("Skipping Stepney selection");
		}

		/* ========= Code For Issue ======== */

//Enter Tyre Number
		ms_issueReceive.getIssue_tyreNo().sendKeys(file_Utility.propertyFile("Tyre Number"));

//
//		/* ======== STEPNEY (Conditional) ====== */
//
//		String useStepney = file_Utility.propertyFile("useStepney");
//
//		if ("YES".equalsIgnoreCase(useStepney)) {
//
//			StepLogger_utility.step("Selecting Stepney checkbox");
//
//			ms_issueReceive.getReceiving_stepneyCheckbox().click();
//
//		} else {
//
//			StepLogger_utility.step("Skipping Stepney selection");
//		}

//Click On Save Button		
		ms_issueReceive.getIssueRecive_saveButton().click();
	}
}
