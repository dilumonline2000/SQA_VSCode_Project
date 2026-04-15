# Member 4 - TestNG with Java

This folder contains Java Selenium tests using TestNG and Maven for https://www.pixelssuite.com.

## Prerequisites

- Windows 10/11
- VS Code
- JDK 17+
- Maven 3.9+
- Google Chrome installed
- Internet connection

## Installation

1. Open terminal in this folder:
   - `cd member4_testng_java`
2. Verify tools:
   - `java -version`
   - `mvn -version`
3. Maven will auto-download dependencies on first run.

## How to Run

- Run all tests:
  - `mvn test`

## Expected Output

- Terminal logs from each test method.
- Default TestNG/Surefire reports in `target/surefire-reports/`.

## Notes

- Transliteration is intentionally not tested.
- WebDriverManager auto-manages ChromeDriver.
