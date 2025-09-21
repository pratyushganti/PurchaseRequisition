package org.SeleniumFramework.pages;

import org.SeleniumFramework.base.BaseTest;
import org.SeleniumFramework.util.ConfigReader;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.NoSuchElementException;

public class HomePage extends BaseTest {
File srcFile = null;
    @FindBy(xpath = "//button[@title='Recap']")
    WebElement RecapButton;
    @FindBy(xpath = "//input[@id='searchFieldInShell-input-inner']")
    WebElement SearchField;
    @FindBy(xpath = "//b[text()='Create Purchase Requisition']")
    WebElement PR;
    @FindBy(xpath = "//table[@id='M0:46:1:1:2::0:0-r']")
    WebElement DropDown;
    @FindBy(xpath = "//div[@data-itemvalue1='ZNDR']")
    WebElement ZNDRDropDown;

    @FindBy(xpath = "//div[@id='M0:46:1:3:1::0:0']")
    WebElement ItemOverview;
    @FindBy(xpath = "//span[@id='grid#C114#1,5#if']")
    WebElement Material;
    @FindBy(xpath = "//span[@id='grid#C114#1,7#if']")
    WebElement Quantity;
    @FindBy(xpath = "//span[@id='grid#C114#1,12#if']")
    WebElement Plant;
    @FindBy(xpath = "//span[@id='grid#C114#1,13#if']")
    WebElement StorageLocation;
    @FindBy(xpath = "//span[@id='grid#C114#1,18#if']")
    WebElement FixedVendor;
    @FindBy(xpath = "//input[@id='grid#C114#1,5#if']")
    WebElement Material_in;
    @FindBy(xpath = "//input[@id='grid#C114#1,7#if']")
    WebElement Quantity_in;
    @FindBy(xpath = "//input[@id='grid#C114#1,12#if']")
    WebElement Plant_in;
    @FindBy(xpath = "//input[@id='grid#C114#1,13#if']")
    WebElement StorageLocation_in;
    @FindBy(xpath = "//input[@id='grid#C114#1,18#if']")
    WebElement FixedVendor_in;
    @FindBy(xpath = "//span[@id='M0:50::btn[11]-caption']")
    WebElement Save;
    @FindBy(xpath = "//span[@id='wnd[0]/sbar_msg-txt']")
    WebElement Purchase_Id;
    @FindBy(xpath = "(//span[text()='My Home'])[2]")
    WebElement My_Home;






    public HomePage(){
        PageFactory.initElements(driver, this);
    }
    public  void createPR(HashMap<String,String> data){
        try {

            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
            Actions actions = new Actions(driver);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(RecapButton));
           // if(RecapButton.isEnabled()){

//}
            Thread.sleep(3000);
            WebElement shadowHost = driver.findElement(By.cssSelector("ui5-button-16d3c820"));
            SearchContext shadowRoot = shadowHost.getShadowRoot();
            WebElement searchBtn = shadowRoot.findElement(By.cssSelector("button"));
            js.executeScript("arguments[0].click();", searchBtn);
            Thread.sleep(3000);
            wait.until(ExpectedConditions.elementToBeClickable(SearchField)).sendKeys("create purchase Requisition");
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(PR)).click();
            Thread.sleep(2000);
            driver.switchTo().frame(0);
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table[@id='M0:46:1:1:2::0:0-r']")));
            js.executeScript("arguments[0].click();", DropDown);
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(ZNDRDropDown)).click();
           // ZNDRDropDown.sendKeys(Keys.ENTER);
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(ItemOverview)).click();
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(Material)).click();
            Material_in.sendKeys(data.get("Material_number"));
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(Quantity)).click();
            Quantity_in.sendKeys(data.get("Quantity"));
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(Plant)).click();
                    Plant_in.sendKeys(data.get("Plant"));
            Thread.sleep(2000);
            //Plant.sendKeys(Keys.ENTER);
            wait.until(ExpectedConditions.elementToBeClickable(StorageLocation));

            actions.moveToElement(StorageLocation).doubleClick().build().perform();
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(StorageLocation)).click();



            StorageLocation_in.sendKeys(data.get("Storage_location"));
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(FixedVendor)).click();
            FixedVendor_in.sendKeys(data.get("Fixed_Vendor"));
            Thread.sleep(2000);
             srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile , new File("D:\\PurchaseRequisition\\screenshots\\testScreenShot_"+timeStamp+".jpg"));
            wait.until(ExpectedConditions.elementToBeClickable(Save));
            js.executeScript("arguments[0].click();", Save);
            Thread.sleep(2000);
         String PurchaseNum =   wait.until(ExpectedConditions.elementToBeClickable(Purchase_Id)).getText().split(" ")[3];
      System.out.println("purchaseNumber --> "+PurchaseNum);
             srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile , new File("D:\\PurchaseRequisition\\screenshots\\testScreenShot"+timeStamp+".jpg"));
            /*WebElement shadowHost1 = driver.findElement(By.cssSelector("ui5-shellbar-16d3c820"));
            SearchContext shadowRoot1 = shadowHost.getShadowRoot();
            WebElement Title = shadowRoot.findElement(By.cssSelector("#__branding0"));
            Title.click();
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(My_Home)).click();*/





        }catch(NoSuchElementException e){
            System.out.println("Element not found "+e.getMessage());
        }catch(InterruptedException I){
            System.out.println("Thread is interrupted "+I.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
