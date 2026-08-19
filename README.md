Test Automation Framework (Selenium + TestNG + Rest-Assured)

Overview
- Lightweight starter framework for learning and extending.
- Selenium Java for web automation (Page Object Model used).
- TestNG for test orchestration.
- Rest-Assured for API tests.
- WebDriverManager for driver binaries.
- Test data separated under src/test/resources/testdata.

Key design choices and patterns used
- Page Object Model (POM) for UI pages (pages package).
- Singleton pattern for ConfigManager to centralize config access.
- Factory pattern for WebDriver creation (WebDriverFactory) using ThreadLocal to support parallel runs.
- BaseTest to handle setup/teardown and driver lifecycle.
- Separation of test data (JSON) from test code.
- Utilities package for common helpers.

How to run
- Ensure Java 11+ and Maven installed.
- From project root run:
  mvn test

Project layout
- src/main/java - framework code (config, drivers, pages, utils, api)
- src/test/java - tests
- src/test/resources/testdata - JSON test data
- src/main/resources - config.properties

Next steps
- Replace dummy locators and URLs with real application values.
- Add reporting, CI integration, and more utilities (screenshots, retry, listeners).

This workspace is a learning scaffold: comments in code explain where design patterns and OOP concepts are applied.
