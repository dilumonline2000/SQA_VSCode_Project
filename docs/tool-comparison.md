# Tool Comparison for This Assignment

## Playwright (Member 1)

- Strengths: Fast execution, strong built-in assertions, easy HTML reports.
- Limitations: Requires Node.js setup and browser install step.
- Best use here: Stable smoke tests and clean reporting for viva.

## Selenium + Python (Member 2)

- Strengths: Industry-standard WebDriver approach, easy to explain fundamentals.
- Limitations: Slightly more verbose waits/selectors.
- Best use here: Classic browser automation flow with pytest output.

## Cypress (Member 3)

- Strengths: Very beginner-friendly syntax, great debug runner, video/screenshot support.
- Limitations: Different browser control model than Selenium/Playwright.
- Best use here: Visual execution demo in viva (`cypress open`).

## TestNG + Java (Member 4)

- Strengths: Strong for structured test suites in Java ecosystem, default reports via Maven/TestNG.
- Limitations: More setup (JDK + Maven) than JavaScript tools.
- Best use here: Demonstrate enterprise-style test organization.

## Recommended Viva Talking Point

Use this project to show that the same quality goals can be tested with different ecosystems while keeping test scope and assertions consistent.
