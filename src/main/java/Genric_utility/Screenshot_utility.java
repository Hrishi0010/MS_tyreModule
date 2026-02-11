package Genric_utility;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

public class Screenshot_utility {

	private static final int DELETE_OLDER_THAN_DAYS = 7;

	private static String today() {
		return LocalDate.now().toString(); // yyyy-MM-dd
	}

	private static String timestamp() {
		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
	}

	private static String suiteName() {
		try {
			return Reporter.getCurrentTestResult().getTestContext().getSuite().getName().replace(" ", "_");
		} catch (Exception e) {
			return "Default_Suite";
		}
	}

	private static String basePath(String type) {
		String path = "./screenshots/" + today() + "/" + suiteName() + "/" + type + "/";
		File dir = new File(path);
		if (!dir.exists())
			dir.mkdirs();
		return path;
	}

	static {
		cleanupOldScreenshots();
	}

	private static void cleanupOldScreenshots() {
		File base = new File("./screenshots/");
		if (!base.exists())
			return;

		long cutoff = System.currentTimeMillis() - (DELETE_OLDER_THAN_DAYS * 24L * 60L * 60L * 1000L);

		for (File f : base.listFiles()) {
			if (f.isDirectory() && f.lastModified() < cutoff) {
				deleteRecursively(f);
			}
		}
	}

	private static void deleteRecursively(File file) {
		if (file.isDirectory()) {
			for (File f : file.listFiles())
				deleteRecursively(f);
		}
		file.delete();
	}

	public static String captureStep(WebDriver driver, String name) {
		String path = basePath("steps") + name.replace(" ", "_") + "_" + timestamp() + ".png";
		take(driver, path);
		return path;
	}

	public static String captureFailure(WebDriver driver, String name) {
		String path = basePath("failed") + name.replace(" ", "_") + "_" + timestamp() + ".png";
		take(driver, path);
		return path;
	}

	public static String captureSuccess(WebDriver driver, String name) {
		String path = basePath("passed") + name.replace(" ", "_") + "_" + timestamp() + ".png";
		take(driver, path);
		return path;
	}

	private static void take(WebDriver driver, String path) {
		try {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src, new File(path));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
