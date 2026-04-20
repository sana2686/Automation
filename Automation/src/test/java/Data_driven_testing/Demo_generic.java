package Data_driven_testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import com.Actitime.genericlibrary.FileUtils;

public class Demo_generic {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileUtils f=new FileUtils();
		f.updatedataintoExcel("CustomerDetails", 1, 2, "update");
		f.readReadfromexcelnumeric("CustomerDetails",2, 0);
		f.readReadfromexcel("CustomerDetails",2,1);



	}

}
