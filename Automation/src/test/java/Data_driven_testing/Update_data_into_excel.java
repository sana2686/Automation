package Data_driven_testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Update_data_into_excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet("customerDetails").getRow(3).getCell(1).setCellValue("hari1");
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		wb.write(fos);
		wb.close();
	}

}
