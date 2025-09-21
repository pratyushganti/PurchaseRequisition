package org.SeleniumFramework.pages;

import org.SeleniumFramework.base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.SeleniumFramework.util.ConfigReader;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;

public class LoginPage extends BaseTest {


    @FindBy(xpath = "//input[@id='j_username']")
    WebElement userName;
    @FindBy(xpath = "//input[@id='j_password']")
    WebElement password;
    @FindBy(xpath = "//div[text()='Continue']")
    WebElement continueButton;
   /* @FindBy(xpath = "//input[@value='Open Menu']")
    WebElement openMenu;
    @FindBy(xpath = "//a[text()='Logout']")
    WebElement logoutButton;*/


    public LoginPage(){
        PageFactory.initElements(driver, this);
    }


    public void loginPage(){
        try {
            Actions actions = new Actions(driver);
            Thread.sleep(2000);
            userName.sendKeys(ConfigReader.get("username"));
            Thread.sleep(2000);
            password.sendKeys(ConfigReader.get("password"));
            Thread.sleep(2000);
            File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile , new File("D:\\PurchaseRequisition\\screenshots\\testScreenShot.jpg"));
           actions.moveToElement(continueButton);
            continueButton.click();
        }catch(NoSuchElementException e){
            System.out.println("Element not found "+e.getMessage());
        }catch(InterruptedException I){
            System.out.println("Thread is interrupted "+I.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
   /* public void logoutFromApplication(WebDriver driver) throws InterruptedException {
        Actions actions = new Actions(BaseTest.driver);
        //WebDriverWait wait = new WebDriverWait(driver,30);
        //wait.until(ExpectedCondition.visibilityOfElementLocated());
        actions.moveToElement(openMenu).click();
        Thread.sleep(2000);
        actions.moveToElement(logoutButton).click();
    }*/
}