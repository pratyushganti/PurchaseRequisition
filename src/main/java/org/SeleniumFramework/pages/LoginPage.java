package org.SeleniumFramework.pages;

import org.SeleniumFramework.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.SeleniumFramework.util.ConfigReader;
import org.openqa.selenium.support.PageFactory;

import java.util.NoSuchElementException;

public class LoginPage extends BaseTest {


    @FindBy(xpath = "//input[@name='user-name']")
    WebElement userName;
    @FindBy(xpath = "//input[@name='password']")
    WebElement password;
    @FindBy(xpath = "//input[@value='LOGIN']")
    WebElement logInButton;
    @FindBy(xpath = "//input[@value='Open Menu']")
    WebElement openMenu;
    @FindBy(xpath = "//a[text()='Logout']")
    WebElement logoutButton;


    public LoginPage(){
        PageFactory.initElements(driver, this);
    }


    public void loginPage(){
        try {
            Actions actions = new Actions(driver);
            Thread.sleep(2000);
            userName.sendKeys(ConfigReader.get("userName"));
            Thread.sleep(2000);
            password.sendKeys(ConfigReader.get("password"));
            Thread.sleep(2000);
           actions.moveToElement(logInButton);
            logInButton.click();
        }catch(NoSuchElementException e){
            System.out.println("Element not found "+e.getMessage());
        }catch(InterruptedException I){
            System.out.println("Thread is interrupted "+I.getMessage());
        }

    }
    public void logoutFromApplication(WebDriver driver) throws InterruptedException {
        Actions actions = new Actions(BaseTest.driver);
        //WebDriverWait wait = new WebDriverWait(driver,30);
        //wait.until(ExpectedCondition.visibilityOfElementLocated());
        actions.moveToElement(openMenu).click();
        Thread.sleep(2000);
        actions.moveToElement(logoutButton).click();
    }
}