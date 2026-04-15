import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;

import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class PixelsSuiteTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void openHomePage() {
        driver.get("https://www.pixelssuite.com/");
    }

    @Test
    public void testHomePageTitleAndToolVisibility() {
        System.out.println("[TestNG] Validate homepage title and tool visibility");
        openHomePage();

        String title = driver.getTitle().toLowerCase();
        Assert.assertTrue(title.contains("pixel") || title.contains("image"), "Unexpected page title");

        for (String toolName : new String[] {"Resize", "Crop", "Compress", "Convert"}) {
            WebElement toolElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[self::a or self::button][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + toolName.toLowerCase() + "')]")
            ));
            Assert.assertTrue(toolElement.isDisplayed(), toolName + " should be visible");
        }

        // Save one pass screenshot to root screenshots folder.
        try {
            java.io.File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(
                    source.toPath(),
                    Paths.get("..", "screenshots", "member4_testng_pass.png"),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (Exception e) {
            Assert.fail("Unable to capture pass screenshot: " + e.getMessage());
        }
    }

    @Test
    public void testNavigateToResizeTool() {
        System.out.println("[TestNG] Navigate to Resize tool");
        driver.get("https://www.pixelssuite.com/resize");

        wait.until(ExpectedConditions.urlContains("resize"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("resize"));
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("resize")
                || driver.getPageSource().toLowerCase().contains("image"));
    }

    @Test
    public void testNavigateToCropAndCompressTools() {
        System.out.println("[TestNG] Navigate to Crop and Compress tools");

        driver.get("https://www.pixelssuite.com/crop");
        wait.until(ExpectedConditions.urlContains("crop"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("crop"));

        driver.get("https://www.pixelssuite.com/compress");
        wait.until(ExpectedConditions.urlContains("compress"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("compress"));
    }

    @Test
    public void testFileUploadInputOnResizePage() {
        System.out.println("[TestNG] File upload handling on Resize page");
        driver.get("https://www.pixelssuite.com/resize");

        wait.until(ExpectedConditions.urlContains("resize"));
        java.util.List<WebElement> fileInputs = driver.findElements(By.cssSelector("input[type='file']"));

        if (!fileInputs.isEmpty()) {
            WebElement fileInput = fileInputs.get(0);
            String samplePath = Paths.get("src", "test", "resources", "fixtures", "sample-upload.txt").toAbsolutePath().toString();
            fileInput.sendKeys(samplePath);

            Long selectedCount = (Long) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return arguments[0].files.length;", fileInput);
            Assert.assertTrue(selectedCount != null && selectedCount > 0, "File should be selected");
        } else {
            String bodyText = driver.getPageSource().toLowerCase();
            Assert.assertTrue(bodyText.contains("upload") || bodyText.contains("drop") || bodyText.contains("select"),
                    "Expected upload-related UI text when file input is not directly visible.");
        }
    }
}
