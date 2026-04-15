# Member 1 - Playwright (JavaScript)

This folder contains beginner-friendly Playwright tests for https://www.pixelssuite.com.

## Prerequisites

- Windows 10/11
- VS Code
- Node.js 18+
- Internet connection

## Installation

1. Open a terminal in this folder:
   - `cd member1_playwright`
2. Install dependencies:
   - `npm install`
3. Install Playwright browsers:
   - `npx playwright install`

## How to Run

- Run all tests (headless):
  - `npm test`
- Run with visible browser:
  - `npm run test:headed`
- Open HTML report after a run:
  - `npm run report`

## Expected Output

- Terminal shows `4 passed` when all tests pass.
- HTML report is generated in `playwright-report/`.
- Failure artifacts are stored in Playwright output folders (screenshots/videos/traces on failure).

## Notes

- Tests avoid the Transliteration feature as requested.
- Selectors use text and role-based patterns for resiliency.
