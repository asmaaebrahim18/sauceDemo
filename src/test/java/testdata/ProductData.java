package testdata;

import org.testng.annotations.DataProvider;

/** The six products in the shop: name and price. */
public class ProductData {

    @DataProvider(name = "products")
    public static Object[][] products() {
        return new Object[][]{
                {Products.BACKPACK, 29.99},
                {Products.BIKE_LIGHT, 9.99},
                {Products.BOLT_T_SHIRT, 15.99},
                {Products.FLEECE_JACKET, 49.99},
                {Products.ONESIE, 7.99},
                {Products.RED_T_SHIRT, 15.99}
        };
    }
}
