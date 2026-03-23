package ReadAndWriteExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

class ReadFromExcel {

	public static String[][] readData() {

		String fileName = ".\\src\\ReadAndWriteExcel\\ReadData.xlsx";
		FileInputStream fis = null;
		XSSFWorkbook workBook = null;
		String[][] data = new String[3][3];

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

		XSSFSheet sheet = workBook.getSheetAt(0); // workBook.getSheet("Sheet1");

		int rowCount = sheet.getLastRowNum();

		for (int rowNo = 1; rowNo <= rowCount; rowNo++) {

			int cellCount = sheet.getRow(rowNo).getLastCellNum();
			// System.out.println("Total Cells: " + cellCount);

			for (int cellNo = 0; cellNo < cellCount; cellNo++) {
				Cell cell = sheet.getRow(rowNo).getCell(cellNo);

				if (cell.getCellType() == CellType.STRING)
					data[rowNo - 1][cellNo] = sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();
				else if (cell.getCellType() == CellType.NUMERIC) {
					if (cellNo == 0)
						data[rowNo - 1][cellNo] = String
								.valueOf((int) sheet.getRow(rowNo).getCell(cellNo).getNumericCellValue());
					else
						data[rowNo - 1][cellNo] = String
								.valueOf(sheet.getRow(rowNo).getCell(cellNo).getNumericCellValue());
				}

			}
		}
		return data;

	}
}

public class ReadFromExcel2DArray {

	public static void main(String[] args) {

		String[][] data = null;

		data = ReadFromExcel.readData(); // one dimentional array

		for (int rowNo = 0; rowNo < 3; rowNo++) {
			for (int cellNo = 0; cellNo < 3; cellNo++)
				System.out.print(data[rowNo][cellNo] + "\t");
			System.out.println();
		}
	}

}
