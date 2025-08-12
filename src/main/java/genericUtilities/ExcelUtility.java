package genericUtilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getExcelData(String sheet, int row, int col) throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\MakeMyTrip\\src\\test\\resources\\TestData.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        return wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
    }

	public String getDataFromExcel(String string, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}

}
