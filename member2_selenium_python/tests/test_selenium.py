"""Member 2 Selenium tests for PixelsSuite.

These tests are intentionally simple and beginner-friendly for viva demonstration.
"""

from pathlib import Path

import pytest
from selenium import webdriver
from selenium.webdriver import ChromeOptions
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.ui import WebDriverWait
from webdriver_manager.chrome import ChromeDriverManager
from selenium.webdriver.chrome.service import Service

BASE_URL = "https://www.pixelssuite.com/"
TOOLS = ["Resize", "Crop", "Compress", "Convert"]


@pytest.fixture
def driver():
    """Create a Chrome driver instance for each test and close it safely."""
    options = ChromeOptions()
    options.add_argument("--start-maximized")

    # WebDriverManager handles driver setup automatically.
    chrome_service = Service(ChromeDriverManager().install())
    test_driver = webdriver.Chrome(service=chrome_service, options=options)
    test_driver.implicitly_wait(5)

    yield test_driver

    test_driver.quit()


def test_homepage_title_and_main_tools_visible(driver):
    print("\n[Test] Homepage title and major tools visibility")
    driver.get(BASE_URL)

    assert "pixel" in driver.title.lower() or "image" in driver.title.lower()

    for tool in TOOLS:
        element = WebDriverWait(driver, 15).until(
            EC.visibility_of_element_located(
                (By.XPATH, f"//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '{tool.lower()}')]")
            )
        )
        assert element.is_displayed()

    # Save one pass screenshot to the root screenshots folder.
    driver.save_screenshot(str(Path("..") / "screenshots" / "member2_selenium_pass.png"))


def test_navigate_to_resize_tool(driver):
    print("\n[Test] Navigate to Resize tool")
    driver.get(f"{BASE_URL}resize")

    WebDriverWait(driver, 15).until(EC.url_contains("resize"))
    assert "resize" in driver.current_url.lower()
    assert "resize" in driver.page_source.lower() or "image" in driver.page_source.lower()


def test_navigate_to_crop_and_compress_tools(driver):
    print("\n[Test] Navigate to Crop and Compress tools")

    for tool, url_keyword in [("Crop", "crop"), ("Compress", "compress")]:
        driver.get(f"{BASE_URL}{url_keyword}")
        WebDriverWait(driver, 15).until(EC.url_contains(url_keyword))
        assert url_keyword in driver.current_url.lower()
        assert tool.lower() in driver.page_source.lower() or "image" in driver.page_source.lower()


def test_file_upload_input_on_resize_page(driver):
    print("\n[Test] File upload handling on Resize page")
    driver.get(f"{BASE_URL}resize")
    WebDriverWait(driver, 15).until(EC.url_contains("resize"))

    # Upload a local file to validate input workflow.
    sample_file = Path(__file__).parent / "fixtures" / "sample-upload.txt"
    file_inputs = driver.find_elements(By.CSS_SELECTOR, "input[type='file']")

    if file_inputs:
        file_input = file_inputs[0]
        file_input.send_keys(str(sample_file.resolve()))
        selected_count = driver.execute_script("return arguments[0].files.length;", file_input)
        assert selected_count > 0
    else:
        assert any(word in driver.page_source.lower() for word in ["upload", "drop", "select"])
