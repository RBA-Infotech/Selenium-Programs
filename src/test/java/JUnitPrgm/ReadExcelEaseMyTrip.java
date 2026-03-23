package JUnitPrgm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelEaseMyTrip {
	
	public static String[] readData(String fileName, int rowNo) {
		
		FileInputStream fis = null;
		XSSFWorkbook workbook = null;
		
		try {
			fis = new FileInputStream(fileName);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File path or File Name is not correct");
		}
		
		try {
			workbook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Input / Output exeception");
		}
		
		XSSFSheet sheet = workbook.getSheetAt(0); // or workbook.getSheet("Sheet1")
	
		int cellCount = sheet.getRow(rowNo).getLastCellNum(); //0 2
		
		String[] data = new String[cellCount];
		
		for(int cellNo = 0; cellNo < cellCount; cellNo++) {  //2
			
		data[cellNo] = sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();  // 0,0 -> data[0] = chennai
		}
	
		return data;
	}
	
	
	
}
