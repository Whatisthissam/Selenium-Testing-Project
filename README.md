
# Selenium Testing Project

## Project Overview

This project automates testing of the SauceDemo
e-commerce website using Java and Selenium WebDriver.

## Technologies Used

- Java 17
- Selenium WebDriver
- JUnit 5
- Maven
- Google Chrome
- IntelliJ IDEA

## Test Cases

### TC01: Successful Login
Verifies login using valid demo credentials.

### TC02: Product Sorting
Verifies that products are sorted from low to high price.

### TC03: Add to Cart
Verifies that a product can be added to the shopping cart.

## Locators Used

- ID
- Class Name

## Waits Used

WebDriverWait and ExpectedConditions.

## Project Structure

- pom.xml: Project dependencies.
- AutomationTests.java: Selenium test cases.
- README.md: Project documentation.

## How to Run

1. Install Java and Maven.
2. Open the project in IntelliJ IDEA.
3. Open the terminal.
4. Execute:

mvn clean test

## Demo Website

https://www.saucedemo.com/

## Demo Credentials

Username: standard_user
Password: secret_sauce
