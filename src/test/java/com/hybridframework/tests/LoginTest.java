package com.hybridframework.tests;


import com.hybridframework.BaseTest;
import com.hybridframework.pages.LoginPage;
import com.hybridframework.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Verify login sessions with propper id")
    public void successfulLoginTest() {
        LoginPage loginPage = new LoginPage();

       
        String username = ConfigReader.getProperty("test.user.username");
        String password = ConfigReader.getProperty("test.user.password");

 
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

 
        String successMessage = loginPage.getSuccessMessageText();
        Assert.assertTrue(successMessage.contains("You logged into a secure area!"), "Description is not expected");
    }
}