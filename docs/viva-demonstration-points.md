# Viva Demonstration Points

## Suggested Demo Flow (10-15 minutes)

1. Introduce assignment constraints and mention Transliteration is excluded.
2. Show root structure and member-tool mapping.
3. Run one quick test suite from each member folder.
4. Show at least one navigation assertion and one upload assertion per tool.
5. Show reporting outputs (Playwright HTML, Cypress media, TestNG report, Selenium logs).

## Key Talking Points

1. Why robust selectors were used:
   - text-based, role-based, contains, URL checks.
2. Why tests are simple:
   - stable and easy for beginner viva explanation.
3. How each folder is independently runnable in VS Code terminal.
4. How manual and automation testing complement each other.
5. Why edge-case manual tests are still essential (file size/type/mobile behavior).

## Possible Viva Questions and Short Answers

1. Why not test Transliteration?
   - It is explicitly excluded by assignment constraints.
2. Why different tools per member?
   - Requirement says each member must use a different automation tool.
3. How do you ensure test reliability?
   - Use resilient selectors, URL assertions, and avoid over-complex flows.
4. What reports can you show quickly?
   - Playwright HTML report, Cypress screenshots/videos, pytest console logs, TestNG surefire reports.
5. How did you include non-functional considerations?
   - Added manual cases for responsiveness, usability, validation, and error handling.
