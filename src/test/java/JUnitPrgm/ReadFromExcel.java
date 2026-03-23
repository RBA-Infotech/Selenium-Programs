package JUnitPrgm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class ReadFromExcel {

	static WebDriver driver;
	FileInputStream fis;
	XSSFWorkbook workbook;
	Object obj;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Test
	public void test() {

		String file = "D:\\RBA Infotech\\3. Course Contents\\Eclipse_2021_12\\Selenium Programs\\src\\"
				+ "ReadAndWriteExcel\\ReadData.xlsx";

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

		int rowCount = sheet.getLastRowNum();
		System.out.println("Total Rows: " + rowCount);

		for (int row = 0; row <= rowCount; row++) {

			int colCount = sheet.getRow(row).getLastCellNum();

			for (int col = 0; col < colCount; col++) {

				if (row > 0 && col == 0)
					System.out.print((int) sheet.getRow(row).getCell(col).getNumericCellValue() + "\t");
				else
					System.out.print(sheet.getRow(row).getCell(col) + "\t");
			}
			System.out.println();
		}

	}

}
