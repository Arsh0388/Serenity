package Wesco.serenity.serenityTest;


import Wesco.WebPage.HomePage;
import Wesco.serenity.PageObjects.CategoriesSection;
import Wesco.serenity.PageObjects.HomePageObject;
import Wesco.serenity.PageObjects.Products;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.questions.Text;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;


// extended the same page object modal classes derived in selenium with serenity
@ExtendWith(SerenityJUnit5Extension.class)
public class HomePageTest{

    @Managed(driver = "chrome")
    WebDriver driver;

    private final Actor arsh = Actor.named("Arsh");
    private final String baseUrl = "https://buy.wesco.ca";

    @BeforeEach
    void setup() {
        arsh.can(BrowseTheWeb.with(driver));
    }

    @Test
    void openAbrasivesAndWheelsSection() throws InterruptedException {
        arsh.attemptsTo(
                Open.url(baseUrl),

                Scroll.to(HomePageObject.VIEW_ALL_CATEGORIES),
                Click.on(HomePageObject.VIEW_ALL_CATEGORIES),

                // Click the 2nd category (1-based)
                Scroll.to(CategoriesSection.CATEGORY_NTH.of("1")),
                Click.on(CategoriesSection.CATEGORY_NTH.of("1")),

                // click on first category

                Click.on(CategoriesSection.CATEGORY_NTH.of("2")),

                Click.on(Products.PRODUCT_BY_INDEX.of("1"))

        );

        String type = arsh.asksFor(Text.of(Products.SpecificationValue.of("1"))); // value of first Specification
        assertEquals("Wire Wheel", type);

    }

    @Test
    void testSearchFieldResults() throws InterruptedException {
        arsh.attemptsTo(
                Open.url(baseUrl),
                Click.on(HomePageObject.searchInputField),
                Enter.theValue("Wheel").into(HomePageObject.searchInputField),
                // click on the search button
                Click.on(HomePageObject.searchButton),

                // now browse categories and search

                Click.on(CategoriesSection.CATEGORY_NTH.of("1")), // starts with 1st index
                // select the product
                Click.on(Products.PRODUCT_BY_INDEX.of("1"))
        );
    }


}
