# Manual Testing Summary - PixelsSuite

Scope: Major image tools on https://www.pixelssuite.com (excluding Transliteration).

## Coverage Focus

- Functional behavior of major image tools (Resize, Crop, Compress, Convert, and related visible tools).
- UI consistency and visibility on desktop and mobile dimensions.
- Edge and negative cases for file type, invalid input, and large file handling.

## Suggested 20 Manual Test Cases

1. Open homepage and verify page loads without errors.
2. Verify page title contains expected branding text.
3. Check major tool links are visible (Resize, Crop, Compress, Convert).
4. Click Resize from homepage and verify navigation URL/page heading.
5. Click Crop from homepage and verify navigation URL/page heading.
6. Click Compress from homepage and verify navigation URL/page heading.
7. Click Convert from homepage and verify navigation URL/page heading.
8. Upload a valid PNG/JPG in Resize tool and verify image preview or processing starts.
9. Upload a valid image in Crop tool and verify crop area appears.
10. Upload a valid image in Compress tool and verify output option is shown.
11. Upload an unsupported file type (for example `.txt`) and verify validation message.
12. Upload a corrupted image file and verify graceful error handling.
13. Upload a very large file (for example >20MB) and verify timeout/limit message.
14. Try submit/action without selecting a file and verify required validation appears.
15. Enter extreme values in resize fields (very high numbers) and verify boundaries.
16. Enter zero/negative values in resize controls and verify input rejection.
17. Verify buttons are disabled or handled safely during processing.
18. Refresh page during upload/processing and verify no app crash.
19. Test responsive layout at 375x667 (mobile) for overlapping or hidden controls.
20. Verify keyboard accessibility basics (Tab navigation and Enter activation on main controls).

## Manual Testing Outcome Template

- Passed tests: [fill after execution]
- Failed tests: [fill after execution]
- Blocked tests: [fill after execution]
- Key notes: [fill after execution]
