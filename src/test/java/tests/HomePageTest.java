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

import io.qameta.allure.Description;
import io.qameta.allure.Step;

public class HomePageTest {
    WebDriver driver;
    LoginPage login;
    HomePage homePage;

    @BeforeClass
    @Step("Setup ChromeDriver and open Saucedemo homepage")
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    @Description("Verify positive Add to Cart scenario in Saucedemo website")
    public void positiveAddToCartScenario() {
        login = new LoginPage(driver);
        homePage = new HomePage(driver);

        typeUsername("standard_user");
        verifyUsername("standard_user");
        typePassword("secret_sauce");
        verifyPassword("secret_sauce");
        clickLoginBtn();
        verifyLogin("https://www.saucedemo.com/inventory.html");

        handlePasswordAlert();
        clickAddToCartBtn();
        verifyAddToCartBtnClicked();
        clickCartLnk();
        verifyCartLnkClicked("https://www.saucedemo.com/cart.html");
    }

    @AfterClass
    @Step("Terminate browser session")
    public void terminate() {
        driver.quit();
    }

    // ================= Allure Steps =================

    @Step("Type username: {username}")
    public void typeUsername(String username) {
        login.typeUsername(username);
    }

    @Step("Verify typed username: {expectedUsername}")
    public void verifyUsername(String expectedUsername) {
        login.verifyUsername(expectedUsername);
    }

    @Step("Type password: {password}")
    public void typePassword(String password) {
        login.typePassword(password);
    }

    @Step("Verify typed password: {expectedPassword}")
    public void verifyPassword(String expectedPassword) {
        login.verifyPassword(expectedPassword);
    }

    @Step("Click Login button")
    public void clickLoginBtn() {
        login.clickLoginBtn();
    }

    @Step("Verify successful login URL: {expectedUrl}")
    public void verifyLogin(String expectedUrl) {
        login.verifyLogin(expectedUrl);
    }

    @Step("Handle password alert if present")
    public void handlePasswordAlert() {
        homePage.handlePasswordAlert();
    }

    @Step("Click Add to Cart button")
    public void clickAddToCartBtn() {
        homePage.clickAddToCartBtn();
    }

    @Step("Verify Add to Cart button was clicked")
    public void verifyAddToCartBtnClicked() {
        homePage.verifyAddToCartBtnClicked();
    }

    @Step("Click Cart link")
    public void clickCartLnk() {
        homePage.clickCartLnk();
    }

    @Step("Verify Cart link navigated to: {expectedUrl}")
    public void verifyCartLnkClicked(String expectedUrl) {
        homePage.verifyCartLnkCLicked(expectedUrl);
    }
}