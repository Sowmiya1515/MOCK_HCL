package com.krce;
import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider(name = "formValidationData")
    public Object[][] formValidationData() {

        return new Object[][]{

                {"", "", "Email is required"},

                {"rahul123@gmail.com", "Rahul@123", "User already exists"},

                {"test@gmail.com", "123", "Password must be at least 6 characters"}
        };
    }
}