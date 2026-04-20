package com.Actitime.genericlibrary;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * this class is a generic class which is used to read the data from property and excel file
 * @param sheet
 * @param row
 * @param cell
 * @param value
 * @throws EncryptedDocumentException
 * @throws IOException
 */
public class FileUtils {
	/** 
	 *  this method is a generic class which is used to read the data from property
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String readDataFromproperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/commondata.property");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
			}
	/**
	 *  this method is a generic class which is used to read the data from excel only string value
	 * @param sheet
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
		public String readReadfromexcel(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
			 return data;
		}
		/**
		 *  this method is a generic class which is used to read the data from numeric value
		 * @param sheet
		 * @param row
		 * @param cell
		 * @return
		 * @throws EncryptedDocumentException
		 * @throws IOException
		 */
		public double readReadfromexcelnumeric(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			double data1 = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
			return data1;
		

	}
		/**
		 *  this method is a generic class which is used to update  data into excel
		 * @param sheet
		 * @param row
		 * @param cell
		 * @param value
		 * @throws EncryptedDocumentException
		 * @throws IOException
		 */
		
		public void updatedataintoExcel(String sheet,int row,int cell,String value) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 wb.getSheet(sheet).getRow(row).getCell(cell).setCellValue(value);
			 FileOutputStream fos=new FileOutputStream("./src/test/resources/Testdata/CustomerTestdata.xlsx");
			 wb.write(fos);
			 wb.close();

			
		}

		
	}

