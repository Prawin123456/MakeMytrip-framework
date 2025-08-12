package tests;

import org.testng.annotations.Test;

import PagesPOM.HotelsPage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class HotelsTest extends BaseClass {

    @Test
    public void searchHotelTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String city = excel.getDataFromExcel("Hotels", 1, 0);
        String checkIn = excel.getDataFromExcel("Hotels", 1, 1);
        String checkOut = excel.getDataFromExcel("Hotels", 1, 2);

        HotelsPage hotelsPage = new HotelsPage(driver, wUtil);
        hotelsPage.searchHotels(city, checkIn, checkOut);
    }
}
