# SLIIT IT4100 - SQA Group Assignment (PixelsSuite)

System under test: https://www.pixelssuite.com/

This workspace is organized so each member can run their automation independently in VS Code on Windows.

## Project Structure

- `member1_playwright/` - Member 1 automation (Playwright + JavaScript)
- `member2_selenium_python/` - Member 2 automation (Selenium + Python)
- `member3_cypress/` - Member 3 automation (Cypress)
- `member4_testng_java/` - Member 4 automation (TestNG + Java)
- `docs/` - manual testing and reporting notes
- `screenshots/` - evidence screenshots for final report

## Member Tool Mapping

1. Member 1 - Playwright (JavaScript)
2. Member 2 - Selenium with Python
3. Member 3 - Cypress
4. Member 4 - TestNG with Java

## Run from VS Code Terminal (Windows)

Open this root folder in VS Code, then run each member setup in a separate terminal.

### Member 1 - Playwright

1. `cd member1_playwright`
2. `npm install`
3. `npx playwright install`
4. `npm test`
5. Optional report: `npm run report`

### Member 2 - Selenium + Python

1. `cd member2_selenium_python`
2. `python -m venv .venv`
3. `.venv\\Scripts\\activate`
4. `pip install -r requirements.txt`
5. `pytest`

### Member 3 - Cypress

1. `cd member3_cypress`
2. `npm install`
3. `npm test`
4. Optional GUI mode: `npm run open`

### Member 4 - TestNG + Java

1. `cd member4_testng_java`
2. `mvn test`

## What to Screenshot for Report

1. Homepage loaded in each tool execution.
2. Navigation to major tool pages (Resize, Crop, Compress, Convert).
3. File upload test step and pass output.
4. Test pass summary for each member.
5. Tool-specific reports:
   - Playwright HTML report (`member1_playwright/playwright-report/`)
   - Cypress videos/screenshots (`member3_cypress/cypress/videos/`, `member3_cypress/cypress/screenshots/`)
   - Selenium pytest console output (`member2_selenium_python` terminal)
   - TestNG Surefire report (`member4_testng_java/target/surefire-reports/`)

## Constraints Applied

- Transliteration feature is excluded from both manual and automated tests.
- Tests focus on stable selectors and beginner-friendly logic.
- Each member folder is runnable independently.

## Additional Notes

See `docs/` for:
- manual test cases and summary
- automation summary
- likely defects list
- tool comparison
- viva demonstration points
