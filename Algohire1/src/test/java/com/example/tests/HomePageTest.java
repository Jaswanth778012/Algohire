
package com.example.tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.base.BaseTest;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHotelWebsiteLoads() {

        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("automationintesting.online"),
                "Hotel website URL is incorrect"
        );

        Assert.assertFalse(
                actualTitle.isEmpty(),
                "Page title should not be empty"
        );

        System.out.println("Hotel website loaded successfully");
    }
}
