import { test, expect } from '@playwright/test';

// Reusable list of expected tool names (Transliteration intentionally excluded).
const majorTools = ['Resize', 'Crop', 'Compress', 'Convert'];

test.describe('PixelsSuite - Member 1 Playwright tests', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto('https://www.pixelssuite.com/');
  });

  test('Homepage title and key tools are visible', async ({ page }) => {
    await expect(page).toHaveTitle(/Pixel|Image/i);

    // Confirm core tool names are visible somewhere in page content.
    for (const toolName of majorTools) {
      await expect(page.locator('body')).toContainText(new RegExp(toolName, 'i'));
    }

    // Keep one clear pass screenshot for assignment evidence.
    await page.screenshot({ path: '../screenshots/member1_playwright_pass.png', fullPage: true });
  });

  test('Navigate to Resize tool and verify URL/page', async ({ page }) => {
    await page.goto('https://www.pixelssuite.com/resize');

    // URL assertion is resilient even if heading text changes slightly.
    await expect(page).toHaveURL(/resize/i);
    await expect(page.locator('body')).toContainText(/Resize|Image/i);
  });

  test('Navigate to multiple major tools from home page', async ({ page }) => {
    const toolChecks = [
      { name: 'Crop', urlPattern: /crop/i },
      { name: 'Compress', urlPattern: /compress/i },
      { name: 'Convert', urlPattern: /convert/i },
    ];

    for (const check of toolChecks) {
      await page.goto(`https://www.pixelssuite.com/${check.name.toLowerCase()}`);
      await expect(page).toHaveURL(check.urlPattern);
      await expect(page.locator('body')).toContainText(new RegExp(check.name, 'i'));
    }
  });

  test('Upload file input is available on Resize page', async ({ page }) => {
    await page.goto('https://www.pixelssuite.com/resize');
    await expect(page).toHaveURL(/resize/i);

    // Use a generic file input selector and fallback UI text checks for stability.
    const fileInput = page.locator('input[type="file"]').first();
    const count = await fileInput.count();

    if (count > 0) {
      await fileInput.setInputFiles('tests/fixtures/sample-upload.txt');
      const fileCount = await fileInput.evaluate((el) => el.files?.length || 0);
      expect(fileCount).toBeGreaterThan(0);
    } else {
      await expect(page.locator('body')).toContainText(/Upload|Drop|Select/i);
    }
  });
});
