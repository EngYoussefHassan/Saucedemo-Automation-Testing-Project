# Saucedemo Automation Testing Project

[![Java](https://img.shields.io/badge/Java-24-brightgreen)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.34.0-blue)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-orange)](https://testng.org/)
[![Allure](https://img.shields.io/badge/Allure-2.33.0-red)](https://docs.qameta.io/allure/)

## Project Overview
This project contains automated UI tests for [Saucedemo](https://www.saucedemo.com/) using Selenium WebDriver, TestNG, and Allure reporting. It covers login, Add to Cart, and cart verification.

## Tech Stack
- Java 24
- Selenium WebDriver 4.34.0
- TestNG 7.10.2
- Allure TestNG 2.33.0
- Maven
- ChromeDriver

## Project Structure
saucelab/
├── src/
│   └── test/
│       └── java/
│           ├── tests/
│           │   └── HomePageTest.java
│           └── pages/
│               ├── LoginPage.java
│               └── HomePage.java
├── pom.xml
└── allure-results/   # Generated after running tests

## HomePageTest.java
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import java.util.Map;
import java.util.HashMap;

public class HomePageTest {
WebDriver driver;
LoginPage login;
HomePage homePage;

    @BeforeClass
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void positiveAddToCartScenario(){
        login = new LoginPage(driver);
        homePage = new HomePage(driver);
        login.typeUsername("standard_user");
        login.verifyUsername("standard_user");
        login.typePassword("secret_sauce");
        login.verifyPassword("secret_sauce");
        login.clickLoginBtn();
        login.verifyLogin("https://www.saucedemo.com/inventory.html");
        homePage.handlePasswordAlert();
        homePage.clickAddToCartBtn();
        homePage.verifyAddToCartBtnClicked();
        homePage.clickCartLnk();
        homePage.verifyCartLnkCLicked("https://www.saucedemo.com/cart.html");
    }

    @AfterClass
    public void terminate(){
        driver.quit();
    }
}

## How to Run Tests
1. Run TestNG tests: `mvn clean test`
    - Generates Allure results in `allure-results/`.

2. Generate and view Allure report:  
   `allure generate allure-results --clean -o allure-report`  
   `allure open allure-report`
    - Opens report in browser with test steps, descriptions, pass/fail status.

## Notes
- ChromeOptions disables password manager.
- Tests use Allure annotations (`@Step`, `@Description`) for reporting.
- Can be extended to capture screenshots on failure and run cross-browser tests.

## Author
**Youssef Hassan** – Aspiring QA Engineer  
Email: youssef.hasssan@gmail.com  
LinkedIn: [https://www.linkedin.com/in/youssef-hassan-9a31a42a4/](https://www.linkedin.com/in/youssef-hassan-9a31a42a4/)# Saucedemo-Automation-Testing-Project
