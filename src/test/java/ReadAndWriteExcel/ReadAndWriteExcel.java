package ReadAndWriteExcel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAndWriteExcel {
	public static void main(String[] args) {
		String inputFile = "src\\ReadAndWriteExcel\\TestReport.xlsx";

		try (FileInputStream fis = new FileInputStream(inputFile); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheetAt(0);
			int rowCount = sheet.getLastRowNum();
			

			// Process each row
			for (int i = 0; i < rowCount; i++) {
				Row row = sheet.getRow(i);
				if (row != null) {
					// Read username and password from input
					String username = row.getCell(0).getStringCellValue();
					String password = row.getCell(1).getStringCellValue();

					// Simulate some processing, e.g., comparing username and password
					boolean loginSuccessful = (username.equals("admin") && password.equals("password"));

					// Write result to the same row
					Cell expectedResultCell = row.createCell(2);
					expectedResultCell.setCellValue("Expected Result");

					Cell actualResultCell = row.createCell(3);
					actualResultCell.setCellValue("Actual Result");

					Cell statusCell = row.createCell(4);
					statusCell.setCellValue("Status");

					Cell actualResultValueCell = row.createCell(5);
					actualResultValueCell.setCellValue(loginSuccessful ? "Login Successful" : "Login Failed");

					Cell statusValueCell = row.createCell(6);
					statusValueCell.setCellValue(loginSuccessful ? "Pass" : "Fail");
				}
			}

			// Write the updated workbook back to file
			try (FileOutputStream fos = new FileOutputStream(inputFile)) {
				workbook.write(fos);
				System.out.println("Results written to the same sheet.");
			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
