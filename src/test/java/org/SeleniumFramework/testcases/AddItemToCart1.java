package org.SeleniumFramework.testcases;
import org.SeleniumFramework.base.BaseTest;
import org.SeleniumFramework.pages.HomePage;
import org.testng.annotations.Test;

import java.util.HashMap;

public class AddItemToCart1 extends BaseTest {
    HomePage openNewAccount ;
   // String className = .getClass().getSimpleName();
    @Test(dataProvider = "excelData")
    public void AddToCartSet1(HashMap<String,String> data){

        openNewAccount = new HomePage();
        openNewAccount.verifyAddToCart(data);
    }
}
