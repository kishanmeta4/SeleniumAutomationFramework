package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class LoginUserIncorrectTest extends BaseTest {
    @Test
    public void testLoginIncorrect() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.isLoginVisible());

        login.login("poml@mail.com", "k125344");

        Assert.assertTrue(login.isLoginErrorVisible());
    }
}
