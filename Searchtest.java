package tests;

import base.BaseTest;
import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void searchTest() {
        HomePage hp = new HomePage(driver);
        hp.searchProduct("Tshirt");

        Assert.assertTrue(driver.getPageSource().contains("SEARCHED PRODUCTS"));
    }
}