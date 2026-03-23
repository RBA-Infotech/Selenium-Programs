package ReadTextFromImage;

import java.io.File;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class ReadImage {

	public static void main(String[] args) throws TesseractException {
		// TODO Auto-generated method stub

		// tess4j, aspire ocr jar files and trained data is needed for this prg 
		File imgFile = new File("D:\\RBA Infotech\\1. RBA Provided Services\\Ads\\Images\\Feedback.jpg");
		Tesseract tesseract = new Tesseract();
		
		// give the location of eng.traineddata
		tesseract.setDatapath("D:\\RBA Infotech\\4. Course Contents\\Testing Full Stack\\JAR Files");

		String textFromImage = tesseract.doOCR(imgFile);
		System.out.println(textFromImage);
	}

}
