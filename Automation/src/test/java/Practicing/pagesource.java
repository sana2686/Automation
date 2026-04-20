package Practicing;

import org.openqa.selenium.chrome.ChromeDriver;

public class pagesource {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.youtube.com/");
		String pagesourcecode = d.getPageSource();
		System.out.println(pagesourcecode);
		Thread.sleep(3000);
		d.close();
		
	}

}
