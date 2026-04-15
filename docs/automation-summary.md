# Automation Testing Summary

## Objective

Automate simple, stable smoke/regression checks for major PixelsSuite tools excluding Transliteration.

## Member Automation Coverage

1. Member 1 - Playwright (JavaScript)
   - Home page title and major tools visibility
   - Resize tool navigation check
   - Crop/Compress/Convert navigation checks
   - File upload input behavior on Resize
2. Member 2 - Selenium with Python
   - Home page title and tool visibility
   - Resize navigation and URL assertion
   - Crop + Compress navigation checks
   - File upload input behavior on Resize
3. Member 3 - Cypress
   - Home page title and tool visibility
   - Resize navigation check
   - Crop + Compress navigation checks
   - File upload input behavior on Resize
4. Member 4 - TestNG with Java
   - Home page title and tool visibility
   - Resize navigation check
   - Crop + Compress navigation checks
   - File upload input behavior on Resize

## Reporting Support Included

- Playwright HTML report (`playwright-report/`)
- Cypress videos and failure screenshots (`cypress/videos/`, `cypress/screenshots/`)
- Selenium simple console logging through pytest output
- TestNG default reports in Maven Surefire output (`target/surefire-reports/`)

## Stability Decisions

- Used text-based/role-based selectors and URL assertions.
- Kept tests small for easy viva explanation.
- Avoided complex custom frameworks.
