package com.qualityhr.tests;

import com.qualityhr.base.BaseTest;
import com.qualityhr.pages.LeavePage;
import com.qualityhr.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LeaveTest extends BaseTest {

    @Test
    public void testApplyLeave() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        LeavePage leavePage = new LeavePage(driver);
        leavePage.applyLeave("2026-06-01", "2026-06-02");

        Assert.assertTrue(leavePage.isSuccessDisplayed(), "Leave not applied successfully");
    }

    @Test
    public void testViewLeaveList() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        LeavePage leavePage = new LeavePage(driver);
        leavePage.clickLeave();
        leavePage.clickMyLeave();

        Assert.assertTrue(leavePage.isLeaveRecordDisplayed(), "Leave list should be displayed");
    }
}