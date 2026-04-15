# Member 3 - Cypress

This folder contains Cypress automated tests for https://www.pixelssuite.com.

## Prerequisites

- Windows 10/11
- VS Code
- Node.js 18+
- Internet connection

## Installation

1. Open terminal in this folder:
   - `cd member3_cypress`
2. Install dependencies:
   - `npm install`

## How to Run

- Run tests in headless mode:
  - `npm test`
- Run tests with headed browser:
  - `npm run test:headed`
- Open Cypress Test Runner:
  - `npm run open`

## Expected Output

- Terminal reports `4 passing` when all tests pass.
- Videos are saved to `cypress/videos/`.
- Failure screenshots are saved to `cypress/screenshots/`.

## Notes

- Transliteration is intentionally excluded.
- Tests use text/contains selectors and URL assertions for resilience.
