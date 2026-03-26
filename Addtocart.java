package tests;

import base.BaseTest;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addToCartTest() throws InterruptedException {
        HomePage hp = new HomePage(driver);
        hp.searchProduct("Tshirt");

        Thread.sleep(2000);
        hp.addToCart();

        Thread.sleep(2000);
        hp.viewCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("view_cart"));
    }
}