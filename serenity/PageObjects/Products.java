package Wesco.serenity.PageObjects;

import net.serenitybdd.screenplay.targets.Target;

public class Products {

    // List of all product links
    public static final Target ALL_PRODUCTS =
            Target.the("All products")
                    .locatedBy(".c-product-search-result.c-product-search-result--sku .c-product-search-result__header a.c-product-search-result__name");

    // Parameterized version (1-based index)
    public static final Target PRODUCT_BY_INDEX =
            Target.the("Product #{0}")  // this in the {} braces is input provided when called
                    .locatedBy("(//div[contains(@class,'c-product-search-result c-product-search-result--sku')]//a[contains(@class,'c-product-search-result__name')])[{0}]");

    public static final Target SpecificationValue =
            Target.the("checking the type of product whether it matches what we selected or not. #{0}")
                    .locatedBy("//span[@class = 'spec-value'][{0}]");
}
