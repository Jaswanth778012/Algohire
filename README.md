# Algohire Technologies | QA Engineer Fresher Assessment

**Candidate:** Pothina Venkata Sai Jaswanth Kumar
**Role:** QA Engineer Fresher  
**Repository:** [Algohire - GitHub](https://github.com/Jaswanth778012/Algohire)

## 1. Project Overview

This repository contains my QA Engineer Fresher assessment submission for Algohire Technologies.

The assessment covers manual testing, exploratory testing, test case design, API testing, SQL validation, bug reporting, test strategy, and bonus UI automation using Selenium WebDriver with Java and TestNG.

The objective was to evaluate application behavior, identify defects, validate API functionality, examine database consistency, and demonstrate practical testing skills.

## 2. Assessment Scope

| Part | Testing Area | Deliverable |
|---|---|---|
| Part 1 | Application understanding and testing scope | Included in assessment report |
| Part 2 | Exploratory testing and findings | Included in assessment report |
| Part 3 | Test case design | `TestCases/test-cases.xlsx` |
| Part 4 | API testing and validation | `Api/` |
| Part 5 | SQL queries and database auditing | `Sql/` |
| Part 6 | Bug reports and defect analysis | Included in assessment report |
| Part 7 | Testing strategy and quality improvements | Included in assessment report |
| Bonus | Selenium UI automation | `Algohire1/` |

## 3. Repository Structure

```text
Algohire/
│
├── README.md
│
├── Algohire1/
│   ├── README.md
│   ├── pom.xml
│   ├── testng.xml
│   ├── evidence/
│   └── src/
│       └── test/
│           └── java/
│
├── Api/
│   └── Algohire-Resstful Booker API Testing.postman_collection_3.json
│
├── Evidence/
│   └── evidence.txt
│
├── Reports/
│   └── Report.pdf
│
├── Sql/
│   └── queries.sql.txt
│
└── TestCases/
    └── Part_3_Website_Test_Cases_All_40_8_Automate_First.xlsx
```

*The structure above describes the intended organization of the submission. Refer to the repository for the actual uploaded files.*

## 4. Testing Environment

| Component | Details |
|---|---|
| Operating System | Windows 11 |
| Browser | Google Chrome 158 |
| Programming Language | Java 17 |
| IDE | IntelliJ IDEA |
| API Testing Tool | Postman |
| Database | PostgreSQL 9.4 |
| SQL Environment | DB Fiddle |
| Automation Framework | Selenium WebDriver |
| Test Framework | TestNG |
| Build Tool | Maven |

## 5. API Testing

API testing was performed using Postman against the Restful Booker demo application.

The testing covered:

- Retrieving booking details.
- Creating new bookings.
- Generating authentication tokens.
- Retrieving bookings using booking IDs.
- Updating bookings using PUT and PATCH.
- Deleting bookings.
- Verifying deleted booking behavior.
- Negative testing for invalid IDs, missing fields, invalid data types, malformed dates, and authentication failures.

### Chained API workflow

The API collection uses dynamic variables to capture and reuse authentication tokens and booking IDs across dependent requests.

The workflow was executed through the Postman Collection Runner.

### Important defect identified

The API accepted a booking with a checkout date earlier than the check-in date and returned HTTP 200 OK.

Expected behavior: The API should reject an invalid booking date range through appropriate validation.

## 6. SQL Testing

SQL validation was performed using PostgreSQL 9.4.

The queries cover:

- Room booking counts and booking values.
- Guests with multiple bookings.
- Room availability for a specified date range.
- Nights booked per room.
- Database audits for duplicate records, invalid dates, missing values, and orphan references.

The SQL queries and explanations are available in `Sql/queries.sql`.

## 7. UI Automation | Bonus

UI automation was implemented using Java, Selenium WebDriver, TestNG, and Maven.

**Application:** https://automationintesting.online/

### Automated test scenarios

**Test 1: Home Page Validation**
- Verify website accessibility through browser navigation.
- Validate the expected website URL.
- Verify that the page title is not empty.

**Test 2: Room Search and Reservation Validation**
- Select check-in and check-out dates.
- Verify selected dates.
- Submit room availability search.
- Select a room using the Book Now button.
- Verify reservation page navigation.
- Verify guest detail fields.
- Submit an empty reservation form.
- Validate required-field error messages.

### Automation execution results

| Metric | Result |
|---|---:|
| Total tests | 2 |
| Passed | 2 |
| Failed | 0 |
| Skipped | 0 |

Both automated test cases passed during the combined TestNG suite execution.

Additional implementation and execution details are available in `Algohire1/README.md`.

## 8. Walkthrough Video

The walkthrough demonstrates the chained API execution, response assertions, dynamic variable usage, and reproduction of the invalid booking date defect.

**[Watch the QA Assessment Walkthrough Video](https://drive.google.com/file/d/1bCfNSRuWeISQ1Br4OM41kbLn0_aTrY9w/view?usp=sharing)**

## 9. Evidence

The `Evidence/` directory contains supporting testing evidence, including screenshots of API responses, SQL query outputs, and identified defects.

Evidence is organized to support the corresponding test scenarios and bug findings.

## 10. AI Tool Usage

ChatGPT was used as a supplementary learning and assistance tool for brainstorming test scenarios, SQL query guidance, and documentation. All testing activities, API executions, SQL query results, and automation test executions were reviewed and verified using the respective tools. Final findings are based on observed test results.

## 11. Conclusion

This submission demonstrates practical experience with manual testing, exploratory testing, API validation, SQL database auditing, defect identification, test strategy, and UI automation.

The focus was on validating application behavior, identifying meaningful defects, maintaining clear testing evidence, and developing reusable automation tests.

**Thank you for reviewing my assessment.**
