package com.krce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class testcase3 extends BaseTest {
    public void login() {
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.id("userEmail")).sendKeys("rahul123@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rahul@123");
        driver.findElement(By.id("login")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
    }

    public void addProduct(int index) {
        driver.findElements(By.cssSelector(".card-body button")).get(index).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
    }

    public void goToCart() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
        driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
    }
    @Test
    public void verifyCartProducts() {
        login();
        addProduct(0);
        goToCart();
        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
        Assert.assertTrue(cartProducts.size() > 0);
        System.out.println("Cart products verified");
    }
    @Test
    public void verifyDeleteProduct() {
        login();
        addProduct(0);
        goToCart();
        driver.findElement(By.cssSelector(".cartSection button")).click();
        wait.until(driver -> driver.findElements(By.cssSelector(".cartSection h3")).size() == 0);
        int remainingItems = driver.findElements(By.cssSelector(".cartSection h3")).size();
        Assert.assertEquals(remainingItems, 0, "Cart is not empty after delete");
    }
}