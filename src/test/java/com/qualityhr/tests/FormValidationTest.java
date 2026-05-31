package com.qualityhr.tests;

import com.qualityhr.base.BaseTest;
import com.qualityhr.pages.EmployeePage;
import com.qualityhr.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    @Test
    public void testEmptyFieldsValidation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        EmployeePage employeePage = new EmployeePage(driver);
        employeePage.clickPIM();
        employeePage.clickAddEmployee();
        employeePage.clickElement(employeePage.saveButton);

        Assert.assertTrue(driver.getCurrentUrl().contains("addEmployee"),
                "Should stay on add employee page when fields are empty");
    }
}