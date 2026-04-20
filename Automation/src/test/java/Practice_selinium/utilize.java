package Practice_selinium;

import java.io.IOException;

public class utilize {

	public static void main(String[] args) throws IOException {
		Commondata c=new Commondata();
	 String data = c.datafromproperty("url");
	String username = c.datafromproperty("un");
	String pass = c.datafromproperty("pw");
	System.out.println(data);
		
	System.out.println(username);
	System.out.println(pass);

		
		
		
	}
		

}
