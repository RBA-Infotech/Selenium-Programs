package ReadFromCSV;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CSVUtil {

	public static Object[][] readData() {

		Object[][] data = new Object[3][2];
		String fileName = ".\\src\\DataProviderCSV\\InputDataCSV.csv";

		try {
			CSVReader csvData = new CSVReader(new FileReader(fileName));

			List<String[]> allData = null;
			try {
				allData = csvData.readAll();
			} catch (CsvException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			//System.out.println("No of rows: " + allData.size());

			for (int rowNo = 1; rowNo < allData.size(); rowNo++) {
				String[] rowData = allData.get(rowNo);
				for (int cellNo = 0; cellNo < rowData.length; cellNo++) {
					data[rowNo - 1][cellNo] = rowData[cellNo];
				}
			}

		} catch (FileNotFoundException fnf) {
			System.out.println("File name is not correct");
		} catch (IOException ioe) {
			System.out.println("Not able to read or write, pls check");
		}
		return data;
	}
}
