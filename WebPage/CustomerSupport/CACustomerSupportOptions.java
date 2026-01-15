package Wesco.WebPage.CustomerSupport;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CACustomerSupportOptions extends CustomerSupportOptions {

    public CACustomerSupportOptions(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void configureLocators() {
        // Example: if CA DOM differs, set the correct locator here.
        // If it’s the same, you can keep the same selector as US.
        this.optionsLocator = By.cssSelector(".c-footer__sub-section > ul > li a");
        // or e.g.: this.optionsLocator = By.cssSelector(".footer-ca .support-links li a");
    }

    public void openPage() {
        driver.get("https://www.wesco.com/ca/en/customer-support");
    }
}
