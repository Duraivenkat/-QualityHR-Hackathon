package com.qualityhr.pages;

import com.qualityhr.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LeavePage extends BasePage {

    @FindBy(linkText = "Leave")
    private WebElement leaveTab;

    @FindBy(linkText = "Apply")
    private WebElement applyTab;

    @FindBy(css = ".oxd-select-text-input")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath = "//label[contains(text(),'From Date')]/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement fromDateInput;

    @FindBy(xpath = "//label[contains(text(),'To Date')]/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement toDateInput;

    @FindBy(css = "button[type='submit']")
    private WebElement applyButton;

    @FindBy(css = ".oxd-toast-container")
    private WebElement successToast;

    @FindBy(linkText = "My Leave")
    private WebElement myLeaveTab;

    @FindBy(css = ".oxd-table-card")
    private WebElement leaveRecord;

    public LeavePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickLeave() {
        clickElement(leaveTab);
    }

    public void clickApply() {
        clickElement(applyTab);
    }

    public void selectLeaveType(String leaveType) {
        clickElement(leaveTypeDropdown);
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".oxd-select-dropdown > *:nth-child(2)")));
        clickElement(option);
    }

    public void applyLeave(String fromDate, String toDate) {
        clickLeave();
        clickApply();
        selectLeaveType("CAN - Personal");
        Actions actions = new Actions(driver);
        actions.click(fromDateInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).sendKeys(fromDate).sendKeys(Keys.TAB).perform();
        actions.click(toDateInput).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).sendKeys(toDate).sendKeys(Keys.TAB).perform();
        clickElement(applyButton);
    }

    public boolean isSuccessDisplayed() {
        return isElementDisplayed(successToast);
    }

    public void clickMyLeave() {
        clickElement(myLeaveTab);
    }

    public boolean isLeaveRecordDisplayed() {
        return isElementDisplayed(leaveRecord);
    }
}