package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverManager;
import utils.ScreenshotHelper;

/**
 * Hooks - Cucumber lifecycle hooks that run before/after each scenario.
 *
 * @Before  : launches a fresh browser before each scenario
 * @After   : captures screenshot on failure, then quits the driver
 * @AfterStep: logs step completion (useful for debugging flaky tests)
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        log.info("========================================");
        log.info("Starting scenario: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("========================================");

        // Initialise driver and navigate to base URL
        WebDriver driver = DriverManager.getDriver();
        driver.get(ConfigReader.getBaseUrl());
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        // Capture screenshot and embed in Cucumber report on failure
        if (scenario.isFailed()) {
            log.warn("Scenario FAILED: {}", scenario.getName());
            String screenshotPath = ScreenshotHelper.captureScreenshot(driver, scenario.getName());
            if (screenshotPath != null) {
                log.info("Screenshot saved: {}", screenshotPath);
            }
        }

        // Always quit the driver after each scenario
        DriverManager.quitDriver();
        log.info("Scenario completed: {} — Status: {}",
                scenario.getName(), scenario.isFailed() ? "FAILED" : "PASSED");
        log.info("========================================\n");
    }

    @AfterStep
    public void afterEachStep(Scenario scenario) {
        // Log step status — helps trace exactly which step caused a failure
        if (scenario.isFailed()) {
            log.warn("Step FAILED in scenario: {}", scenario.getName());
        }
    }
}
