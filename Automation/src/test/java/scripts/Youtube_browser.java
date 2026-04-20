package scripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube_browser {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		driver.getPageSource();
		String source=driver.getPageSource();
		System.out.println(source);
		Thread.sleep(5000);
		driver.quit();
	}

}
