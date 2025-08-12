package tests;

import org.testng.annotations.Test;

import PagesPOM.VisaPage;
import base.BaseClass;
import genericUtilities.ExcelUtility;

public class VisaTest extends BaseClass {

    @Test
    public void applyVisaTest() throws Exception {
        ExcelUtility excel = new ExcelUtility();
        String country = excel.getDataFromExcel("Visa", 1, 0);

        VisaPage visaPage = new VisaPage(driver, wUtil);
        visaPage.applyForVisa(country);
    }
}
