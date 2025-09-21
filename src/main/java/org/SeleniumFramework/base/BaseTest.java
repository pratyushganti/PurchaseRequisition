package org.SeleniumFramework.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.SeleniumFramework.clients.excelClient;
import org.SeleniumFramework.pages.LoginPage;
import org.SeleniumFramework.util.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.*;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BaseTest {
    public static WebDriver driver = null;
    static LoginPage loginPage;
    static String excelSheetName = null;
    static String testCaseName = null;


    @BeforeClass
    @Parameters({"sheetName"})
    public static void init(String sheetName, Method method) {
        System.setProperty("webdriver.chrome.driver", ConfigReader.get("chromeDriverFilePath"));
        WebDriverManager.chromedriver().setup();
        var options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);         // Disable credential service
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--no-default-browser-check");
        driver = new ChromeDriver(options);
        driver.get(ConfigReader.get("url"));
        loginPage = new LoginPage();
        excelSheetName = sheetName;

       // String testCaseName = method.getName();
       // System.out.println(testCaseName);
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public static void login() {
        loginPage.loginPage();
    }

    @AfterMethod
    public static void logout() throws InterruptedException {
        //loginPage.logoutFromApplication(driver);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
           // driver.quit();
        }
    }

    @DataProvider(name = "excelData")
    public Object[][] provideData(Method method) throws IOException {
        String testCaseName = method.getDeclaringClass().getSimpleName();
        String path = ConfigReader.get("excelFilePath");
        String sheet = excelSheetName;
        System.out.println(excelSheetName);
        System.out.println(testCaseName);
        excelClient.loadExcel(path,sheet);
        HashMap<String, String> excelData = excelClient.getExcelData(path, sheet , testCaseName);
        System.out.println(excelData);
        Object[][] data = new Object[1][1];
       /* for (int i = 0; i < excelData.size(); i++) {
            data[i][0] = excelData.get(i);
        }*/
        data[0][0] = excelData;
        return data;
    }
}