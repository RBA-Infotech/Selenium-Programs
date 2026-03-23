package JUnitPrgm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelEaseMyTrip1 {

	public static String[] readData(String file, int rowNo) {

		FileInputStream fis = null;
		XSSFWorkbook workbook = null;
		
		try {
			fis = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			workbook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		XSSFSheet sheet = workbook.getSheetAt(0); // workbook.getSheet("Sheet1")

		//int rowCount = sheet.getLastRowNum();
		//System.out.println("Total Rows: " + rowCount);

		int celCount = sheet.getRow(rowNo).getLastCellNum();
		
		String[] data = new String[celCount];
		
			for (int cell = 0; cell < celCount; cell++) {

				data[cell] = sheet.getRow(rowNo).getCell(cell).getStringCellValue();
			}
			
			return data;
	

}

}
