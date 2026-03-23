package ReadAndWriteExcel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;	
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//import com.google.common.collect.Table.Cell;

public class ReadFromExcelWithDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FileInputStream fis;
		XSSFWorkbook workbook;
		XSSFSheet sheet = null;
	
		
		try {
			String usrDir = System.getProperty("user.dir");
			String fileName = usrDir + "/src/ReadAndWriteExcel/ReadData2.xlsx";
			
			System.out.println(usrDir + "\\src\\ReadAndWriteExcel\\ReadData2.xlsx");
			
			fis = new FileInputStream(fileName);
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheetAt(0);

			// workbook.getSheet("")

			int rowCount = sheet.getLastRowNum();

			// to read each row
			for (int i = 0; i <= rowCount; i++) {

				int cellCount = sheet.getRow(i).getLastCellNum();
				// sheet.getRow(i).getCell(0).getStringCellValue()
				for (int j = 0; j < cellCount; j++) {

					Cell cell = sheet.getRow(i).getCell(j);

					if (cell.getCellType() == CellType.NUMERIC) {
						if(j==3) {
							Date date = sheet.getRow(i).getCell(j).getDateCellValue(); 
							SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
							System.out.println(sdf.format(date));
						}
						double intValue = cell.getNumericCellValue();
						System.out.print(intValue);
					}else {
						String stringValue = cell.getStringCellValue();
						System.out.print(stringValue);
					}
					System.out.print("\t\t");
				}
				System.out.println();
			}
		} catch (FileNotFoundException fe) {
			System.out.println("File name or file path is not correct");
		} catch (IOException ie) {
			System.out.println("IO Exception");
		}
	}
}
