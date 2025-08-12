package tests;

import org.testng.annotations.Test;

import PagesPOM.TrainsPage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class TrainsTest extends BaseClass {

    @Test
    public void searchTrainTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String from = excel.getDataFromExcel("Trains", 1, 0);
        String to = excel.getDataFromExcel("Trains", 1, 1);
        String date = excel.getDataFromExcel("Trains", 1, 2);

        TrainsPage trainsPage = new TrainsPage(driver);
        trainsPage.searchTrains(from, to, date);
    }
}
