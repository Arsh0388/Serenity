package Wesco.serenity.PageObjects;

// CategoriesSection.java
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CategoriesSection {

    // 1-based CSS :nth-of-type({0})
    // 1-based index
    public static final Target CATEGORY_NTH =
            Target.the("Category #{0}")
                    .locatedBy("(//div[contains(@class,'c-refinement-spotlight__refinements')]//a[contains(@class,'refinement')])[{0}]");

    public static final Target ALL_CATEGORIES =
            Target.the("All spotlight categories")
                    .locatedBy("//div[contains(@class,'c-refinement-spotlight__refinements')]//a[contains(@class,'refinement')]");
}
