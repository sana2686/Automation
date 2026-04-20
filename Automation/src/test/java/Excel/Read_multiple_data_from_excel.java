package Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_multiple_data_from_excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int lastrow = wb.getSheet("CustomerDetails").getLastRowNum();
		System.out.println(lastrow);
		for (int i = 0; i <lastrow ; i++) {
			String data = wb.getSheet("CustomerDetails").getRow(i+1).getCell(1).getStringCellValue();
			System.out.println( data+  "      ");	
		}
		
		

	}

}
