package Practice_selinium;

import org.openqa.selenium.chrome.ChromeDriver;

public class Get_title {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver d=new ChromeDriver();
		d.get("https://www.instagram.com/");
		String title = d.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		d.close();
		
	}

}
