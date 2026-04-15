# Member 2 - Selenium with Python

This folder contains Selenium + pytest tests for https://www.pixelssuite.com.

## Prerequisites

- Windows 10/11
- VS Code
- Python 3.10+
- Google Chrome installed
- Internet connection

## Installation

1. Open terminal in this folder:
   - `cd member2_selenium_python`
2. Create and activate a virtual environment (recommended):
   - `python -m venv .venv`
   - `.venv\\Scripts\\activate`
3. Install dependencies:
   - `pip install -r requirements.txt`

## How to Run

- Run all tests:
  - `pytest`

## Expected Output

- Terminal prints step-by-step logs for each test.
- pytest summary should show `4 passed` when successful.

## Notes

- Tests avoid Transliteration.
- File upload test checks browser file input behavior and keeps logic simple for viva.
