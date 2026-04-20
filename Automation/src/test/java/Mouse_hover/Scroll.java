package Mouse_hover;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.bbc.com/");
		Thread.sleep(3000);
		JavascriptExecutor j=(JavascriptExecutor)d;
		//int yaxis = d.findElement(By.xpath("//h2[text()='10 of the best films to watch in March']")).getLocation().getY();
		//System.out.println(yaxis);
		//j.executeScript("window.scrollBy(0,"+yaxis+")");
		//Thread.sleep(3000);
		//j.executeScript("window.scrollBy(0,"+(-yaxis)+")");
		//j.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		j.executeScript("window.scrollBy(0,2000)");
		Thread.sleep(3000);

		d.close();

		
		
		
	}

}
