package com.krce;
import com.krce.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
public class testcase1 extends BaseTest {
    @Test
    public void verifySuccessfulLogin() {
        driver.get( "https://rahulshettyacademy.com/client");
        driver.findElement(By.id("userEmail")).sendKeys("rahul123@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rahul@123");
        driver.findElement(By.id("login")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        System.out.println("Successful Login Test Passed");
    }

    @Test
    public void verifyLoginFailure() {
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.id("userEmail")).sendKeys("rahul123@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("wrongpassword");
        driver.findElement(By.id("login")).click();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-message")));
        Assert.assertEquals(errorMessage.getText(), "Incorrect email or password.");
        System.out.println("Invalid Login Test Passed");
    }
    @Test
    public void verifyLogout() {
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.id("userEmail")).sendKeys("rahul123@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rahul@123");
        driver.findElement(By.id("login")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Sign Out')]")));
        logoutButton.click();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        Assert.assertTrue(driver.findElement(By.id("userEmail")).isDisplayed());
        System.out.println("Logout Test Passed - Redirected to Login Page Successfully");
    }
    @Test
    public void verifyEmptyFieldsValidation() {
        driver.get("https://rahulshettyacademy.com/client");
        driver.findElement(By.id("login")).click();
        WebElement validationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Email is required')]")));
        Assert.assertTrue(validationMessage.isDisplayed());
        System.out.println("Validation Message Test Passed");
    }
}


