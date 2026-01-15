
package Wesco.serenity.PageObjects;


import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;


public class HomePageObject extends PageObject {
    // find the
    public static final Target VIEW_ALL_CATEGORIES =
            Target.the("View all categories button")
                    .locatedBy(".c-refinement-spotlight.c-refinement-spotlight--grid .view-more a.button.button-secondary.button-small");

    public static final Target searchInputField =
            Target.the("look for search field")
                    .locatedBy("//input[@name='q']");

    public static final Target searchButton =
            Target.the("look for search field")
                    .locatedBy("//button[@class='c-search-field__button']");

}