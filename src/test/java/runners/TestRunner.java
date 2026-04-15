package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner - entry point for running all Cucumber BDD scenarios via TestNG.
 *
 * CucumberOptions explained:
 *   features    : path to .feature files
 *   glue        : packages containing step definitions and hooks
 *   tags        : filter which scenarios to run (override via Maven: -Dcucumber.filter.tags="@Smoke")
 *   plugin      : report formats — pretty console output + HTML Extent-style report
 *   monochrome  : cleaner console output (no colour escape codes)
 *   dryRun      : set to true to check step definitions exist without executing tests
 *
 * Run all tests       : mvn test
 * Run only @Smoke     : mvn test -Dcucumber.filter.tags="@Smoke"
 * Run only @Regression: mvn test -Dcucumber.filter.tags="@Regression"
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        tags = "not @Skip",
        plugin = {
                "pretty",
                "html:test-output/cucumber-report.html",
                "json:test-output/cucumber-report.json",
                "rerun:test-output/rerun.txt"
        },
        monochrome = true,
        dryRun = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Enables parallel scenario execution when parallel=true in testng.xml.
     * Each scenario runs in its own thread with its own WebDriver (ThreadLocal).
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
