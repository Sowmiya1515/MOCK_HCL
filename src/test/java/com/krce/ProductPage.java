package com.krce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By products = By.cssSelector(".mb-3");
    By productName = By.tagName("b");
    By productPrice = By.cssSelector("h5");
    By addButtons = By.cssSelector(".card-body button:last-of-type");
    By cartBtn = By.cssSelector("[routerlink*='cart']");

    // ✅ WAIT FOR PRODUCTS PROPERLY
    public List<WebElement> getAllProducts() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(products)
        );
    }

    public String getName(WebElement product) {
        return product.findElement(productName).getText();
    }

    public String getPrice(WebElement product) {
        return product.findElement(productPrice).getText();
    }

    // 🔥 FIXED ADD PRODUCT (THIS WAS YOUR MAIN ISSUE)
    public void addProduct(int index) {

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(products));

        List<WebElement> buttons = driver.findElements(addButtons);

        wait.until(ExpectedConditions.elementToBeClickable(buttons.get(index)));

        buttons.get(index).click();

        // wait for cart update
        wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
    }

    public WebElement cart() {
        return wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
    }

        @Test
        public void verifyProductDashboardLoads() {

            LoginPage login = new LoginPage(driver);
            login.login("rahul123@gmail.com", "Rahul@123");

            ProductPage product = new ProductPage(driver);

            List<WebElement> items = product.getAllProducts();

            Assert.assertTrue(items.size() > 0);
        }

        @Test
        public void verifyAddSingleProductToCart() {

            LoginPage login = new LoginPage(driver);
            login.login("rahul123@gmail.com", "Rahul@123");

            ProductPage product = new ProductPage(driver);

            product.addProduct(0);   // 🔥 NO WAIT HERE

            Assert.assertTrue(product.cart().isDisplayed());
        }
    }