package ReadAndWriteExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadFromExcelInEasyWay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		XSSFWorkbook workBook = null;
		FileInputStream fis = null;

		String usrDir = System.getProperty("user.dir");
		String fileName = usrDir + "\\src\\ReadAndWriteExcel\\ReadData.xlsx";

		try {
			fis = new FileInputStream(fileName);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			workBook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		XSSFSheet sheet = workBook.getSheet("Sheet1"); // workBook.getSheetAt(1);

		int rowCount = sheet.getLastRowNum();

		for (int row = 1; row <= rowCount; row++) {
			int cellCount = sheet.getRow(row).getLastCellNum();

			for (int cell = 0; cell < cellCount; cell++) {

				if (cell == 0)
					System.out.print((int) sheet.getRow(row).getCell(cell).getNumericCellValue() + "\t");
				else
					System.out.print(sheet.getRow(row).getCell(cell) + "\t");

			}
			System.out.println();
		}

	}

}
