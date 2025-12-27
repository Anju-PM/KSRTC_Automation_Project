package utilpkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutilis {
	
	 public static Object[][] getData(String path, String sheetName) throws Exception {

	        FileInputStream fis = new FileInputStream(path);
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sheet = wb.getSheet(sheetName);

	        int rows = sheet.getLastRowNum();
	        int cols = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rows][cols];

	        DataFormatter formatter = new DataFormatter();

	        for (int i = 1; i <= rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                data[i - 1][j] =
	                        formatter.formatCellValue(sheet.getRow(i).getCell(j));
	            }
	        }

	        wb.close();
	        fis.close();

	        return data;
	    }
}
