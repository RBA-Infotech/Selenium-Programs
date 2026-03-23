package ReadAndWriteExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

class ReadFromExcel1 {

	public static String[] readData(int rowNo) {

		String fileName = "src\\ReadAndWriteExcel\\ReadData.xlsx";
		FileInputStream fis = null;
		XSSFWorkbook workBook = null;
		String[] data = new String[3];

			fis = new FileInputStream(fileName);

		try {
			workBook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		XSSFSheet sheet = workBook.getSheetAt(0); // workBook.getSheet("Sheet1");

		int cellCount = sheet.getRow(rowNo).getLastCellNum();
		// System.out.println("Total Cells: " + cellCount);

		for (int cellNo = 0; cellNo < cellCount; cellNo++) {
			Cell cell = sheet.getRow(rowNo).getCell(cellNo);

			if (cell.getCellType() == CellType.STRING)
				data[cellNo] = sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();
			else if (cell.getCellType() == CellType.NUMERIC) {
				if (cellNo == 0)
					data[cellNo] = String.valueOf((int) sheet.getRow(rowNo).getCell(cellNo).getNumericCellValue());
				else
					data[cellNo] = String.valueOf(sheet.getRow(rowNo).getCell(cellNo).getNumericCellValue());
			}

		}
		return data;
	}
}

public class ReadFromExcel1DArray {

	public static void main(String[] args) {

		String[] data = null;
		for (int rowNo = 1; rowNo <= 3; rowNo++) {
			data = ReadFromExcel1.readData(rowNo); // one dimentional array

			for (int i = 0; i < 3; i++)
				System.out.print(data[i] + "\t");
			System.out.println();
		}

	}
}
