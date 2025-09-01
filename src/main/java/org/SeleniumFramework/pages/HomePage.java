package org.SeleniumFramework.pages;

import org.SeleniumFramework.base.BaseTest;
import org.SeleniumFramework.util.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.NoSuchElementException;

public class HomePage extends BaseTest {

    @FindBy(xpath = "(//button[text()='ADD TO CART'])[1]")
    WebElement addToCart;
    @FindBy(xpath = "//div[@id='shopping_cart_container']//a")
    WebElement cartContainerButton;
    @FindBy(xpath = "//a[text()='CHECKOUT']")
    WebElement CheckOut;
    @FindBy(xpath = "//input[@id='first-name']")
    WebElement firstName;
    @FindBy(xpath = "//input[@id='last-name']")
    WebElement lastName;
    @FindBy(xpath = "//input[@id='postal-code']")
    WebElement postalCode;
    @FindBy(xpath = "//input[@value='CONTINUE']")
    WebElement continueButton;
    @FindBy(xpath = "//a[text()='FINISH']")
    WebElement finishButton;
    @FindBy(xpath = "//h2[text()='THANK YOU FOR YOUR ORDER']")
    WebElement confirmation;



    public HomePage(){
        PageFactory.initElements(driver, this);
    }
    public  void verifyAddToCart(HashMap<String,String> data){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            Actions actions = new Actions(driver);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(addToCart));
            addToCart.click();
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(cartContainerButton));
            actions.moveToElement(cartContainerButton);
            js.executeScript("arguments[0].click();", cartContainerButton);
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(CheckOut));
            actions.moveToElement(CheckOut);
            js.executeScript("arguments[0].click();", CheckOut);
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(firstName));
            firstName.sendKeys(data.get("firstname"));
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(lastName));
            lastName.sendKeys(data.get("lastname"));
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(postalCode));
            postalCode.sendKeys(data.get("postalcode"));
            Thread.sleep(1000);
            actions.moveToElement(continueButton);
            js.executeScript("arguments[0].click();", continueButton);
            Thread.sleep(1000);
            actions.moveToElement(finishButton);
            js.executeScript("arguments[0].click();", finishButton);
            Thread.sleep(1000);
            if(confirmation.getText().equalsIgnoreCase("THANK YOU FOR YOUR ORDER")){
                System.out.println("Order booked successfully");
            }else{
                System.out.println("Order failed to book");
            }

        }catch(NoSuchElementException e){
            System.out.println("Element not found "+e.getMessage());
        }catch(InterruptedException I){
            System.out.println("Thread is interrupted "+I.getMessage());
        }
    }

}
