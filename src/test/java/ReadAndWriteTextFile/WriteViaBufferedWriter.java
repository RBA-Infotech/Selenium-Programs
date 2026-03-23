package ReadAndWriteTextFile;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteViaBufferedWriter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String msg = "Grasko Trainees undertaking Selenium Training";

		BufferedWriter bw;
		try {
			bw = new BufferedWriter(new FileWriter(".\\src\\ReadAndWriteTextFile\\OutputData.txt"));
			bw.write(msg);
			System.out.println("Data written into File successfully");
			bw.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
