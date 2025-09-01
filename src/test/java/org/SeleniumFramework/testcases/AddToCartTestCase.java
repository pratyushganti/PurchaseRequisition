package org.SeleniumFramework.testcases;

import org.SeleniumFramework.base.BaseTest;
import org.SeleniumFramework.pages.HomePage;
import org.SeleniumFramework.pages.HomePage;
import org.testng.annotations.Test;

import java.util.HashMap;

public class AddToCartTestCase extends BaseTest{
    HomePage openNewAccount ;
    @Test(dataProvider = "excelData")
    public void addItemToCart(HashMap<String,String> data){
        openNewAccount = new HomePage();
        openNewAccount.verifyAddToCart(data);
    }
}
