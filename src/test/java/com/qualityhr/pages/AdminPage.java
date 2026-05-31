package com.qualityhr.pages;

import com.qualityhr.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AdminPage extends BasePage {

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminTab;

    @FindBy(xpath = "//button[contains(.,'Add')]")
    private WebElement addButton;

    @FindBy(xpath = "//label[text()='User Role']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement roleDropdown;

    @FindBy(css = "input[placeholder='Type for hints...']")
    private WebElement employeeNameInput;

    @FindBy(xpath = "//label[text()='Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement usernameInput;

    @FindBy(xpath = "//label[text()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement passwordInput;

    @FindBy(xpath = "//label[text()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[contains(.,'Save')]")
    private WebElement saveButton;

    @FindBy(css = ".oxd-toast-container")
    private WebElement successToast;

    @FindBy(css = ".oxd-table-card")
    private WebElement userRow;

    @FindBy(xpath = "(//div[contains(@class,'oxd-table-filter')]//input)[1]")
    private WebElement searchUsernameInput;

    @FindBy(xpath = "//button[contains(.,'Search')]")
    private WebElement searchButton;

    @FindBy(xpath = "//button[contains(@class,'oxd-icon-button')][.//i[contains(@class,'bi-trash')]]")
    private WebElement deleteButton;

    @FindBy(xpath = "//button[contains(.,'Yes, Delete')]")
    private WebElement confirmDeleteButton;

    public AdminPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAdmin() {
        clickElement(adminTab);
    }

    public void clickAdd() {
        clickElement(addButton);
    }

    public void createUser(String empName, String username, String password) {
        clickAdmin();
        clickAdd();
        selectDropdownOption(roleDropdown, "Admin");
        enterEmployeeName(empName);
        selectDropdownOption(statusDropdown, "Enabled");
        enterText(usernameInput, username);
        enterText(passwordInput, password);
        enterText(confirmPasswordInput, password);
        clickElement(saveButton);
    }

    public boolean isSuccessDisplayed() {
        return isElementDisplayed(successToast);
    }

    public boolean isUserDisplayed() {
        return isElementDisplayed(userRow);
    }

    public void deleteUser(String username) {
        searchUserByUsername(username);
        clickElement(deleteButton);
        clickElement(confirmDeleteButton);
    }

    public void searchUserByUsername(String username) {
        enterText(searchUsernameInput, username);
        clickElement(searchButton);
    }

    public boolean isUserDeleted() {
        return isSuccessDisplayed();
    }

    private void selectDropdownOption(WebElement dropdown, String option) {
        clickElement(dropdown);
        WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='listbox']//span[text()='" + option + "']")));
        optionElement.click();
    }

    private void enterEmployeeName(String empName) {
        enterText(employeeNameInput, empName);
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".oxd-autocomplete-dropdown")));
        // Wait for actual employee results (not "Searching...." placeholder)
        WebDriverWait resultWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        resultWait.until(d -> {
            java.util.List<WebElement> opts = d.findElements(By.cssSelector(".oxd-autocomplete-option"));
            if (opts.isEmpty()) return false;
            for (WebElement opt : opts) {
                String t = opt.getText().trim();
                if (!t.isEmpty() && !t.contains("Searching")
                        && !t.contains("No Records") && !t.contains("No Results")) {
                    return true;
                }
            }
            return false;
        });
        java.util.List<WebElement> options = driver.findElements(By.cssSelector(".oxd-autocomplete-option"));
        for (WebElement opt : options) {
            String t = opt.getText().trim();
            if (!t.isEmpty() && !t.contains("Searching")
                    && !t.contains("No Records") && !t.contains("No Results")) {
                opt.click();
                break;
            }
        }
    }
}