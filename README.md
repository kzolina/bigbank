# Bigbank Loan Calculator UI Tests (Selenide + JUnit 5)

This repository contains automated UI tests for the Bigbank loan calculator page using **Selenide** 
The project was created as a test assignment to validate the calculator UI, the monthly payment calculation, and input behavior.

## Tech Stack
- Java 17
- Maven
- Selenide
- JUnit 5

## Test Coverage
The tests cover the following scenarios:
- Loan calculator page opens and the expected heading is displayed
- Monthly payment is calculated correctly for a given amount and period
- Monthly payment is updated when the loan amount changes
- Monthly payment is updated when the loan period changes
- Selected loan amount/period is preserved after clicking `Continue`
- Negative checks: invalid input is rejected for amount/period fields

## Project Structure
- `src/test/java/ee/bigbank/tests` — JUnit 5 test classes
- `src/test/java/ee/bigbank/pages` — Page Object classes (Selenide)

## Prerequisites
- JDK 17 installed
- Maven installed
- Google Chrome installed (tests run in Chrome by default)

Check installed versions:
```bash
java -version
mvn -version
