package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
        LoginPage lp = new LoginPage(driver);
        lp.openLoginPage();
        lp.login("test@gmail.com", "123456");

        Assert.assertTrue(driver.getCurrentUrl().contains("account"));
    }
}