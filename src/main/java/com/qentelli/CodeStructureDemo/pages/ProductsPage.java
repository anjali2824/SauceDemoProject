package com.qentelli.CodeStructureDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.CodeStructureDemo.utils.WaitUtils;

public class ProductsPage {

    private WebDriver driver;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElement item1;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement item2;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutButton;
    
    @FindBy(className = "title")
    private WebElement productsTitle;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {
        WaitUtils.waitForVisible(driver, item1, 10);
        item1.click();

        WaitUtils.waitForVisible(driver, item2, 10);
        item2.click();
    }
    
    public String getProductsTitle() {
        WaitUtils.waitForVisible(driver, productsTitle, 10);
        return productsTitle.getText();
    }

    public void logout() {
        WaitUtils.waitForVisible(driver, menuButton, 10);
        menuButton.click();

        WaitUtils.waitForVisible(driver, logoutButton, 10);
        logoutButton.click();
    }
}