package Practicing;

import org.openqa.selenium.chrome.ChromeDriver;

public class titile {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver d=new ChromeDriver();
		d.get("https://www.instagram.com/");
		String title = d.getTitle();
		System.out.println(title);
		Thread.sleep(3000);
		d.close();
		
	}

}
