# Selenium TestNG BDD Automation Framework

A scalable, maintainable UI test automation framework built with **Java**, **Selenium WebDriver 4**, **TestNG**, and **BDD Cucumber**. Demonstrates real-world patterns used in enterprise QA projects — including Page Object Model, ThreadLocal parallel execution, explicit waits, and CI/CD-ready configuration.

> **Test site:** [SauceDemo](https://www.saucedemo.com) — a free, publicly accessible e-commerce demo application.

---

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 11 | Core language |
| Selenium WebDriver | 4.18.1 | Browser automation |
| TestNG | 7.9.0 | Test execution & assertions |
| Cucumber (BDD) | 7.15.0 | Gherkin-based test scenarios |
| WebDriverManager | 5.7.0 | Auto browser driver management |
| Maven | 3.x | Build & dependency management |
| Log4j2 | 2.22.1 | Logging |
| ExtentReports | 5.1.1 | HTML test reports |

---

## Project Structure

```
selenium-testng-bdd-framework/
│
├── src/
│   ├── main/java/
│   │   ├── base/
│   │   │   ├── BasePage.java          # Parent for all Page Objects (POM base)
│   │   │   └── BaseTest.java          # TestNG setup/teardown, screenshot on failure
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutPage.java
│   │   │   ├── CheckoutOverviewPage.java
│   │   │   └── OrderConfirmationPage.java
│   │   ├── utils/
│   │   │   ├── ConfigReader.java      # Reads config.properties (singleton)
│   │   │   ├── DriverManager.java     # ThreadLocal WebDriver factory
│   │   │   ├── WaitHelper.java        # Explicit wait utilities
│   │   │   └── ScreenshotHelper.java  # Auto-screenshot on failure
│   │   └── config/
│   │       ├── config.properties      # Browser, URL, timeouts, credentials
│   │       └── log4j2.xml             # Logging configuration
│   │
│   └── test/
│       ├── java/
│       │   ├── stepDefinitions/
│       │   │   ├── LoginSteps.java    # Gherkin step implementations
│       │   │   ├── CheckoutSteps.java
│       │   │   └── Hooks.java         # Cucumber Before/After hooks
│       │   └── runners/
│       │       └── TestRunner.java    # Cucumber + TestNG entry point
│       └── resources/features/
│           ├── Login.feature          # Login scenarios in Gherkin
│           └── Checkout.feature       # End-to-end checkout scenarios
│
├── test-output/                       # Reports, screenshots, logs (git-ignored)
├── testng.xml                         # TestNG suite configuration
├── pom.xml                            # Maven dependencies
└── .gitignore
```

---

## Design Patterns & Key Decisions

### Page Object Model (POM)
Every screen has its own class under `pages/`. Locators and actions live in the page class — test logic never touches Selenium directly. This means if a locator changes, you update it in one place only.

### ThreadLocal WebDriver
`DriverManager` uses `ThreadLocal<WebDriver>` so each test thread gets its own isolated browser instance. This is what makes parallel execution safe — no shared state between threads.

### Explicit Waits over Thread.sleep()
`WaitHelper` wraps `WebDriverWait` with condition-based waits (`visibilityOf`, `elementToBeClickable`, `urlContains`). `Thread.sleep()` is never used — it makes tests slow and fragile.

### Separation of Concerns
- **Feature files** → what to test (business language, written by anyone)
- **Step Definitions** → how to test (calls Page Object methods)
- **Page Objects** → where to interact (all Selenium code lives here)
- **Hooks** → when to set up / tear down (browser lifecycle)

---

## How to Run

### Prerequisites
- Java 11+
- Maven 3.6+
- Chrome installed (or change `browser=firefox` in `config.properties`)

### Clone the repo
```bash
git clone https://github.com/nikhilsalunkhe/selenium-testng-bdd-framework.git
cd selenium-testng-bdd-framework
```

### Run all tests
```bash
mvn test
```

### Run only Smoke tests
```bash
mvn test -Dcucumber.filter.tags="@Smoke"
```

### Run only Regression tests
```bash
mvn test -Dcucumber.filter.tags="@Regression"
```

### Run in headless mode
Set `headless=true` in `src/main/java/config/config.properties`, then:
```bash
mvn test
```

---

## Test Scenarios Covered

### Login Feature
| Scenario | Tags |
|---|---|
| Successful login with valid credentials | @Smoke @Regression |
| Login fails with invalid password | @Regression |
| Login fails with locked-out user | @Regression |
| Login fails when username is empty | @Regression |

### Checkout Feature (End-to-End)
| Scenario | Tags |
|---|---|
| Add a product to the cart | @Smoke @Regression |
| Complete full checkout successfully | @Smoke @Regression |
| Add multiple products and verify cart count | @Regression |
| Checkout fails when shipping details missing | @Regression |

---

## Test Reports

After running, open the HTML report:
```
test-output/cucumber-report.html
```

Screenshots of failed tests are saved to:
```
test-output/screenshots/
```

Logs are saved to:
```
test-output/logs/automation.log
```

---

## CI/CD Integration

This framework is Jenkins-ready. Add a `Jenkinsfile` or configure a Freestyle job with:

```bash
mvn clean test
```

The `test-output/cucumber-report.json` file can be consumed by the **Cucumber Reports Jenkins plugin** to display trend graphs and scenario breakdowns directly in the Jenkins build dashboard.

---

## Author

**Nikhil Pradip Salunkhe** — Software Test Engineer  
[LinkedIn](https://linkedin.com/in/your-profile) | [GitHub](https://github.com/nikhilsalunkhe)
