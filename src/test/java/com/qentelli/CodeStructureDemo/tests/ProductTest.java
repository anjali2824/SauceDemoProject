package com.qentelli.CodeStructureDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.CodeStructureDemo.base.BaseTest;
import com.qentelli.CodeStructureDemo.pages.LoginPage;
import com.qentelli.CodeStructureDemo.pages.ProductsPage;

public class ProductTest extends BaseTest {

    @Test(priority = 2)
    public void productTest() {

        LoginPage loginpage = new LoginPage(driver);

        ProductsPage productsPage =
                loginpage.login("standard_user", "secret_sauce");

        Assert.assertEquals(
                productsPage.getProductsTitle(),
                "Products");

        productsPage.addToCart();
        productsPage.logout();
    }
}