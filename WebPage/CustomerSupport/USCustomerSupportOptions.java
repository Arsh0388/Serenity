package Wesco.WebPage.CustomerSupport;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class USCustomerSupportOptions extends CustomerSupportOptions {

    public USCustomerSupportOptions(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void configureLocators() {
        // Example: US footer structure
        this.optionsLocator = By.cssSelector(".c-footer__sub-section > ul > li a");
    }

    public void openPage() {
        driver.get("https://www.wesco.com/us/en/customer-support");
    }
}
