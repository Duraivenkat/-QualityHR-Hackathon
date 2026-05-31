package com.qualityhr.tests;

import com.qualityhr.base.BaseTest;
import com.qualityhr.listeners.RetryAnalyzer;
import com.qualityhr.pages.AdminPage;
import com.qualityhr.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void testCreateUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        AdminPage adminPage = new AdminPage(driver);
        String username = "johnuser_" + System.currentTimeMillis();
        adminPage.createUser("Admin", username, "Password@123");

        Assert.assertTrue(adminPage.isSuccessDisplayed(), "User not created successfully");
    }

    @Test
    public void testDeleteUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        AdminPage adminPage = new AdminPage(driver);
        String username = "deleteme_" + System.currentTimeMillis();
        adminPage.createUser("Admin", username, "Password@123");
        adminPage.deleteUser(username);

        Assert.assertTrue(adminPage.isUserDeleted(), "User not deleted");
    }
}