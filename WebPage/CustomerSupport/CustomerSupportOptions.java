package Wesco.WebPage.CustomerSupport;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public abstract class CustomerSupportOptions {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // Each site can override this
    protected By optionsLocator;

    protected CustomerSupportOptions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        configureLocators(); // let subclasses set locators
        if (optionsLocator == null) {
            throw new IllegalStateException("optionsLocator must be set in configureLocators()");
        }
    }

    protected abstract void configureLocators();

    protected List<WebElement> getOptions() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsLocator));
        return driver.findElements(optionsLocator);
    }

    public void clickOptionByIndex(int index) {
        List<WebElement> options = getOptions();
        if (index < 0 || index >= options.size()) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " out of bounds. Options size: " + options.size());
        }
        options.get(index).click();
    }

    public void clickOptionByVisibleText(String text) {
        List<WebElement> options = getOptions();
        for (WebElement el : options) {
            if (el.getText().trim().equalsIgnoreCase(text.trim())) {
                el.click();
                return;
            }
        }
        throw new NoSuchElementException("No option with text: " + text);
    }

    public List<String> getOptionTexts() {
        return getOptions().stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }
}
