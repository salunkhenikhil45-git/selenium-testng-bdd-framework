package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - loads and exposes values from config.properties.
 * Singleton pattern ensures the file is read only once per run.
 */
public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static final String CONFIG_PATH = "src/main/java/config/config.properties";

    // Private constructor - use getInstance()
    private ConfigReader() {}

    /**
     * Returns the singleton Properties instance, loading the file on first call.
     */
    public static Properties getInstance() {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
                properties.load(fis);
                log.info("Config loaded from: {}", CONFIG_PATH);
            } catch (IOException e) {
                log.error("Failed to load config.properties: {}", e.getMessage());
                throw new RuntimeException("Could not load config.properties", e);
            }
        }
        return properties;
    }

    // ── Convenience getters ───────────────────────────────────────────────────

    public static String getBaseUrl() {
        return getInstance().getProperty("base.url");
    }

    public static String getBrowser() {
        return getInstance().getProperty("browser", "chrome");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getInstance().getProperty("headless", "false"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getInstance().getProperty("implicit.wait", "10"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(getInstance().getProperty("explicit.wait", "15"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getInstance().getProperty("page.load.timeout", "30"));
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getInstance().getProperty("screenshot.on.failure", "true"));
    }

    public static String getReportPath() {
        return getInstance().getProperty("report.path", "test-output/ExtentReport.html");
    }

    public static String getStandardUser() {
        return getInstance().getProperty("standard.user");
    }

    public static String getLockedUser() {
        return getInstance().getProperty("locked.user");
    }

    public static String getPassword() {
        return getInstance().getProperty("password");
    }
}
