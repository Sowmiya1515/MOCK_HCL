package com.krce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
public class testcase5 extends BaseTest {
    @Test(dataProvider = "data", dataProviderClass = TestData.class)
    public void loginValidation(String email, String password) {
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.id("userEmail")).clear();
        driver.findElement(By.id("userPassword")).clear();
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("userPassword")).sendKeys(password);
        driver.findElement(By.id("login")).click();
        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-message")));
            System.out.println("Message: " + msg.getText());
            Assert.assertTrue(msg.isDisplayed());

        } catch (Exception e) {
            System.out.println("No toast message for: " + email + " | " + password);
        }
    }
}