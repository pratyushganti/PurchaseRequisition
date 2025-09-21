package org.SeleniumFramework.testcases;
import org.SeleniumFramework.base.BaseTest;
import org.SeleniumFramework.pages.HomePage;
import org.testng.annotations.Test;

import java.util.HashMap;

public class CreatePurchaseRequisition extends BaseTest {
    HomePage openNewAccount ;
   // String className = .getClass().getSimpleName();
    @Test(dataProvider = "excelData")
    public void createPurchaseRequisition(HashMap<String,String> data){

        openNewAccount = new HomePage();
        openNewAccount.createPR(data);
    }
}
