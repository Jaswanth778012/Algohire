# Selenium TestNG Automation

## 1. Project Overview

This project contains automated UI tests for the Restful Booker demo website.

The automation framework uses Selenium WebDriver with Java and TestNG to validate website loading, room availability search, room selection, reservation form fields, and form validation.

**Website:** https://automationintesting.online/

## 2. Technologies Used

- Java 17
- Selenium WebDriver 4.39.0
- TestNG 7.11.0
- Maven
- Chrome Browser
- IntelliJ IDEA

## 3. Project Structure

```text
automation/
├── pom.xml
├── testng.xml
├── README.md
└── src/
    └── test/
        └── java/
            └── com/
                └── example/
                    ├── base/
                    │   └── BaseTest.java
                    └── tests/
                        ├── HomePageTest.java
                        └── RoomSearchTest.java
```

## 4. Automated Test Scenarios

### Test Case 1: Home Page Validation

**Test Method:** `verifyHotelWebsiteLoads`

- Opens the hotel demo website.
- Verifies that the current URL belongs to the expected website.
- Verifies that the page title is not empty.

**Expected Result:** The website loads successfully.

### Test Case 2: Room Availability and Reservation Validation

**Test Method:** `verifyRoomAvailabilitySearch`

- Selects check-in and check-out dates.
- Verifies the selected dates.
- Searches for room availability.
- Selects a room using the Book Now button.
- Opens the guest reservation form.
- Verifies the guest detail fields.
- Submits the empty reservation form.
- Verifies required-field validation messages.

**Expected Result:** Room search and reservation form validation work as expected.

## 5. Setup Instructions

1. Install Java 17 or later.
2. Install IntelliJ IDEA.
3. Install Maven.
4. Install Google Chrome.
5. Import the project as a Maven project.
6. Allow Maven to download the required dependencies.

Selenium Manager handles browser driver setup automatically.

## 6. Execution Instructions

### Run individual tests

Right-click `HomePageTest.java` or `RoomSearchTest.java` and select:

`Run As → TestNG Test`

### Run the complete suite

Run the `testng.xml` file as a TestNG Suite.

## 7. Test Execution Results

The following individual test executions were completed successfully:

| Test Class | Tests Run | Passed | Failed |
|---|---:|---:|---:|
| HomePageTest | 1 | 1 | 0 |
| RoomSearchTest | 1 | 1 | 0 |
| **Total** | **2** | **2** | **0** |

## 8. Notes

- Tests use the public Restful Booker demo website.
- Test dates and website availability may change.
- Browser and Selenium compatibility warnings may appear during execution.
- The current implementation verifies empty-form validation and does not submit a completed reservation.
