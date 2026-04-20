package Practice_selinium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Commondata {
	public String datafromproperty(String key) throws IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/Testdata/commondata.property");
	Properties p=new Properties();
	p.load(fis);
	String data = p.getProperty(key);
	return data;
	

}
}