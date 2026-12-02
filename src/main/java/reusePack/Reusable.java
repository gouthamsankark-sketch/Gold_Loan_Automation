package reusePack;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Reusable {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public Reusable(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public WebElement waitForWebElementtoDisplay(WebElement element) {

        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    public WebElement elementToBeClickable(WebElement element) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(element)
        );
    }

    public void waitForAllElements(List<WebElement> elements) {

        wait.until(
                ExpectedConditions.visibilityOfAllElements(elements)
        );
    }

    public void waitForLoaderToDisappear() {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector(
                                "div[style*='position: fixed'][style*='inset: 0px']"
                        )
                )
        );
    }

    public void scrollToElement(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
        );
    }

    public void invisibilityOfElementLocated(WebElement element) {

        wait.until(
                ExpectedConditions.invisibilityOf(element)
        );
    }

    public void jsScroll(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                element
        );
    }

    public void jsClick(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element
        );
    }

    public void scrollInsideContainer(
            WebElement container,
            WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollTop = arguments[1].offsetTop;",
                container,
                element
        );
    }
    public boolean isElementDisplayed(WebElement element) {

        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(element))
                    .isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
}