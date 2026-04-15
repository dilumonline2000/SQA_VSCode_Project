# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: pixelssuite.spec.js >> PixelsSuite - Member 1 Playwright tests >> Homepage title and key tools are visible
- Location: tests\pixelssuite.spec.js:11:7

# Error details

```
Error: expect(locator).toBeVisible() failed

Locator: getByRole('link', { name: /Resize/i }).first()
Expected: visible
Timeout: 10000ms
Error: element(s) not found

Call log:
  - Expect "toBeVisible" with timeout 10000ms
  - waiting for getByRole('link', { name: /Resize/i }).first()

```

# Page snapshot

```yaml
- generic [ref=e3]:
  - generic [ref=e4]:
    - generic [ref=e6]:
      - button "PixelsSuite" [ref=e7] [cursor=pointer]
      - generic [ref=e8]:
        - button "Document Converter ▾" [ref=e10] [cursor=pointer]
        - button "Editor ▾" [ref=e12] [cursor=pointer]
        - button "Resize ▾" [ref=e14] [cursor=pointer]
        - button "Crop ▾" [ref=e16] [cursor=pointer]
        - button "Compress ▾" [ref=e18] [cursor=pointer]
        - button "Image Converter ▾" [ref=e20] [cursor=pointer]
        - button "Transliteration ▾" [ref=e22] [cursor=pointer]
        - button "More ▾" [ref=e24] [cursor=pointer]
    - generic [ref=e30]:
      - generic [ref=e31]:
        - heading "Free Online Tools — Convert, Compress, Transliterate & Transform" [level=1] [ref=e32]
        - paragraph [ref=e33]:
          - generic [ref=e34]: PixelsSuite is a fast, privacy-focused toolkit that runs entirely in your browser or on your device. It is built to handle everyday image, PDF, OCR, and text tasks with simple and reliable controls.
          - generic [ref=e35]: Resize images one by one or in bulk, compress JPG, PNG, and GIF files to reduce size while keeping good clarity, and convert images between JPG, PNG, and WebP. You can also crop images and adjust them using rotate and flip tools.
          - generic [ref=e36]: Manage documents by converting images to PDF, PDF to Word, and Word to PDF, or edit PDFs directly in your browser. Extract text from images using built-in OCR for quick and accurate results.
          - generic [ref=e37]: Convert Sinhala text between standard and chat formats, and use additional tools such as a meme generator, color picker, and other quick image utilities for simple edits.
      - generic [ref=e38]:
        - generic [ref=e39]:
          - generic [ref=e40]: Document Converter
          - paragraph [ref=e41]: Convert Image to PDF, PDF to Word, and Word to PDF quickly and securely.
          - generic [ref=e42]:
            - button "Image → PDF" [ref=e43] [cursor=pointer]
            - button "PDF → Word" [ref=e44] [cursor=pointer]
            - button "Word → PDF" [ref=e45] [cursor=pointer]
        - generic [ref=e46]:
          - generic [ref=e47]: PDF Editor
          - paragraph [ref=e48]: Edit PDF files directly in your browser with simple tools and controls.
          - button "Open Editor →" [ref=e50] [cursor=pointer]
        - generic [ref=e51]:
          - generic [ref=e52]: Resize
          - paragraph [ref=e53]: Resize images individually or in bulk. Adjust dimensions or enlarge while preserving quality.
          - generic [ref=e54]:
            - button "Resize" [ref=e55] [cursor=pointer]
            - button "Batch Resize" [ref=e56] [cursor=pointer]
            - button "Image Enlarger" [ref=e57] [cursor=pointer]
        - generic [ref=e58]:
          - generic [ref=e59]: Crop
          - paragraph [ref=e60]: Crop images precisely. Supports JPG, PNG, and WebP formats.
          - generic [ref=e61]:
            - button "To JPG" [ref=e62] [cursor=pointer]
            - button "To PNG" [ref=e63] [cursor=pointer]
            - button "To WebP" [ref=e64] [cursor=pointer]
        - generic [ref=e65]:
          - generic [ref=e66]: Compress
          - paragraph [ref=e67]: Compress JPG, PNG, and GIF images while keeping good visual quality.
          - generic [ref=e68]:
            - button "Compress Image" [ref=e69] [cursor=pointer]
            - button "To GIF" [ref=e70] [cursor=pointer]
            - button "To PNG" [ref=e71] [cursor=pointer]
        - generic [ref=e72]:
          - generic [ref=e73]: Image Converter
          - paragraph [ref=e74]: Convert images to JPG, PNG, or WebP with fast processing and instant download.
          - generic [ref=e75]:
            - button "To JPG" [ref=e76] [cursor=pointer]
            - button "To PNG" [ref=e77] [cursor=pointer]
            - button "To WebP" [ref=e78] [cursor=pointer]
        - generic [ref=e79]:
          - generic [ref=e80]: Transliteration
          - paragraph [ref=e81]: Convert Sinhala text between standard and chat formats for typing and messaging.
          - generic [ref=e82]:
            - button "Standard" [ref=e83] [cursor=pointer]
            - button "Chat" [ref=e84] [cursor=pointer]
        - generic [ref=e85]:
          - generic [ref=e86]: More Tools
          - paragraph [ref=e87]: Rotate and flip images, generate memes, pick colors, and extract text from images.
          - generic [ref=e88]:
            - button "Rotate" [ref=e89] [cursor=pointer]
            - button "Flip" [ref=e90] [cursor=pointer]
            - button "Meme" [ref=e91] [cursor=pointer]
            - button "Color Picker" [ref=e92] [cursor=pointer]
            - button "Image → Text" [ref=e93] [cursor=pointer]
  - contentinfo [ref=e97]:
    - generic [ref=e99]:
      - generic [ref=e100]: PixelsSuite ©2026
      - navigation [ref=e101]:
        - link "About Us" [ref=e102] [cursor=pointer]:
          - /url: /about
        - link "Contact" [ref=e103] [cursor=pointer]:
          - /url: /contact
        - link "Privacy Policy" [ref=e104] [cursor=pointer]:
          - /url: /privacy
        - link "Terms of Service" [ref=e105] [cursor=pointer]:
          - /url: /terms
        - link "Disclaimer" [ref=e106] [cursor=pointer]:
          - /url: /disclaimer
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | // Reusable list of expected tool names (Transliteration intentionally excluded).
  4  | const majorTools = ['Resize', 'Crop', 'Compress', 'Convert'];
  5  | 
  6  | test.describe('PixelsSuite - Member 1 Playwright tests', () => {
  7  |   test.beforeEach(async ({ page }) => {
  8  |     await page.goto('https://www.pixelssuite.com/');
  9  |   });
  10 | 
  11 |   test('Homepage title and key tools are visible', async ({ page }) => {
  12 |     await expect(page).toHaveTitle(/Pixel|Image/i);
  13 | 
  14 |     // Confirm tool links/buttons are visible for quick functional validation.
  15 |     for (const toolName of majorTools) {
  16 |       const toolLocator = page.getByRole('link', { name: new RegExp(toolName, 'i') }).first();
> 17 |       await expect(toolLocator).toBeVisible();
     |                                 ^ Error: expect(locator).toBeVisible() failed
  18 |     }
  19 | 
  20 |     // Keep one clear pass screenshot for assignment evidence.
  21 |     await page.screenshot({ path: '../screenshots/member1_playwright_pass.png', fullPage: true });
  22 |   });
  23 | 
  24 |   test('Navigate to Resize tool and verify URL/page', async ({ page }) => {
  25 |     await page.getByRole('link', { name: /Resize/i }).first().click();
  26 | 
  27 |     // URL assertion is resilient even if heading text changes slightly.
  28 |     await expect(page).toHaveURL(/resize/i);
  29 |     await expect(page.locator('body')).toContainText(/Resize|Image/i);
  30 |   });
  31 | 
  32 |   test('Navigate to multiple major tools from home page', async ({ page }) => {
  33 |     const toolChecks = [
  34 |       { name: 'Crop', urlPattern: /crop/i },
  35 |       { name: 'Compress', urlPattern: /compress/i },
  36 |       { name: 'Convert', urlPattern: /convert/i },
  37 |     ];
  38 | 
  39 |     for (const check of toolChecks) {
  40 |       await page.goto('https://www.pixelssuite.com/');
  41 |       await page.getByRole('link', { name: new RegExp(check.name, 'i') }).first().click();
  42 |       await expect(page).toHaveURL(check.urlPattern);
  43 |       await expect(page.locator('body')).toContainText(new RegExp(check.name, 'i'));
  44 |     }
  45 |   });
  46 | 
  47 |   test('Upload file input is available on Resize page', async ({ page }) => {
  48 |     await page.getByRole('link', { name: /Resize/i }).first().click();
  49 |     await expect(page).toHaveURL(/resize/i);
  50 | 
  51 |     // Use a generic file input selector to keep test stable when UI structure changes.
  52 |     const fileInput = page.locator('input[type="file"]').first();
  53 |     await expect(fileInput).toBeVisible();
  54 |     await fileInput.setInputFiles('tests/fixtures/sample-upload.txt');
  55 | 
  56 |     // Verify file is attached at input level (independent from server-side processing).
  57 |     const fileCount = await fileInput.evaluate((el) => el.files?.length || 0);
  58 |     expect(fileCount).toBeGreaterThan(0);
  59 |   });
  60 | });
  61 | 
```