package utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotHelper - captures and saves screenshots on test failure.
 * Screenshots are saved to test-output/screenshots/ with a timestamp.
 */
public class ScreenshotHelper {

    private static final Logger log = LogManager.getLogger(ScreenshotHelper.class);
    private static final String SCREENSHOT_DIR = "test-output/screenshots/";

    private ScreenshotHelper() {}

    /**
     * Captures a screenshot and saves it to test-output/screenshots/.
     *
     * @param driver   the active WebDriver instance
     * @param testName name of the failing test (used in the filename)
     * @return absolute file path of the saved screenshot, or null on failure
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (!ConfigReader.isScreenshotOnFailure()) {
            return null;
        }

        try {
            // Ensure directory exists
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Build timestamped filename
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + fileName;

            // Take and save screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File(filePath));

            log.info("Screenshot saved: {}", filePath);
            return new File(filePath).getAbsolutePath();

        } catch (IOException e) {
            log.error("Failed to capture screenshot for test '{}': {}", testName, e.getMessage());
            return null;
        }
    }
}
