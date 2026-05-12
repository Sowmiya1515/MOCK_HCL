package com.krce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By email = By.id("userEmail");
    By password = By.id("userPassword");
    By loginBtn = By.id("login");

    public void login(String user, String pass) {

        driver.get("https://rahulshettyacademy.com/client");

        driver.findElement(email).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();

        // 🔥 IMPORTANT WAIT (THIS FIXES FAST EXECUTION)
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }
}