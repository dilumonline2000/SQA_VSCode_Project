"""Compatibility launcher for running pytest Selenium tests.

Run this file directly if needed: python test_selenium.py
"""

import pytest


if __name__ == "__main__":
	raise SystemExit(pytest.main(["tests", "-v", "-s"]))
