package scripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitleMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		Thread.sleep(4000);
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		driver.quit();
		
		

	}

}
