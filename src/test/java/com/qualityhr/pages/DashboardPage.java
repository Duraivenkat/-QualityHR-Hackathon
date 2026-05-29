package com.qualityhr.pages;

import com.qualityhr.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userDropdown;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    @FindBy(css = ".oxd-text--h6")
    private WebElement dashboardHeader;

    public DashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        return isElementDisplayed(dashboardHeader);
    }

    public String getDashboardHeader() {
        return getElementText(dashboardHeader);
    }

    public void clickUserDropdown() {
        clickElement(userDropdown);
    }

    public void clickLogout() {
        clickElement(userDropdown);
        clickElement(logoutLink);
    }

    public void logout() {
        clickUserDropdown();
        clickLogout();
    }
}