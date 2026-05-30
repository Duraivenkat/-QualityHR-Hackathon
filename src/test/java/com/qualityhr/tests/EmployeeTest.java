package com.qualityhr.tests;

import com.qualityhr.base.BaseTest;
import com.qualityhr.pages.DashboardPage;
import com.qualityhr.pages.EmployeePage;
import com.qualityhr.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeTest extends BaseTest {

    @Test
    public void testAddEmployee() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.addEmployee("John", "Doe");

        Assert.assertTrue(employeePage.isSuccessToastDisplayed(), "Employee not added successfully");
    }

    @Test
    public void testSearchEmployee() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.searchEmployee("John Doe");

        Assert.assertTrue(employeePage.isSearchResultDisplayed(), "Employee not found in search");
    }

    @Test
    public void testSearchInvalidEmployee() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.searchEmployee("InvalidName123");

        Assert.assertTrue(employeePage.isNoRecordsDisplayed(), "Should show no records for invalid name");
    }
}