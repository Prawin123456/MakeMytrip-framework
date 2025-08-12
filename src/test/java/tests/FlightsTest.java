package tests;

import org.testng.annotations.Test;

import PagesPOM.FlightsPage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class FlightsTest extends BaseClass {
	
	@Test
    public void searchFlightTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String from = excel.getDataFromExcel("Flights", 1, 0);
        String to = excel.getDataFromExcel("Flights", 1, 1);
        String date = excel.getDataFromExcel("Flights", 1, 2);

        FlightsPage flightsPage = new FlightsPage(driver);
        flightsPage.searchFlights(from, to, date);
    }

}
