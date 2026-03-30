package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage {
    WebDriver driver;

    By addToCart_btn = By.id("add-to-cart-sauce-labs-backpack");
    By cart_lnk = By.className("shopping_cart_link");
    By removeBackPack_btn = By.id("remove-sauce-labs-backpack");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    public void clickAddToCartBtn(){
        driver.findElement(addToCart_btn).click();
    }
    public void clickCartLnk(){
        driver.findElement(cart_lnk).click();
    }
    public void verifyAddToCartBtnClicked(){
        driver.findElement(removeBackPack_btn).isDisplayed();
    }
    public void verifyCartLnkCLicked(String redirectedURL){
        Assert.assertEquals(driver.getCurrentUrl(),redirectedURL);
    }
    public void handlePasswordAlert() {
        try {
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());
            alert.accept(); // or alert.dismiss()
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present, skipping...");
        }
    }
}
