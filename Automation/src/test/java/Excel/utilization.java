package Excel;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import Data_driven_testing.Methods;

public class utilization {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		Methods m=new Methods();
		double number = m.readReadfromexcelnumeric("CustomerDetails",3, 0);
		System.out.println(number);
	}

}
