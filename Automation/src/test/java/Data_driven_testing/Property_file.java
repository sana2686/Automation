package Data_driven_testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Property_file {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/commondata.property");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty("url");
		System.out.println(data);
		String un = p.getProperty("un");
		System.out.println(un);
		String pass = p.getProperty("pw");
		System.out.println(pass);
		
	}

}
