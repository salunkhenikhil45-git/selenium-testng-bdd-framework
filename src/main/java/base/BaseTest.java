package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.DriverManager;
import utils.ScreenshotHelper;

/**
 * BaseTest - parent class for all TestNG test classes.
 *
 * Responsibilities:
 *   - @BeforeMethod : launches browser and navigates to base URL
 *   - @AfterMethod  : captures screenshot on failure, then quits driver
 *
 * All test classes extend this to get a fresh browser per test method.
 */
public class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverManager.getDriver();
        String baseUrl = ConfigReader.getBaseUrl();
        driver.get(baseUrl);
        log.info("Browser launched. Navigated to: {}", baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Capture screenshot if test failed
        if (result.getStatus() == ITestResult.FAILURE) {
            log.warn("Test FAILED: {}. Capturing screenshot...", result.getName());
            ScreenshotHelper.captureScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
        log.info("Driver quit after test: {}", result.getName());
    }
}
