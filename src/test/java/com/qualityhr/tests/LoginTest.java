package com.qualityhr.tests;

import com.qualityhr.base.BaseTest;
import com.qualityhr.pages.DashboardPage;
import com.qualityhr.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"Admin", "admin123", true},      // valid
                {"Admin", "wrongpass", false},     // invalid password
                {"", "", false}                    // empty fields
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, boolean shouldPass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (shouldPass) {
            DashboardPage dashboardPage = new DashboardPage(driver);
            Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Login failed - Dashboard not displayed");
        } else {
            if (username.isEmpty() && password.isEmpty()) {
                Assert.assertTrue(driver.getCurrentUrl().contains("login"),
                        "Should stay on login page for empty fields");
            } else {
                Assert.assertTrue(loginPage.isErrorDisplayed(),
                        "Error message should appear for invalid login");
            }
        }
    }

    @Test
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());

        dashboardPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"),
                "Should redirect to login page after logout");
    }
}