package tests;

import org.testng.annotations.Test;

import PagesPOM.CruisePage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class CruiseTest extends BaseClass {

    @Test
    public void searchCruiseTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String destination = excel.getDataFromExcel("Cruise", 1, 0);
        String date = excel.getDataFromExcel("Cruise", 1, 1);

        CruisePage cruisePage = new CruisePage(driver, wUtil);
        cruisePage.searchCruise(destination, date);
    }
}
