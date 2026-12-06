
package com.example.tests;

import com.example.base.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class RoomSearchTest extends BaseTest {

    @Test
    public void verifyRoomAvailabilitySearch() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // STEP 1: Locate date fields

        By checkInLocator = By.xpath(
                "//label[@for='checkin']/following-sibling::div//input"
        );

        By checkOutLocator = By.xpath(
                "//label[@for='checkout']/following-sibling::div//input"
        );

        By dateFieldsLocator = By.cssSelector(
                ".dateWrapper input.form-control"
        );

        List<WebElement> dateFields = wait.until(
                ExpectedConditions.numberOfElementsToBe(
                        dateFieldsLocator, 2
                )
        );

        Assert.assertEquals(dateFields.size(), 2);

        // STEP 2: Select check-in date

        WebElement checkIn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        checkInLocator
                )
        );

        WebElement bookingForm = driver.findElement(
                By.xpath("//form[.//label[@for='checkin']]")
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                bookingForm
        );

        js.executeScript(
                "arguments[0].click();",
                checkIn
        );

        By checkInDate = By.cssSelector(
                ".react-datepicker__day[aria-label='Choose Thursday, 10 December 2026']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(checkInDate)
        ).click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.cssSelector(".react-datepicker-popper")
                )
        );

        // STEP 3: Select check-out date

        WebElement checkOut = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        checkOutLocator
                )
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                checkOut
        );

        // JavaScript click avoids intercepted native click
        js.executeScript(
                "arguments[0].click();",
                checkOut
        );

        By checkOutDate = By.cssSelector(
                ".react-datepicker__day[aria-label='Choose Saturday, 12 December 2026']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(checkOutDate)
        ).click();

        // STEP 4: Verify selected dates

        dateFields = driver.findElements(dateFieldsLocator);

        Assert.assertEquals(
                dateFields.get(0).getAttribute("value"),
                "10/12/2026",
                "Incorrect check-in date"
        );

        Assert.assertEquals(
                dateFields.get(1).getAttribute("value"),
                "12/12/2026",
                "Incorrect check-out date"
        );

        System.out.println("Both booking dates selected successfully!");

        // STEP 5: Search room availability

        By availabilityButton = By.xpath(
                "//button[normalize-space()='Check Availability']"
        );

        WebElement searchButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        availabilityButton
                )
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                searchButton
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        availabilityButton
                )
        );

        js.executeScript(
                "arguments[0].click();",
                searchButton
        );

        System.out.println(
                "Room availability search submitted successfully!"
        );

        // STEP 6: Select a room

        By bookNowLocator = By.cssSelector(
                "a[href*='/reservation/']"
        );

        WebElement bookNow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        bookNowLocator
                )
        );

        Assert.assertTrue(bookNow.isDisplayed());

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                bookNow
        );

        WebElement clickableBookNow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        bookNowLocator
                )
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                clickableBookNow
        );

        js.executeScript(
                "arguments[0].click();",
                clickableBookNow
        );

        wait.until(
                ExpectedConditions.urlContains("/reservation/")
        );

        System.out.println(
                "Reservation page opened: " + driver.getCurrentUrl()
        );
        wait.until(
                ExpectedConditions.urlContains("/reservation/")
        );

        System.out.println(
                "Reservation page opened: " + driver.getCurrentUrl()
        );

        // STEP 7: Open guest reservation form

        By openReservationForm = By.id("doReservation");

        WebElement openFormButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        openReservationForm
                )
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                openFormButton
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                openFormButton
        );

        js.executeScript(
                "arguments[0].click();",
                openFormButton
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("firstname")
                )
        );

        System.out.println("Guest reservation form opened successfully!");

        // STEP 8: Verify guest detail fields

        By firstNameLocator = By.name("firstname");
        By lastNameLocator = By.name("lastname");
        By emailLocator = By.name("email");
        By phoneLocator = By.name("phone");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        firstNameLocator
                )
        );

        Assert.assertTrue(
                driver.findElement(lastNameLocator).isDisplayed()
        );

        Assert.assertTrue(
                driver.findElement(emailLocator).isDisplayed()
        );

        Assert.assertTrue(
                driver.findElement(phoneLocator).isDisplayed()
        );

        System.out.println(
                "All four guest detail fields are displayed!"
        );

        // STEP 9: Submit empty guest details

        By reserveLocator = By.cssSelector(
                ".booking-card form button.btn-primary"
        );

        WebElement reserveButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        reserveLocator
                )
        );

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                reserveButton
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(reserveLocator)
        ).click();

        // STEP 10: Verify validation messages

        By validationContainer = By.cssSelector(
                ".booking-card"
        );

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        validationContainer,
                        "Firstname should not be blank"
                )
        );

        String pageText = driver.findElement(
                By.tagName("body")
        ).getText();

        Assert.assertTrue(
                pageText.contains("Firstname should not be blank"),
                "Firstname validation message not displayed"
        );

        Assert.assertTrue(
                pageText.contains("Lastname should not be blank"),
                "Lastname validation message not displayed"
        );

        Assert.assertTrue(
                pageText.contains("must not be empty"),
                "Required field validation not displayed"
        );

        System.out.println(
                "Empty booking validation verified successfully!"
        );
    }
}
