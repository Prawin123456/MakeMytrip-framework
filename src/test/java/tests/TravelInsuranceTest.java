package tests;

import org.testng.annotations.Test;

import PagesPOM.TravelInsurancePage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class TravelInsuranceTest extends BaseClass {

    @Test
    public void applyTravelInsuranceTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String destination = excel.getDataFromExcel("TravelInsurance", 1, 0);
        String startDate = excel.getDataFromExcel("TravelInsurance", 1, 1);
        String endDate = excel.getDataFromExcel("TravelInsurance", 1, 2);

        TravelInsurancePage insurancePage = new TravelInsurancePage(driver, wUtil);
        insurancePage.applyForTravelInsurance(destination, startDate, endDate);
    }
}