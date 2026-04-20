package Data_driven_testing;

import java.io.IOException;

public abstract class Utilization {

	public static void main(String[] args) throws IOException {
		Methods m=new Methods();
		String URL = m.readDataFromproperty("url");
		System.out.println(URL);
		String username = m.readDataFromproperty("un");
		System.out.println(username);
		String pass = m.readDataFromproperty("pw");
		System.out.println(pass);

	}

}
