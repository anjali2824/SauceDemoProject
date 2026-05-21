package com.qentelli.CodeStructureDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.CodeStructureDemo.utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    @FindBy(id = "user-name")
    private WebElement usernameTextBox;

    @FindBy(id = "password")
    private WebElement passwordTextBox;

    @FindBy(id = "login-button")
    private WebElement loginBtn;

    @FindBy(className = "title")
    private WebElement productsTitle;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMsg;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        WaitUtils.waitForVisible(driver, usernameTextBox, 10);
        usernameTextBox.clear();
        usernameTextBox.sendKeys(username);
    }

    public void enterPassword(String pass) {
        WaitUtils.waitForVisible(driver, passwordTextBox, 10);
        passwordTextBox.clear();
        passwordTextBox.sendKeys(pass);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public ProductsPage  login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new ProductsPage(driver);
    }

    public String getProductsTitle() {
        WaitUtils.waitForVisible(driver, productsTitle, 10);
        return productsTitle.getText();
    }

    public String getErrorMessage() {
        WaitUtils.waitForVisible(driver, errorMsg, 10);
        return errorMsg.getText();
    }
}