package com.krce;

import org.testng.annotations.DataProvider;

public class TestData {
    @DataProvider(name = "data")
    public Object[][] data() {
        return new Object[][]{
                {"", ""},
                {"rahul123@gmail.com", "Rahul@123"},
                {"test@gmail.com", "123"}
        };
    }
}