package tests;

import org.testng.annotations.Test;

import PagesPOM.BusesPage;
import PagesPOM.HomePage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class BusesTest extends BaseClass {

    @Test
    public void searchBusTest() throws Exception {
    	HomePage hp=new HomePage(driver);
        ExcelUtility excel = new ExcelUtility();
        
        
        
        String from = excel.getDataFromExcel("Buses", 1, 0);
        String to = excel.getDataFromExcel("Buses", 1, 1);
        String date = excel.getDataFromExcel("Buses", 1, 2);

        BusesPage busesPage = new BusesPage(driver);
        busesPage.searchBuses(from, to, date);
    }
}
