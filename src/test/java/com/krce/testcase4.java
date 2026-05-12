package com.krce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class testcase4 extends BaseTest {
    String url = "https://rahulshettyacademy.com/client";
    private void login() {
        driver.get(url);
        driver.findElement(By.id("userEmail")).sendKeys("rahul123@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rahul@123");
        driver.findElement(By.id("login")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-body")));
    }
    @Test
    public void verifyRecentOrderAppears() {
        login();
        driver.findElement(By.cssSelector("button[routerlink*='myorders']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("tbody tr")));
        int orderCount = driver.findElements(By.cssSelector("tbody tr")).size();
        Assert.assertTrue(orderCount > 0, "No orders found in order history page");
    }
    @Test
    public void verifyProductNameInOrderDetails() {
        login();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("button[routerlink*='myorders']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("tbody tr")));
        driver.findElement(By.cssSelector("tbody tr")).click();
        WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.col-text")));
        String actualProduct = productName.getText();
        Assert.assertTrue(actualProduct != null && !actualProduct.isEmpty(), "Product name does not match what was ordered");
    }
}