# Likely Defects List (Prediction-Based)

These are common issues likely to appear during testing of image-processing web apps.

1. Unsupported file types accepted without clear validation.
2. Corrupted image upload causes silent failure without user feedback.
3. Very large file uploads hang indefinitely with no timeout message.
4. Resize controls allow zero/negative dimensions.
5. Extremely large dimension values break layout or processing.
6. Crop area does not initialize for specific image formats.
7. Convert tool output format selection not validated before submit.
8. Compress tool produces no download link after successful operation.
9. Buttons remain clickable during processing causing duplicate requests.
10. Error messages are generic and do not tell user what to fix.
11. Mobile viewport shows clipped/overlapping tool controls.
12. Keyboard-only navigation cannot reach upload/action controls.
13. Refresh during processing leaves app in inconsistent state.
14. Browser back navigation loses selected file/input unexpectedly.
15. Tool pages have inconsistent heading/label naming causing confusion.
16. No progress indicator for long-running operations.
17. Download file name is unclear or missing expected extension.
18. Accessibility issues: missing labels for file input/actions.
19. Weak contrast or small text on some tool pages.
20. Session-based data not cleared correctly between tool changes.

## Defect Logging Template

- Defect ID:
- Title:
- Steps to Reproduce:
- Expected Result:
- Actual Result:
- Severity/Priority:
- Screenshot/Video:
- Status:
