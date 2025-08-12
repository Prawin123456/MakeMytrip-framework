package tests;

import org.testng.annotations.Test;

import PagesPOM.CabsPage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class CabsTest extends BaseClass {

    @Test
    public void searchCabTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String from = excel.getDataFromExcel("Cabs", 1, 0);
        String to = excel.getDataFromExcel("Cabs", 1, 1);
        String date = excel.getDataFromExcel("Cabs", 1, 2);

        CabsPage cabsPage = new CabsPage(driver, wUtil);
        cabsPage.searchCabs(from, to, date);
    }
}
