package Data_driven_testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Methods {
	public String readDataFromproperty(String key) throws IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/common.property");
	Properties p=new Properties();
	p.load(fis);
	String data = p.getProperty(key);
	return data;
		}
	public String readReadfromexcel(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		 return data;
	}
	public double readReadfromexcelnumeric(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		double data1 = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
		return data1;
	

}
	
	public void updatedataintoExcel(String sheet,int row,int cell,String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 wb.getSheet(sheet).getRow(row).getCell(cell).setCellValue(value);
		 FileOutputStream fos=new FileOutputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
		 wb.write(fos);
		 wb.close();

		
	}

	
}