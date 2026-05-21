package com.qentelli.CodeStructureDemo.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qentelli.CodeStructureDemo.base.BaseTest;
import com.qentelli.CodeStructureDemo.pages.LoginPage;
//import com.qentelli.CodeStructureDemo.pages.ProductsPage;
import com.qentelli.CodeStructureDemo.utils.ExcelReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return ExcelReader.getExcelData("LoginDataSheet.xlsx", "LoginData");
    }

    @Test(dataProvider = "loginData",priority=1)
    public void verifyLoginAndProducts(
            String username,
            String password,
            String expectedResult) {

        driver.manage().deleteAllCookies();
        driver.get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);
        
        if (expectedResult.equalsIgnoreCase("invalid")) {

            Assert.assertTrue(
                    loginPage.getErrorMessage().contains("Epic sadface"));

           return;
        }

        if (username.equalsIgnoreCase("locked_out_user")) {

            Assert.assertTrue(
                    loginPage.getErrorMessage().contains("Epic sadface"));

            return;
        }

//        Assert.assertEquals(
//                loginPage.getProductsTitle(),
//                "Products");
//
//        ProductsPage productsPage = new ProductsPage(driver);
//
//        try {
//            productsPage.addToCart();
//            productsPage.logout();
//
//        } catch (Exception e) {
//
//            System.out.println(
//                    "Handled issue for user: " + username);
//        }
    }
}