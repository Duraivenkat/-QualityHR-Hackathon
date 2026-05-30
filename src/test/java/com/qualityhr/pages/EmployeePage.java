package com.qualityhr.pages;

import com.qualityhr.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmployeePage extends BasePage {

    @FindBy(linkText = "PIM")
    private WebElement pimTab;

    @FindBy(linkText = "Add Employee")
    private WebElement addEmployeeTab;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(css = ".oxd-button--secondary")
    private WebElement saveButton;

    @FindBy(css = ".oxd-toast-container")
    private WebElement successToast;

    @FindBy(css = ".oxd-text--h6")
    private WebElement employeeNameHeader;

    @FindBy(css = ".oxd-input-group__label-wrapper")
    private WebElement employeeListTab;

    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-table-card")
    private WebElement searchResultRow;

    @FindBy(xpath = "//*[contains(normalize-space(), 'No Records')]")
    private WebElement noRecordsFound;

    public EmployeePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickPIM() {
        clickElement(pimTab);
    }

    public void clickAddEmployee() {
        clickElement(addEmployeeTab);
    }

    public void addEmployee(String firstName, String lastName) {
        clickPIM();
        clickAddEmployee();
        enterText(firstNameInput, firstName);
        enterText(lastNameInput, lastName);
        clickElement(saveButton);
    }

    public boolean isSuccessToastDisplayed() {
        return isElementDisplayed(successToast);
    }

    public String getEmployeeHeaderName() {
        return getElementText(employeeNameHeader);
    }

    public void searchEmployee(String name) {
        clickPIM();
        enterText(searchInput, name);
        clickElement(searchButton);
    }

    public boolean isSearchResultDisplayed() {
        return isElementDisplayed(searchResultRow);
    }

    public boolean isNoRecordsDisplayed() {
        return isElementDisplayed(noRecordsFound);
    }
}