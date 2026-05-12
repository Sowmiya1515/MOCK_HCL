package com.krce;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class testcase2 extends BaseTest {
    @Test
    public void verifyProductDashboardLoads() {
        LoginPage login = new LoginPage(driver);
        login.login("rahul123@gmail.com", "Rahul@123");
        ProductPage product = new ProductPage(driver);
        List<WebElement> items = product.getAllProducts();
        Assert.assertTrue(items.size() > 0, "Products are not loaded");
    }
    @Test
    public void verifyProductCardDetails() {
        LoginPage login = new LoginPage(driver);
        login.login("rahul123@gmail.com", "Rahul@123");
        ProductPage product = new ProductPage(driver);
        List<WebElement> items = product.getAllProducts();
        for (WebElement item : items) {
            String name = product.getName(item);
            String price = product.getPrice(item);
            Assert.assertTrue(name != null && !name.isEmpty(), "Product name missing");
            Assert.assertTrue(price != null && !price.isEmpty(), "Product price missing");
        }
    }
    @Test
    public void verifyAddSingleProductToCart() {
        LoginPage login = new LoginPage(driver);
        login.login("rahul123@gmail.com", "Rahul@123");
        ProductPage product = new ProductPage(driver);
        product.addProduct(0);
        Assert.assertTrue(product.cart().isDisplayed(), "Cart button not visible");
    }
}