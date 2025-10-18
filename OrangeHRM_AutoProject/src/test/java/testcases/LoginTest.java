package testcases;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    LoginTest() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Test(description = "Valid login should land on Dashboard")
    public void tc01_validLogin() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        LoginPage login = new LoginPage(utilities.DriverManager.getDriver());
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
        Assert.assertTrue(login.isDashboardVisible(), "Dashboard should be visible after valid login.");
    }

    @Test(description = "Invalid login should show an error")
    public void tc02_invalidLogin() {
        LoginPage login = new LoginPage(utilities.DriverManager.getDriver());
        login.enterUsername("InvalidUser");
        login.enterPassword("wrongPass");
        login.clickLogin();
        String err = login.getErrorText();
        Assert.assertNotNull(err, "Error message should appear for invalid login.");
    }
}
